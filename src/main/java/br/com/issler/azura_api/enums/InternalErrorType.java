package br.com.issler.azura_api.enums;

import br.com.issler.azura_api.contracts.PaymentFailureReasonType;

public enum InternalErrorType implements PaymentFailureReasonType {
    BULKHEAD_FULL
}
