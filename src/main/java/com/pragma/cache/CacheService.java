package com.pragma.cache;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class CacheService {

    @Cacheable(value = "orders", key = "#orderId")
    public String getOrderDetails(String orderId) {
        // Simulate database call
        return "Order details for " + orderId;
    }
}