package com.bank.gateway.ratelimit;

import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.ratelimit.KeyResolver;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;


/**API Rate limiting and Reactive Error handling**/
@Component
@Slf4j
public class UserKeyResolver implements KeyResolver {
    /** this method call each incoming request **/
    @Override
    public Mono<String> resolve(ServerWebExchange exchange) {
        System.out.println("API Rate Limiting key resolver called for request:-------- " + exchange.getRequest().getURI());
        return Mono.justOrEmpty(exchange.getRequest().getHeaders().getFirst("X-User-Id"))
                .switchIfEmpty(Mono.just(exchange.getRequest().getRemoteAddress().getAddress().getHostAddress()));
    }

}
