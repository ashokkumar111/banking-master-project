package com.bank.authservice.event;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.security.authentication.event.AuthenticationSuccessEvent;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class LoginSuccessEventListener {
 /**
  * yaha pr jo "AuthenticationSuccessEvent" class hai, success full login ko represent krti hai.
  * Mtlb jb Authentication process complete ho jata and user validate ho jata h tb security
  * ek event publish krti hai and esi event ke under ek authenticate object milta h jiske
  * under kafi saari information hoti h like userName, roll, credentials, authentication status,
  * kafi sari information hoti h jinka use hum apni functionalitu ko achive krne me use krte hai
  *
  * **/
    @EventListener
    public void onSuccess(AuthenticationSuccessEvent event){
        log.info("Login success user{} ",event.getAuthentication().getName() );

    }

}
