package br.com.issler.azura_api.clients.enums;

import br.com.issler.azura_api.contracts.PaymentFailureReasonType;

public enum GatewayErrorType implements PaymentFailureReasonType {
    CONNECT_TIMEOUT,
    READ_TIMEOUT,
    CONNECTION_FAILURE,

    RATE_LIMITED,
    SERVICE_UNAVAILABLE,

    CLIENT_ERROR,

    UNKNOWN,

    CIRCUIT_BREAKER_OPEN
}
