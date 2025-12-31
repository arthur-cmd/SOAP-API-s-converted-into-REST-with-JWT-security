package com.example.soaptest.DTO;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CountryBroadcast {

    private String type;
    private String timestamp;
    private CountryResponse data;
}
