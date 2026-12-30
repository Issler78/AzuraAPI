package br.com.issler.azura_api.clients.resilience;

import br.com.issler.azura_api.clients.enums.GatewayErrorType;
import br.com.issler.azura_api.clients.exceptions.GatewayServiceException;

import java.util.function.Predicate;

public class GatewayCircuitBreakerIgnorePredicate implements Predicate<Throwable> {
    @Override
    public boolean test(Throwable throwable) {
        return throwable instanceof GatewayServiceException exception
                && exception.getType() == GatewayErrorType.CLIENT_ERROR;
    }
}
