package com.example.soaptest.Config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;
import org.springframework.ws.client.core.WebServiceTemplate;

@Configuration
public class WebServiceConfig {


    @Bean
    public Jaxb2Marshaller marshaller(){

        Jaxb2Marshaller marshaller = new Jaxb2Marshaller();

        marshaller.setContextPath("org.oorsprong.websamples");

        return marshaller;

  }


  @Bean
  public WebServiceTemplate webServiceTemplate(Jaxb2Marshaller marshaller){
      WebServiceTemplate webTemplate = new WebServiceTemplate();
      webTemplate.setMarshaller(marshaller);
      webTemplate.setUnmarshaller(marshaller);

      return webTemplate;



  }



}
