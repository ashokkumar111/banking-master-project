package com.bank.gateway.error;

import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebExceptionHandler;
import reactor.core.publisher.Mono;


import java.nio.charset.StandardCharsets;

/**We can make  Reactive Global Error and Non Reactive Global Error Handler
 * But This APi Gateway we are using WebFlux Reactive type ka use kr rhe hai esliye
 * we are using Reactive Global Error handler.
 * **/
@Component
@Order(-2)
@Slf4j
public class GlobalErrorHandler implements WebExceptionHandler {

  /*  @Override
    public Mono<Void> handle(ServerWebExchange exchange, Throwable ex) {
        exchange.getResponse().setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR);
        byte[] bytes="{\"error\":\"SYSTEM FAILURE\"}".getBytes(StandardCharsets.UTF_8);
        DataBuffer dataBuffer=exchange.getResponse().bufferFactory().wrap(bytes);
        return exchange.getResponse().writeWith(Mono.just(dataBuffer));
    }
*/


    @Override
    public Mono<Void> handle(ServerWebExchange exchange, Throwable ex) {

        HttpStatus status;
        String error;
        log.error("GLOBAL ERROR: path={}, exception={}", exchange.getRequest().getURI().getPath(), ex.getMessage(), ex);

        // 1. Authentication failure (expired/invalid JWT)
        if (ex instanceof AuthenticationException) {
            status = HttpStatus.UNAUTHORIZED;
            error = "UNAUTHORIZED";
        }
        // 2. Authorization failure (insufficient permissions)
        else if (ex instanceof AccessDeniedException) {
            status = HttpStatus.FORBIDDEN;
            error = "ACCESS_DENIED";
        }
        // 3. Other internal server errors
        else {
            status = HttpStatus.INTERNAL_SERVER_ERROR;
            error = "SYSTEM_FAILURE";
        }

        var response = exchange.getResponse();
        // Don't modify an already committed response
        if (response.isCommitted()) {
            return Mono.error(ex);
        }

        response.setStatusCode(status);
        response.getHeaders().setContentType(MediaType.APPLICATION_JSON);

        String responseBody = String.format(
                "{\"status\":%d,\"error\":\"%s\"}",
                status.value(),
                error
        );

        byte[] bytes = responseBody.getBytes(StandardCharsets.UTF_8);
        DataBuffer dataBuffer = response.bufferFactory().wrap(bytes);
        return response.writeWith(Mono.just(dataBuffer));
    }
}
