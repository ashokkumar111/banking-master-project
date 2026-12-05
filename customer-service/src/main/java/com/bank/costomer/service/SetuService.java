package com.bank.costomer.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class SetuService {
    private final WebClient webClient;

    @Value("${setu.base-url}")
    private String baseUrl;
    @Value("${setu.client-id}")
    private String clientId;
    @Value("${setu.client-secret}")
    private String clientSecret;
    @Value("${setu.pan-product-id}")
    private String panProductId;
    @Value("${setu.digilocker-product-key}")
    private String digiLockerProductId;

    public String verifyPan(String pan) {
        /**we are hitting api using webclient **/

        Map<String, Object> body = Map.of(
                "pan", pan,
                "consent", "Y",
                "reason", "kyc verification");

        return webClient.post().uri(baseUrl + "/api/verify/pan")
                .header("x-client-id", clientId)
                .header("x-client-secret", clientSecret)
                .header("x-product-instance-id", panProductId)
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(body)
                .retrieve().bodyToMono(String.class).block(); //response ka wait krna h to "block" ka use krna hai

    }

    /**1. for digiLocker request api**/
    public String createDigiLockerRequest() {
        Map<String, Object> body = Map.of("redirectUrl", "http://localhost:8080/api/kyc/callback");

        return webClient.post().uri(baseUrl + "/api/digilocker")
                .header("x-client-id", clientId)
                .header("x-client-secret", clientSecret)
                .header("x-product-instance-id", digiLockerProductId)
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(body)
                .retrieve().bodyToMono(String.class).block();

    }

    /** 2. for digilocker status check.**/
    public String checkStatus(String requestId) {
        return webClient.get().uri(baseUrl+"/api/digilocker/"+requestId+"/status")
                .header("x-client-id", clientId)
                .header("x-client-secret", clientSecret)
                .header("x-product-instance-id", digiLockerProductId)
                .retrieve().bodyToMono(String.class).block();
    }

    /**3. This Api For document fetch from digilocker, **/
    public String fatchAadhar(String requestId){
        return webClient.get().uri(baseUrl+"/api/digilocker/"+requestId+"/aadhaar")
                .header("x-client-id", clientId)
                .header("x-client-secret", clientSecret)
                .header("x-product-instance-id", digiLockerProductId)
                .retrieve().bodyToMono(String.class).block();
    }
}
