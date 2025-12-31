package com.example.soaptest.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CountryResponse {
    private String requestId;
    private String status;
    private String countryCode;
    private String fullName;
    private String errorMessage;
}
