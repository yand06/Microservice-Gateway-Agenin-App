package com.jdt16.agenin.gateway.utility;


import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class TableNameEntityUtility {
    public static final String TABLE_USERS = "M_USERS";
    public static final String TABLE_PAYMENTS = "M_PAYMENTS";
    public static final String TABLE_PAYMENT_ATTEMPTS = "T_PAYMENTS_ATTEMPTS";
    public static final String TABLE_PAYMENT_EVENTS = "T_PAYMENTS_EVENTS";
    public static final String TABLE_PAYMENT_QRIS = "T_PAYMENTS_QRIS";
}
