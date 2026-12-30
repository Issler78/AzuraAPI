package br.com.issler.azura_api.clients.resilience;

import br.com.issler.azura_api.clients.exceptions.GatewayServiceException;

import java.util.function.Predicate;

public class GatewayCircuitBreakerPredicate implements Predicate<Throwable> {
    @Override
    public boolean test(Throwable throwable) {
        if(!(throwable instanceof GatewayServiceException exception)){
            return false;
        }

        return switch (exception.getType()){
            case CONNECT_TIMEOUT,
                 READ_TIMEOUT,
                 CONNECTION_FAILURE,
                 SERVICE_UNAVAILABLE,
                 RATE_LIMITED,
                 UNKNOWN -> true;
            case CLIENT_ERROR,
                 CIRCUIT_BREAKER_OPEN -> false;
        };
    }
}
