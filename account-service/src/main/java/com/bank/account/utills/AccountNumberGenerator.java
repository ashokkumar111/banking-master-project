package com.bank.account.utills;

import org.springframework.stereotype.Component;
//
@Component
public class AccountNumberGenerator {
/** for generate account need three things 1.branch code, 2.account type, 3.sequence
 * %d=donet krta hai decimal value,
 * %10d = mtlb ek number hai jiski total length honi chahiye 10
 * %010d = manlo us number ki length 10 nhi ha, to 10 pura krne ke liye left side me 0 add kr dete hai
 * **/
    public String generator(String branchCode,String typeCode, long sequence){
      String seq =  String.format("%010d",sequence);
      String base=branchCode +typeCode +seq;
       int checksum=calculateCheckDigit(base);
      return base+checksum;
    }
      //Luhn Algorithm  using
    private int calculateCheckDigit(String number){
        int sum=0;
        for (int i=0; i< number.length();i++){
         int digit= Character.getNumericValue(number.charAt(i));
         if (i%2==0){ //2 se divide kr rhe h
             digit*=2; //to 2 se multiply kr rhe h
             if (digit>9)  // 2 se multiply krne ke bad value 2 digit ki to ni hai, ye check kr rhe hai
                 digit-=9; //2digit ki value ka sum return ho jayega
         }
         sum+=digit;
        }
        return (10-(sum%10))%10;

    }

}
