package com.jdt16.agenin.gateway.components.helper;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class RestApiPath {
    public static final String AUTH = "/user/";
    public static final String TRANSACTION = "/transaction/";
    /* GATEWAY ROUTE URL CONFIGURATION */
    public static final String ROUTE_USER_ID = "rest-api-user-service";
    public static final String ROUTE_TRANSACTION_ID = "rest-api-transaction-service";
}