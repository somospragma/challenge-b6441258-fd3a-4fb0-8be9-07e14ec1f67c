package com.pragma.cache;

import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.stereotype.Component;

@Component
public class CacheMissHandler {

    private final CacheManager cacheManager;

    public CacheMissHandler(CacheManager cacheManager) {
        this.cacheManager = cacheManager;
    }

    public String handleCacheMiss(String orderId) {
        Cache cache = cacheManager.getCache("orders");
        if (cache == null) {
            throw new IllegalStateException("Cache 'orders' not found");
        }
        return "Cache miss for order " + orderId;
    }
}