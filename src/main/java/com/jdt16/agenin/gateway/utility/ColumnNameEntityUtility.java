package com.jdt16.agenin.gateway.utility;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class ColumnNameEntityUtility {

    // M_USERS columns name
    public static final String COLUMN_USERS_ID = "user_id";
    public static final String COLUMN_USERS_NAME = "user_name";
    public static final String COLUMN_USERS_EMAIL = "user_email";
    public static final String COLUMN_USERS_PASSWORD = "user_password";
    public static final String COLUMN_USERS_CREATED_DATE = "user_created_date";

    // M_PAYMENTS columns name
    public static final String COLUMN_PAYMENTS_ID = "payment_id";
    public static final String COLUMN_PAYMENTS_USER_ID = "user_id";
    public static final String COLUMN_PAYMENTS_EXTERNAL_REF = "payment_external_ref";
    public static final String COLUMN_PAYMENTS_AMOUNT = "payment_amount";
    public static final String COLUMN_PAYMENTS_CURRENCY = "payment_currency";
    public static final String COLUMN_PAYMENTS_METHOD = "payment_method";
    public static final String COLUMN_PAYMENTS_STATUS = "payment_status";
    public static final String COLUMN_PAYMENTS_REASON = "payment_reason";
    public static final String COLUMN_PAYMENTS_CREATED_DATE = "payment_created_date";
    public static final String COLUMN_PAYMENTS_UPDATED_DATE = "payment_updated_date";

    // T_PAYMENT_ATTEMPTS columns name
    public static final String COLUMN_PAYMENT_ATTEMPTS_ID = "payment_attempt_id";
    public static final String COLUMN_PAYMENT_ATTEMPTS_PAYMENT_ID = "payment_id";
    public static final String COLUMN_PAYMENT_ATTEMPTS_ACTION = "payment_attempt_action";
    public static final String COLUMN_PAYMENT_ATTEMPTS_STATUS = "payment_attempt_status";
    public static final String COLUMN_PAYMENT_ATTEMPTS_THIRDPARTIES_CODE = "payment_attempt_thirdparties_code";
    public static final String COLUMN_PAYMENT_ATTEMPTS_THIRDPARTIES_MESSAGE = "payment_attempt_thirdparties_message";
    public static final String COLUMN_PAYMENT_ATTEMPTS_IDEMPOTENCY_KEY = "payment_attempt_idempotency_key";
    public static final String COLUMN_PAYMENT_ATTEMPTS_OCCURED_AT = "payment_attempt_occured_at";

    // T_PAYMENT_EVENTS columns name
    public static final String COLUMN_PAYMENT_EVENTS_ID = "payment_event_id";
    public static final String COLUMN_PAYMENT_EVENTS_PAYMENT_ID = "payment_id";
    public static final String COLUMN_PAYMENT_EVENTS_TYPE = "payment_event_type";
    public static final String COLUMN_PAYMENT_EVENTS_PAYLOAD = "payment_event_payload";
    public static final String COLUMN_PAYMENT_EVENTS_OCCURED_DATE = "payment_event_occured_date";
    public static final String COLUMN_PAYMENT_EVENTS_KAFKA_PARTITION = "kafka_partition";
    public static final String COLUMN_PAYMENT_EVENTS_KAFKA_OFFSET = "kafka_offset";

    // T_PAYMENT_QRIS columns name
    public static final String COLUMN_PAYMENT_QRIS_ID = "payment_qris_id";
    public static final String COLUMN_PAYMENT_QRIS_PAYMENT_ID = "payment_id";
    public static final String COLUMN_PAYMENT_QRIS_THIRDPARTIES_TXN = "payment_thirdparties_txn";
    public static final String COLUMN_PAYMENT_QRIS_MERCHANT_ID = "merchant_id";
    public static final String COLUMN_PAYMENT_QRIS_ACQUIRER = "payment_qris_acquirer";
    public static final String COLUMN_PAYMENT_QRIS_GROSS_AMOUNT = "payment_gross_amount";
    public static final String COLUMN_PAYMENT_QRIS_QR_STRING = "payment_qr_string";
    public static final String COLUMN_PAYMENT_QRIS_EXPIRED_DATE = "payment_expired_date";
    public static final String COLUMN_PAYMENT_QRIS_TRANSACTION_DATE = "payment_transaction_date";
    public static final String COLUMN_PAYMENT_QRIS_STATUS = "payment_status";
    public static final String COLUMN_PAYMENT_QRIS_PAYLOAD = "payment_payload";
}
