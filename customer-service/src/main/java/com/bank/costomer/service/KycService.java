package com.bank.costomer.service;

import com.bank.costomer.entity.Customer;
import com.bank.costomer.entity.KycDetails;
import com.bank.costomer.enums.CustomerStatus;
import com.bank.costomer.enums.KycStatus;
import com.bank.costomer.repository.CustomerRepository;
import com.bank.costomer.repository.KycRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class KycService {
    private final CustomerRepository customerRepository;
    private final KycRepository kycRepository;

    public KycDetails submitKyc(Long customerId, KycDetails request){
        Customer customer=customerRepository.findById(customerId).orElseThrow(()->new RuntimeException("User not found"));
        request.setCustomer(customer);
        request.setKycStatus(KycStatus.PENDING);
       return kycRepository.save(request);
    }

    public KycDetails getKycDetail(Long customerId){
     return kycRepository.findByCustomerId(customerId).orElseThrow(()->new RuntimeException("Kyc not found"));
    }
    public KycDetails updateKyc(Long customerId, KycDetails request){
        KycDetails kyc = getKycDetail(customerId);
        kyc.setPanNumber(request.getPanNumber());
        kyc.setAadharNumber(request.getAadharNumber());
        return kycRepository.save(kyc);
    }
    /**jb yaha pr hm kyc verify kr rhe hai, to hm yaha pr bass status change kr rhe h,
     *  ki verify ho gya kyc and customer ka status bhi change kr rhe hai. but real
     *  bank application me, PAN and AADHARCARD check krne ke liye Paid service hoti
     *  hai, Government Api hoti hai(third parti api ). jinke throgh Pan and Aadhar
     *  check hote hai   **/

    public void approveKyc(Long kycId){
        KycDetails kyc = kycRepository.findById(kycId).orElseThrow(()->new RuntimeException("Kyc not found"));
        kyc.setKycStatus(KycStatus.VERIFIED);  //kyc status change
        Customer customer=kyc.getCustomer();
        customer.setCustomerStatus(CustomerStatus.ACTIVE); // customer status change
        customerRepository.save(customer);
        kycRepository.save(kyc);
    }
    public void rejectKyc(Long kycId){
        KycDetails kyc=kycRepository.findById(kycId).orElseThrow(()->new RuntimeException("Kyc not found"));
        kyc.setKycStatus(KycStatus.REJECTED);
        kycRepository.save(kyc);
    }
}
