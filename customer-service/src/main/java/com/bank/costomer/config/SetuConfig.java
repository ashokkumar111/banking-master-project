package com.bank.costomer.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class SetuConfig {
/**by default WebClient ke pass 2 chije hoti hai object create krne ke liye
 * one is  create method and another is  builder, among both any one can use for create object**/


    @Bean
    public WebClient.Builder webClientBuilder() {
        return WebClient.builder();
    }

    @Bean
    public WebClient webClient(WebClient.Builder builder) {
        return builder.build();
    }

}
