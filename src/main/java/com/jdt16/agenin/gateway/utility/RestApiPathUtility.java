package com.jdt16.agenin.gateway.utility;


import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class RestApiPathUtility {
    public static final String API_PATH = "/api";
    public static final String API_VERSION = "/v1";
    public static final String API_PATH_MODULE = "/module";
    public static final String API_PATH_USER = "/user";
    public static final String API_PATH_FOO = "/foo";
    public static final String API_PATH_MODULE_CREATE_USER = "/create";
    public static final String API_PATH_MODULE_GET_USER = "/list";
}
