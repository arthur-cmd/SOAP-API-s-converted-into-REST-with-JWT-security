package com.example.soaptest.Comms.Kafka;


import com.example.soaptest.DTO.CountryRequest;
import com.example.soaptest.DTO.CountryResponse;
import com.example.soaptest.Service.CountryNameInfo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
@RequiredArgsConstructor
@Slf4j
public class CountryConsumer {

    @Autowired
    CountryNameInfo countryService;

    @Autowired
    CountryProducer producerService;

    private final CountryResponse countryResponse = new CountryResponse();

    // Consumer 1: Listen to country requests and process them
    @KafkaListener(
            topics = "${kafka.topic.country-request}",
            groupId = "${spring.kafka.consumer.group-id}"
    )
    public void consumeCountryRequest(CountryRequest request) {
        log.info("Consumed country request: {}", request);
        log.info("Processing country code: {}", request.getCountryCode());

        // Process the request
        CompletableFuture<String> response = countryService.getCountryNameWithDeduplication(request.getCountryCode());

        countryResponse.setFullName(response.toString());



        log.info("Processing completed. Status: {}", countryResponse);

        producerService.sendCountryResponse(countryResponse);
    }

    @KafkaListener(
            topics = "${kafka.topic.country-response}",
            groupId = "${spring.kafka.consumer.group-id}"
    )
    public void consumeCountryResponse(CountryResponse response) {
        log.info("Consumed country response: {}", response);

        // Broadcast to all subscribers
        producerService.broadcastCountryInfo(response);
    }



    }
