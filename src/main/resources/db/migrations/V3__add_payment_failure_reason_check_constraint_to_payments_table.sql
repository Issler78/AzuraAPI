ALTER TABLE payments
    ADD CONSTRAINT payments_failure_reason_check
    CHECK (failure_reason IN (
        'CONNECT_TIMEOUT',
        'READ_TIMEOUT',
        'CONNECTION_FAILURE',
        'RATE_LIMITED',
        'SERVICE_UNAVAILABLE',
        'CLIENT_ERROR',
        'CIRCUIT_BREAKER_OPEN',
        'BULKHEAD_FULL',
        'UNKNOWN'
    ));