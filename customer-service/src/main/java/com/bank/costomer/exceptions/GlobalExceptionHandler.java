package com.bank.costomer.exceptions;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    /**
     * Intervewer: explain internal working of GlobalException handler.
     * Ans: Jese hi application start hota h,Apka jo spring boot mechenism
     * hai bo all class ko check/scan krta hai and jb bhi usko kisi class me
     * usko @RestControllerAdvice mill jata hai to bo us class ko register kr
     * leta hai apne pass. eske bad koi client jb bhi koi api hit krta hai to bo
     * Dispatcher Servlet ke pass ati hai and Dispatcher servlet decide krta hai ki
     * konse controller ka konsa method called hoga and agar us method me koi exception
     * aa jati hai and us exception ko apne try catch ke through handle nhi kiya hota h
     * to bo dekhta hai, kya apne exception propogate kiya h mtlb kya apne waha pr
     * exception through ki hai, agar exception through ki hoti hai to bo inernally
     * ek mechenism start krta hai jise Handler Exception resolver bolte hai, ye check
     * krta h jo global exception handler hai usme apne jitne bhi add exception handler
     * use kiye hai unme, jo particuler exception aai hai use handle kr rhe ho ya nahi,
     * yadi use koi Matching handler  mil jata hai to bo us handler ko call krta hai,
     * jisse aap apne exception ke liye koi bhi custome response return kr skte hai.
     * this is how its working.
     *
     * **/

    @ExceptionHandler(ResourceNotFoundException.class)
    public Map<String, String> handleNotFound(ResourceNotFoundException exception) {
        return Map.of("error", exception.getMessage());
    }

}
