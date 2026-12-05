package com.bank.gateway.filter;

import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;
import java.util.UUID;

@Component
@Slf4j
public class BankingRequestLoggingFilter implements GlobalFilter, Ordered {

    @Override
    public int getOrder() {
        return -1;    /** this is use for priority  1=low priority and -1= high priority, -2=very high priority**/
    }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        long startTime=System.currentTimeMillis();
        String requestId = UUID.randomUUID().toString();
        exchange.getResponse().getHeaders().add("X-request-id",requestId);
        String path=exchange.getRequest().getURI().getPath();
        String method=exchange.getRequest().getMethod().name();
        String user=exchange.getRequest().getHeaders().getFirst("X-User-Id");
        log.info("[REQ] id={} user={} method={} path={}", requestId, user, method, path);
        return chain.filter(exchange).doOnSuccess(v-> {
            long timeTaken = System.currentTimeMillis()-startTime;
            log.info("[Res] id={} status={} time={}ms", requestId, exchange.getResponse().getStatusCode(), timeTaken);
        }).doOnError(ex->{
            long timeTaken=System.currentTimeMillis()-startTime;
            log.error("[err] id={} method={} path={} time={}ms error={}", requestId, method, path, timeTaken,ex);
        });
    }
}
