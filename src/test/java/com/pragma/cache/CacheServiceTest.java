package com.pragma.cache;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
public class CacheServiceTest {

    @Autowired
    private CacheService cacheService;

    @Test
    public void testGetOrderDetails() {
        String orderId = "123";
        String details = cacheService.getOrderDetails(orderId);
        assertEquals("Order details for 123", details);
    }
}