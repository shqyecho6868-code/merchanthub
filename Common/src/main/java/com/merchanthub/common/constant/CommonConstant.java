package com.merchanthub.common.constant;

public class CommonConstant {

    // The JWT secret lives in config merchanthub.jwt.secret (see JwtCodec); token lifetimes are in JwtProperties

    /** Redis key prefix of the currently valid access token per account (user-tenant writes it, gateway / realtime compare against it) */
    public static final String ACCESS_TOKEN_PREFIX = "access:token:";

    /** Redis key prefix of the currently valid refresh token per account */
    public static final String REFRESH_TOKEN_PREFIX = "refresh:token:";
}
