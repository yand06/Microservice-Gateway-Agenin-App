package com.jdt16.agenin.gateway.configuration;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jdt16.agenin.gateway.components.handler.GatewayServerAuthEntryPointJWT;
import com.jdt16.agenin.gateway.components.utility.GatewayJWTUtility;
import com.jdt16.agenin.gateway.components.utility.GatewayUtilityVariable;
import com.jdt16.agenin.gateway.components.webfilter.GatewayOauthWebFilter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.ReactiveAuthenticationManager;
import org.springframework.security.authentication.UserDetailsRepositoryReactiveAuthenticationManager;
import org.springframework.security.config.annotation.method.configuration.EnableReactiveMethodSecurity;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.SecurityWebFiltersOrder;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.core.userdetails.ReactiveUserDetailsService;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.server.SecurityWebFilterChain;
import org.springframework.security.web.server.context.WebSessionServerSecurityContextRepository;
import org.springframework.security.web.server.util.matcher.ServerWebExchangeMatchers;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.reactive.UrlBasedCorsConfigurationSource;
import org.springframework.web.cors.reactive.CorsWebFilter;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Configuration
@EnableWebFluxSecurity
@EnableReactiveMethodSecurity
@Slf4j
@RequiredArgsConstructor
public class GatewaySecurityConfiguration {
    private final ObjectMapper objectMapper;
    private final GatewayJWTUtility gatewayJWTUtility;
    private final Set<String> permittedPath;

    @Bean
    CorsWebFilter corsWebFilter() {
        CorsConfiguration corsConfiguration = new CorsConfiguration();
        corsConfiguration.setAllowedOrigins(GatewayUtilityVariable.ALLOWED_ORIGIN);
        corsConfiguration.setMaxAge(8000L);
        corsConfiguration.addAllowedHeader("*");
        corsConfiguration.addAllowedMethod("*");
        corsConfiguration.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", corsConfiguration);

        return new CorsWebFilter(source);

    }

    @Bean
    public RestClient.Builder restClientBuilder() {
        return RestClient.builder(new RestTemplate());
    }


    @Bean
    @Order(0)
    SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) {
        return http
                .securityMatcher(
                        ServerWebExchangeMatchers.pathMatchers(
                                "/api/v1/user/login",
                                "/api/v1/user/create"
                        )
                ).csrf(ServerHttpSecurity.CsrfSpec::disable)
                .authorizeExchange(ex -> ex.anyExchange().permitAll())
                .httpBasic(ServerHttpSecurity.HttpBasicSpec::disable)
                .build();
    }

    @Bean
    @Order(1)
    SecurityWebFilterChain protectedChain(
            ServerHttpSecurity http,
            ReactiveAuthenticationManager reactiveAuthenticationManager
    ) {
        var authEntryPointJwt = new GatewayServerAuthEntryPointJWT(objectMapper);
        return http
                .csrf(ServerHttpSecurity.CsrfSpec::disable)
                .authenticationManager(reactiveAuthenticationManager)
                .securityContextRepository(new WebSessionServerSecurityContextRepository())
                .authorizeExchange(ex -> ex
                        .pathMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                        .pathMatchers("/api/v1/user/profile").authenticated()
                        .pathMatchers("/api/v1/user/downlines").authenticated()
                        .pathMatchers("/api/v1/user/referral-code").authenticated()
                        .pathMatchers("/api/v1/user/update-commissions").authenticated()
                        .pathMatchers("/api/v1/transaction/mock-open-bank-account").authenticated()
                        .pathMatchers("/api/v1/transaction/balance-and-wallet").authenticated()
                        .pathMatchers("/api/v1/transaction/products").authenticated()
                        .pathMatchers("/api/v1/transaction/customers").authenticated()
                        .pathMatchers("/api/v1/transaction/transfer-to-wallet").authenticated()
                        .anyExchange().authenticated()
                )
                .addFilterAfter(new GatewayOauthWebFilter(objectMapper, gatewayJWTUtility),
                        SecurityWebFiltersOrder.HTTP_BASIC)
                .exceptionHandling(ex -> ex.authenticationEntryPoint(authEntryPointJwt))
                .httpBasic(ServerHttpSecurity.HttpBasicSpec::disable)
                .build();
    }

    @Bean
    public ReactiveAuthenticationManager reactiveAuthenticationManager(
            ReactiveUserDetailsService userDetailsService
    ) {
        var authenticationManager = new UserDetailsRepositoryReactiveAuthenticationManager(userDetailsService);
        authenticationManager.setPasswordEncoder(passwordEncoder());

        return authenticationManager;
    }

    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }


    @Bean
    public ReactiveUserDetailsService userDetailsService(GatewayJWTUtility gatewayJWTUtility) {
        return username -> Mono.deferContextual(context -> {
            ServerWebExchange exchange = context.get(ServerWebExchange.class);

            log.info("Username: {}", username);

            return gatewayJWTUtility.getUserDetails(username, exchange)
                    .flatMap(u -> {
                        List<String> roles = new ArrayList<>();
                        roles.add("ACCESS_API");
                        return Mono.just(User
                                .withUsername(u.getUsername())
                                .password(u.getPassword())
                                .authorities(roles.toArray(new String[0]))
                                .build());
                    })
                    .switchIfEmpty(Mono.empty());
        });
    }

}
