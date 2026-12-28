package br.com.issler.azura_api.services;

import br.com.issler.azura_api.clients.GatewayClient;
import br.com.issler.azura_api.clients.enums.GatewayErrorType;
import br.com.issler.azura_api.clients.exceptions.GatewayServiceException;
import br.com.issler.azura_api.database.models.PaymentEntity;
import io.github.resilience4j.retry.Retry;
import io.github.resilience4j.retry.RetryRegistry;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
@ActiveProfiles(profiles = "test")
@Transactional
public class GatewayClientConnectTimeoutTest {

    @Autowired
    private GatewayClient gatewayClient;

    @Autowired
    private RetryRegistry retryRegistry;

    @DynamicPropertySource
    static void properties(DynamicPropertyRegistry registry){
        registry.add("spring.external.gateway-url", () -> "http://192.0.2.1:80");
    }

    @Test
    @DisplayName("Should return connect timeout exception")
    void returnConnectTimeoutException(){
        Retry retry = retryRegistry.retry("fakeGateway");
        AtomicInteger retryCount = new AtomicInteger(0);
        retry.getEventPublisher().onRetry(event -> retryCount.incrementAndGet()); // config to count the number of retries

        GatewayServiceException exception = assertThrows(GatewayServiceException.class, () -> {
            gatewayClient.send(new PaymentEntity(), "00000000000", UUID.randomUUID());
        });

        assertEquals(GatewayErrorType.CONNECT_TIMEOUT, exception.getType());
        assertEquals(3, retryCount.get());
    }
}
