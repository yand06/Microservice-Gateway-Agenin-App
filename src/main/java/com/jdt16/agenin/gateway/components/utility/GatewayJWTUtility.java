package com.jdt16.agenin.gateway.components.utility;

import com.jdt16.agenin.gateway.components.handler.GatewayErrorHandler;
import com.jdt16.agenin.gateway.configuration.GatewayUserInfoConfiguration;
import com.jdt16.agenin.gateway.dto.response.RestApiError;
import com.jdt16.agenin.gateway.services.module.login.MUserLoginImplementation;
import com.nimbusds.jose.crypto.RSADecrypter;
import com.nimbusds.jwt.EncryptedJWT;
import com.nimbusds.jwt.JWTClaimsSet;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.security.interfaces.RSAPrivateKey;
import java.util.UUID;

import static com.jdt16.agenin.gateway.configuration.GatewayJWTConfiguration.loadPrivateKey;

@Component
@Slf4j
@RequiredArgsConstructor
public class GatewayJWTUtility {

    private final GatewayErrorHandler gatewayErrorHandler;
    private final MUserLoginImplementation mUserLoginImplementation;


    public String getJWTSubject(
            JWTClaimsSet jwtClaimsSet
    ) {
        return jwtClaimsSet.getSubject();
    }


    public boolean isTokenValid(JWTClaimsSet jwtClaimsSet, UserDetails userDetails){
        final String userName = getJWTSubject(jwtClaimsSet);
        log.info("username ---{}", userName);
        log.info("details ---{}", userDetails.getUsername());
//        boolean isTokenExpired = getIfTokenIsExpired(jwtToken);
        return userName.equals(userDetails.getUsername());
//        return !isTokenExpired && isTokenUserSameAsDatabase;

    }

    public Mono<UserDetails> getUserDetails(String userId, ServerWebExchange exchange) {
        return Mono.defer(() ->
                Mono.justOrEmpty(mUserLoginImplementation.findByUserID(UUID.fromString(userId))
                                .map(GatewayUserInfoConfiguration::new))
                        .switchIfEmpty(gatewayErrorHandler.createError(exchange, RestApiError.ACCOUNT_NOT_FOUND))
        );
    }

    public JWTClaimsSet validateClaimsSet(String token) {

        JWTClaimsSet jwtClaimsSet = null;

        try {
            EncryptedJWT encryptedJWT = EncryptedJWT.parse(token);
            RSAPrivateKey privateKey = loadPrivateKey("certificate/private-key.pem");
            RSADecrypter rsaDecrypter = new RSADecrypter(privateKey);
            encryptedJWT.decrypt(rsaDecrypter);

            jwtClaimsSet = encryptedJWT.getJWTClaimsSet();
        } catch (Exception e) {
            log.error("[GATEWAY_JWT_UTILITY:_validateClaimsSet] ERROR while validating access token", e);
        }

        return jwtClaimsSet;

    }
}
