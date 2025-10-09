package com.jdt16.agenin.gateway.components.webfilter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jdt16.agenin.gateway.components.utility.GatewayJWTUtility;
import com.nimbusds.jwt.JWTClaimsSet;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.Ordered;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.ReactiveSecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;
import reactor.core.publisher.Mono;

import static com.jdt16.agenin.gateway.components.utility.GatewayUtilityVariable.HEADER_AUTHORIZATION_NAME_TOKEN;
import static com.jdt16.agenin.gateway.components.utility.GatewayUtilityVariable.HEADER_NAME_USER_ID;

@Component
@Slf4j
@AllArgsConstructor
public class GatewayOauthWebFilter implements WebFilter, Ordered {
    private final ObjectMapper objectMapper;
    private final GatewayJWTUtility gatewayJWTUtility;


    @Override
    public int getOrder() {
        return -1;
    }

    @Override
    public Mono<Void> filter(@NotNull ServerWebExchange exchange, @NotNull WebFilterChain chain) {
        JWTClaimsSet jwtClaimsSet;
        String URI_PATH = exchange.getRequest().getURI().getPath();

        log.info("EXCHANGE GET REQUEST --- {}", exchange.getRequest().getMethod().name());

        if(exchange.getRequest().getMethod().name().equals("OPTIONS")) {
            return chain.filter(exchange);
        }

        ServerHttpRequest mutatedRequest = exchange.getRequest();


        ServerHttpRequest.Builder builder = exchange.getRequest().mutate();

        String authenticationToken = exchange.getRequest().getHeaders().getFirst(HEADER_AUTHORIZATION_NAME_TOKEN);

        if (authenticationToken != null && !authenticationToken.trim().isEmpty()) {
            authenticationToken = authenticationToken.substring(7);

            jwtClaimsSet = gatewayJWTUtility.validateClaimsSet(authenticationToken);


            if(jwtClaimsSet != null) {
                // Example: Extract some claims from the token to set as headers
                String userId = (String) jwtClaimsSet.getClaim("USER_ID");

                builder.header(HEADER_NAME_USER_ID, userId);


                Mono<UserDetails> utilityUserDetails = gatewayJWTUtility.getUserDetails(userId, exchange);

                mutatedRequest = builder.build();
                ServerWebExchange mutatedExchange = exchange.mutate().request(mutatedRequest).build();

                return utilityUserDetails
                        .filter(userDetails -> gatewayJWTUtility.isTokenValid(jwtClaimsSet, userDetails))
                        .flatMap(userDetails ->
                                setAuthentication(userDetails, mutatedExchange, chain));

            }

        }

        mutatedRequest = builder.build();
        ServerWebExchange mutatedExchange = exchange.mutate().request(mutatedRequest).build();

        return chain.filter(mutatedExchange);
    }

    private Mono<Void> setAuthentication(UserDetails userDetails, ServerWebExchange exchange, WebFilterChain chain) {
        return chain.filter(exchange)
                .contextWrite(ReactiveSecurityContextHolder.withAuthentication(
                        new UsernamePasswordAuthenticationToken(userDetails, userDetails.getPassword(), userDetails.getAuthorities())
                ));
    }
}
