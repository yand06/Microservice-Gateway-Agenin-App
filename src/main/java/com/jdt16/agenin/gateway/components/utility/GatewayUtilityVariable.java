package com.jdt16.agenin.gateway.components.utility;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class GatewayUtilityVariable {
    public static final String HEADER_AUTHORIZATION_NAME_TOKEN = "Authorization";
    public static final String HEADER_NAME_USER_ID = "X-User-ID";
    public static final String HEADER_NAME_USER_IP = "X-User-IP";

    public static final List<String> ALLOWED_ORIGIN = List.of(
        "http://localhost:5173"
    );
}
