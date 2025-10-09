package com.jdt16.agenin.gateway.components.handler;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.jdt16.agenin.gateway.components.runtime.exception.CoreThrowHandler;
import com.jdt16.agenin.gateway.dto.response.RestApiResponse;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebExceptionHandler;
import reactor.core.publisher.Mono;

@Component
@Slf4j
@RequiredArgsConstructor
@Order(-2)
public class GatewayWebExceptionHandler implements WebExceptionHandler {
    private final ObjectMapper objectMapper;

    @Override
    public Mono<Void> handle(@NotNull ServerWebExchange exchange, @NotNull Throwable ex) {
        RestApiResponse<Object> restApiResponse = new RestApiResponse<>();

        if(exchange instanceof CoreThrowHandler coreThrowHandler) {
            restApiResponse.setRestAPIResponseCode(coreThrowHandler.getCoreThrowHandlerCode());
            restApiResponse.setRestAPIResponseMessage(coreThrowHandler.getCoreThrowHandlerMessage());

            exchange.getResponse().setStatusCode(
                    HttpStatusCode.valueOf(
                            restApiResponse.getRestAPIResponseCode()
                    )
            );
        }

        exchange.getResponse().getHeaders().setContentType(MediaType.APPLICATION_JSON);


        return exchange.getResponse().writeWith(
                Mono.fromSupplier(() -> {
                    try {
                        byte[] bytes = objectMapper.writeValueAsBytes(restApiResponse);

                        return exchange.getResponse().bufferFactory().wrap(bytes);
                    } catch (Exception e) {
                        return exchange.getResponse().bufferFactory().wrap(e.getMessage().getBytes());
                    }
                })
        );


    }


}
