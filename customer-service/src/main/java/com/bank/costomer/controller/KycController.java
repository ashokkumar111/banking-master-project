package com.bank.costomer.controller;

import com.bank.costomer.entity.KycDetails;
import com.bank.costomer.service.KycService;
import com.bank.costomer.service.SetuService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/kyc")
@RequiredArgsConstructor
public class KycController {
    private final KycService kycService;
    private final SetuService setuService;

    @PostMapping("/{customerId}")
    public KycDetails submitKyc(@PathVariable("customerId") Long customerId, @RequestBody KycDetails request) {
        return kycService.submitKyc(customerId, request);
    }
//---------------------------This is just for testing---------------------------------

    @PostMapping("/admin/approve/{kycId}")
    public ResponseEntity<?> approveKyc(@PathVariable("kycId") Long kycId){
        kycService.approveKyc(kycId);
        return ResponseEntity.ok("Kyc Verified");
    }

    @PostMapping("/admin/reject/{kycId}")
    public ResponseEntity<?> rejectKyc(@PathVariable("kycId") Long kycId){
        kycService.rejectKyc(kycId);
        return ResponseEntity.ok("Kyc approved");
    }


//-----------------------------------------------------------------------------------
    //http://localhost:8080/api/kyc/verify_pan?pan=ABCDE1234A
    @PostMapping("/verify_pan")
    public ResponseEntity<?> verifyPan(@RequestParam("pan") String pan) {
        String response = setuService.verifyPan(pan);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/digilocker")
    public ResponseEntity<?> digilocker() {
        String response = setuService.createDigiLockerRequest();
        return ResponseEntity.ok(response);

        /*
       {
    "id": "a91bd1df-b694-429e-8259-f557d05035a1",
    "status": "unauthenticated",
    "url": "https://dg-sandbox.setu.co/digilocker/login/a91bd1df-b694-429e-8259-f557d05035a1?path=LzJkM2UzZGVlLTdhNWItNDc4NS1iMWM1LWFkMzUzM2JiODYzOC8=",
    "validUpto": "2026-12-05T19:05:48+05:30",
    "traceId": "1-6b009a0c-6138c04f743eb6350a780cb6"
}



        http://localhost:8080/kyc/callback?success=True&id=f2aea128-5942-4f4a-9009-2d49a48c91f2&scope=ADHAR
        http://localhost:8080/api/kyc/callback?success=True&id=a91bd1df-b694-429e-8259-f557d05035a1&scope=ADHAR

        * */

    }
    @GetMapping("/digilocker/status")
    public ResponseEntity<String> checkStatus(@RequestParam("id") String requestId){
       String response = setuService.checkStatus(requestId);
       return ResponseEntity.ok(response);
    }

    @GetMapping("/callback")
    public ResponseEntity<String> callback(
            @RequestParam("id") String requestId,
            @RequestParam("success") boolean success, //ye true hai mtlb user ne document select kiye h, digilocker se
            @RequestParam(value = "scope", required = false) String scope) {

        System.out.println("callback=====----=================================" );
        if (!success) {
            return ResponseEntity.ok("User denied consent");
        }
        if (scope != null && scope.contains("ADHAR")) {
            String aadharData = setuService.fatchAadhar(requestId);
        }
        return ResponseEntity.ok("Callback received");
    }
}
