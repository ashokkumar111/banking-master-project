package com.bank.account.client;

import com.bank.account.dto.CustomerDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

/** internally ye jayega ureka client ke pass and waha se eska running instance hai,
 *  mtlb jis IP jis host pe run ho raha hai, jis ip pe ye chl rha hai, uska instance
 *  laker ayega. and fir ek http request create karega.
 *  *
    */

@FeignClient(name = "CUSTOMER-SERVICE")   /** Es line se eureka client se running instance laker ayega.**/
public interface CustomerClient {
    @GetMapping("/customers/internal")   //CUSTOMER-SERVICE/customers/internal?userId=8
    CustomerDto getCustomerByUserId(@RequestParam("userId") Long userId); //[http://CUSTOMER-SERVICE/customers/internal?userId=8]
}
