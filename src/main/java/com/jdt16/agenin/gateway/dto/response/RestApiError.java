package com.jdt16.agenin.gateway.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NonNull;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.Locale;

@Getter
@AllArgsConstructor
@Slf4j
public enum RestApiError {
    X_AUTH_ACCESS_KEY(HttpStatus.UNAUTHORIZED.value(), "AUTHENTICATION IS NOT VALID"),
    ACCOUNT_NOT_FOUND(HttpStatus.BAD_REQUEST.value(), "ACCOUNT IS NOT FOUND"),

    INTERNAL_SERVER_ERROR(HttpStatus.INTERNAL_SERVER_ERROR.value(), "ERROR, INTERNAL SERVER, PLEASE TRY AGAIN LATER.");

    private final int restApiErrorCode;
    private final String restApiErrorMessage;

    public Mono<RestApiErrorDTO> getRestApiError(@NonNull ServerWebExchange serverWebExchange) {
        return Mono.deferContextual(context -> {

            String language = serverWebExchange.getRequest().getHeaders().getFirst("Accept-Language");
            log.info("ACCEPT-LANGUAGE ---- {}", language);

            Locale locale = language != null ? Locale.forLanguageTag(language) : Locale.ENGLISH;


            return Mono.just(new RestApiErrorDTO(
                    this.restApiErrorCode,
                    this.restApiErrorMessage
            ));
        });
    }
}
