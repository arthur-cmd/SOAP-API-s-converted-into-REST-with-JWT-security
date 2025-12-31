//package com.example.soaptest.Controller;
//
//
//import org.springframework.stereotype.Component;
//
//import java.util.HashMap;
//import java.util.Map;
//
////import com.example.soaptest.org.*;
//import org.springframework.util.Assert;
//
//@Component
//public class CountryRepository {
//    private static final Map<String, String> countryNames = new HashMap<>();
//
//    public CountryRepository(){
//        countryNames.put("TZ","Tanzania");
//        countryNames.put("KE","Kenya");
//        countryNames.put("UG","UGANDA");
//
//
//    }
//
//    public String getCountryName(String isoCode){
//        Assert.notNull(isoCode,"iso code must not be null");
//        return countryNames.getOrDefault(isoCode.toUpperCase(),"Unknown country");
//
//    }
//
//
//}
