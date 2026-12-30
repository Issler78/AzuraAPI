package br.com.issler.azura_api.clients.resilience;

import br.com.issler.azura_api.clients.exceptions.GatewayServiceException;

import java.util.function.Predicate;

public class GatewayRetryPredicate implements Predicate<Throwable> {
    @Override
    public boolean test(Throwable throwable) {
        if(!(throwable instanceof GatewayServiceException exception)){
            return false;
        }

        return switch (exception.getType()) {
            case CONNECT_TIMEOUT,
                 READ_TIMEOUT,
                 CONNECTION_FAILURE,
                 SERVICE_UNAVAILABLE -> true;
            case RATE_LIMITED,
                 CLIENT_ERROR,
                 UNKNOWN,
                 CIRCUIT_BREAKER_OPEN -> false;
        };
    }
}
