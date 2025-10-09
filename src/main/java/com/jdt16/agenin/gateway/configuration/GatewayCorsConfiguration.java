package com.jdt16.agenin.gateway.configuration;

import com.jdt16.agenin.gateway.components.utility.GatewayUtilityVariable;
import lombok.NonNull;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.http.HttpMethod;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.List;

public class GatewayCorsConfiguration implements GatewayFilter {


    @Override
    public Mono<Void> filter(
            @NonNull ServerWebExchange exchange,
            @NonNull GatewayFilterChain chain) {
        String origin = exchange.getRequest().getHeaders().getOrigin();

        if(origin != null && GatewayUtilityVariable.ALLOWED_ORIGIN.contains(origin)) {
            exchange.getResponse().getHeaders().setAccessControlAllowOrigin(origin);
            exchange.getResponse().getHeaders().setAccessControlAllowCredentials(true);
            exchange.getResponse().getHeaders().setAccessControlAllowMethods(
                    List.of(
                            HttpMethod.GET,
                            HttpMethod.POST,
                            HttpMethod.PUT,
                            HttpMethod.DELETE,
                            HttpMethod.OPTIONS
                    )
            );
            exchange.getResponse().getHeaders().setAccessControlAllowHeaders(
                    List.of(
                            "Content-Type",
                            "Authorization"
                    )
            );
        }

        return chain.filter(exchange);
    }

}
