package com.bank.account.validator;

import com.bank.account.dto.CustomerDto;

import java.math.BigDecimal;

/**BigDecimal, h jo ek object type ka esliye "compareTo" ka use kiya,
 *  less Then(<) es type ke primative me use hote hai
 *
 *  int i= amount.compareTo(BigDecimal.valueOf(1000)) ye three vlaue return krega -1,0,1
 *compareTo working like this:-
 * amount< 1000== -1
 * amount= 1000== 0
 * amount> 1000== 1
 *  **/
public class AccountValidator {
    public static void validateInitialDeposit(BigDecimal amount){
        if (amount==null || amount.compareTo(BigDecimal.valueOf(1000)) < 0){
            throw new RuntimeException("Minimum amount should be 1000");
        }
    }
    public static void validateCustomer(CustomerDto customerDto){
        if (!"ACTIVE".equals(customerDto.getStatus())){
            throw new RuntimeException("customer is not ACTIVE");
        }

         if (!"VERIFIED".equals(customerDto.getKycStatus())){
             throw new RuntimeException("kyc is not verified");
         }
    }
}
