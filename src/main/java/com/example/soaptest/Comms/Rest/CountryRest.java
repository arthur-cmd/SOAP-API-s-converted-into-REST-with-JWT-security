package com.example.soaptest.Comms.Rest;


import com.example.soaptest.DTO.RestResponse;
import com.example.soaptest.Service.CountryNameInfo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;  // ← Make sure this is here


@RestController
@RequestMapping("/api/v1/Country")
public class CountryRest {

    private static final Logger log = LoggerFactory.getLogger(CountryRest.class);

    @Autowired
    CountryNameInfo countryNameInfo;



   @PostMapping("/queryCountryName")
   public ResponseEntity<RestResponse<String>> queryCountryName(@RequestParam String iso){

       RestResponse<String> response = new RestResponse<>();

       String countrISO = countryNameInfo.getCountryName(iso);

       if (countrISO == null){
           response.setCode("500");
           response.setMessage("the returned value is empty");
           response.setResponseMessage(countrISO);

           return new ResponseEntity<>(response, HttpStatus.OK);
       }

       response.setCode("200");
       response.setMessage("results returned successfully");
       response.setResponseMessage(countrISO);

       return new ResponseEntity<>(response,HttpStatus.OK);


   }


    // New async endpoint with deduplication
    @PostMapping("/queryCountryNameAsync")
    public CompletableFuture<ResponseEntity<RestResponse<String>>> queryCountryNameAsync(@RequestParam String iso) {
        log.info("Received async request for ISO: {}", iso);

        return countryNameInfo.getCountryNameWithDeduplication(iso)
                .thenApply(countrISO -> {
                    RestResponse<String> response = new RestResponse<>();



                    if (countrISO == null) {
                        response.setCode("500");
                        response.setMessage("the returned value is empty");
                        response.setResponseMessage(countrISO);
                        return new ResponseEntity<>(response, HttpStatus.OK);
                    }

                    response.setCode("200");
                    response.setMessage("results returned successfully");
                    response.setResponseMessage(countrISO);

                    return new ResponseEntity<>(response, HttpStatus.OK);
                })
                .exceptionally(ex -> {
                    log.error("Error processing request for ISO: {}", iso, ex);
                    RestResponse<String> response = new RestResponse<>();
                    response.setCode("500");
                    response.setMessage("Error: " + ex.getMessage());
                    response.setResponseMessage(null);
                    return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
                });
    }


}
