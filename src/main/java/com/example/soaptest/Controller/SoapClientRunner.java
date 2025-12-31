package com.example.soaptest.Controller;


import com.example.soaptest.Service.CountryNameInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class SoapClientRunner implements CommandLineRunner {



     @Autowired
     CountryNameInfo countryNameInfo;

    @Override
    public void run(String... args) {
        String result = countryNameInfo.getCountryName("NZ");
        System.out.println("Country Name: " + result);
    }
}
