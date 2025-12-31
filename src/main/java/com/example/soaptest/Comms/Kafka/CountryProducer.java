package com.example.soaptest.Comms.Kafka;


import com.example.soaptest.DTO.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class CountryProducer {


    private final KafkaTemplate<String, Object> kafkaTemplate;

    @Value("${app.kafka.topic.country-response}")
    private String responseTopic;

    @Value("${app.kafka.topic.country-broadcast}")
    private String broadcastTopic;

    public void sendCountryResponse(CountryResponse response) {
        log.info("Sending country response: {}", response);
        kafkaTemplate.send(responseTopic, response.getRequestId(), response);
    }

    public void broadcastCountryInfo(CountryResponse response) {
        log.info("Broadcasting country info to all subscribers");
        CountryBroadcast broadcast = new CountryBroadcast(
                "COUNTRY_INFO_UPDATE",
                LocalDateTime.now().toString(),
                response
        );
        kafkaTemplate.send(broadcastTopic, "broadcast", broadcast);
        log.info("Broadcast sent successfully");
    }
}
