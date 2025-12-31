package com.example.soaptest.Service;


import org.oorsprong.websamples.CountryName;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.ws.client.core.WebServiceTemplate;

import java.util.concurrent.CompletableFuture;
//import com.example.soaptest.org.oorsprong.*;

@Service
public class CountryNameInfo {

    private static final Logger log = LoggerFactory.getLogger(CountryNameInfo.class);

    @Autowired
    WebServiceTemplate webServiceTemplate;

    @Value("${soap.endpoint.url}")
    String endpoint;

    @Autowired
    private RequestDeduplicationService deduplicationService;

    // Your original synchronous method
    public String getCountryName(String isoCode) {
        log.info("Getting country name for ISO: {} on thread: {}", isoCode, Thread.currentThread().getName());

        org.oorsprong.websamples.CountryName request = new CountryName();
        request.setSCountryISOCode(isoCode);

        org.oorsprong.websamples.CountryNameResponse response =
                (org.oorsprong.websamples.CountryNameResponse) webServiceTemplate.marshalSendAndReceive(endpoint, request);

        return response.getCountryNameResult();
    }

    // New async method
    @Async("taskExecutor")
    public CompletableFuture<String> getCountryNameAsync(String isoCode) {
        log.info("Async - Getting country name for ISO: {} on thread: {}", isoCode, Thread.currentThread().getName());

        try {
            String result = getCountryName(isoCode);
            log.info("Completed async request for ISO: {} with result: {}", isoCode, result);
            return CompletableFuture.completedFuture(result);
        } catch (Exception e) {
            log.error("Error getting country name for ISO: {} with error{}", isoCode, e.getMessage());
            return CompletableFuture.failedFuture(e);
        }
    }

    // Method with deduplication
    public CompletableFuture<String> getCountryNameWithDeduplication(String isoCode) {

        log.info("experimental waiting");
        try {
            Thread.sleep(50000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        String requestKey = "country:" + isoCode.toUpperCase();
        log.info("Requesting country with deduplication for key: {}", requestKey);
        return deduplicationService.deduplicate(requestKey, () -> getCountryNameAsync(isoCode));
    }
}
