package com.jdt16.agenin.gateway.configuration;


import com.jdt16.agenin.gateway.components.helper.RestApiPath;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.annotation.CrossOrigin;
import reactor.core.publisher.Mono;


@Configuration
@Slf4j
@CrossOrigin(origins = "http://localhost:5173/")
public class GatewayRouteConfiguration {

    @Value("${service.rest-api-user-service.url}")
    private String REST_API_USER_SERVICE;

    @Value("${service.rest-api-transaction-service.url}")
    private String REST_API_TRANSACTION_SERVICE;


    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        log.info("REST-API --- {}", REST_API_USER_SERVICE);
        return builder.routes()
                .route(RestApiPath.ROUTE_USER_ID, r -> r.path(RestApiPath.AUTH)
                        .filters(f -> f.modifyResponseBody(String.class, String.class,
                                (exchange, originalBody) -> {
                                    return Mono.just(originalBody); // Return unmodified or transformed body
                                }))
                        .uri(REST_API_USER_SERVICE))
                .route(RestApiPath.ROUTE_TRANSACTION_ID, r -> r.path(RestApiPath.TRANSACTION)
                        .filters(f -> f.modifyResponseBody(String.class, String.class,
                                (exchange, originalBody) -> {
                                    return Mono.just(originalBody); // Return unmodified or transformed body
                                }))
                        .uri(REST_API_TRANSACTION_SERVICE))
                .build();

    }


}