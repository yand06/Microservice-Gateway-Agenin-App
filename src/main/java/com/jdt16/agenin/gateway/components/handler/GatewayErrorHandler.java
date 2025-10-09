package com.jdt16.agenin.gateway.components.handler;

import com.jdt16.agenin.gateway.components.runtime.exception.CoreThrowHandler;
import com.jdt16.agenin.gateway.dto.response.RestApiError;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ServerWebExchange;

import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class GatewayErrorHandler {

    public <T> Mono<T> createError(
            @NonNull  ServerWebExchange serverWebExchange, RestApiError restApiError) {
        return CoreThrowHandler.create(serverWebExchange, restApiError)
                .flatMap(Mono::error);
    }
}
