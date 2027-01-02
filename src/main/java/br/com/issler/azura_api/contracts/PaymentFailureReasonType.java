package br.com.issler.azura_api.contracts;

import br.com.issler.azura_api.clients.enums.GatewayErrorType;
import br.com.issler.azura_api.enums.InternalErrorType;

import java.util.Arrays;
import java.util.Optional;

public interface PaymentFailureReasonType {
    String name();

    static PaymentFailureReasonType fromName(String value) {
        if (value == null) return null;

        return findInEnum(InternalErrorType.class, value)
                .or(() -> findInEnum(GatewayErrorType.class, value))
                .orElseThrow(() -> new IllegalArgumentException("Payment failure reason not found: " + value));
    }

    // This method is used to find a PaymentFailureReasonType in a given enum class by its name
    // specifically E extends PaymentFailureReasonType to use e.name() and cast to PaymentFailureReasonType to save later on DB
    private static <E extends PaymentFailureReasonType> Optional<PaymentFailureReasonType> findInEnum(Class<E> enumClass, String value) {
        return Arrays.stream(enumClass.getEnumConstants())
                .filter(e -> e.name().equals(value))
                .map(PaymentFailureReasonType.class::cast)
                .findFirst();
    }
}
