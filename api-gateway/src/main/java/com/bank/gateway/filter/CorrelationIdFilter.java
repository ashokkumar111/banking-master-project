package com.bank.gateway.filter;

import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.UUID;

/**Adds or retrieves a correlation ID for each request to ensure traceability.**/
@Component
public class CorrelationIdFilter implements GlobalFilter, Ordered {
    private static final String correlationId="X-Correlation-Id";

    @Override
    public int getOrder() {
        return -2;         /** First this filter will be execute because we had (-2) very high priority**/
    }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        String currentCorrelationId=exchange.getRequest().getHeaders().getFirst(correlationId);
        if (currentCorrelationId==null){
            currentCorrelationId= UUID.randomUUID().toString();
            exchange.getResponse().getHeaders().add(correlationId,currentCorrelationId);
        }
        return chain.filter(exchange);
    }
}
