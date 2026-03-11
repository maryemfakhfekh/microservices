package com.restaurant.commande.client;

import feign.FeignException;
import feign.Logger;
import feign.RequestInterceptor;
import feign.codec.ErrorDecoder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FeignConfig {

    @Bean
    Logger.Level feignLoggerLevel() {
        return Logger.Level.FULL;  // Pour le développement, on voit tout
    }

    @Bean
    public RequestInterceptor requestInterceptor() {
        return requestTemplate -> {

            System.out.println("Feign Request: " + requestTemplate.method() + " " + requestTemplate.url());
        };
    }

    @Bean
    public ErrorDecoder errorDecoder() {
        return (methodKey, response) -> {
            // Log de l'erreur
            System.err.println("Feign Error - Status: " + response.status() +
                    ", Method: " + methodKey +
                    ", URL: " + response.request().url());


            return FeignException.errorStatus(methodKey, response);
        };
    }
}