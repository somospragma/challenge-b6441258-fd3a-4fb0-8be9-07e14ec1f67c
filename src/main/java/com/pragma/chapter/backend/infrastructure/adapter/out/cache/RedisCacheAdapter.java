package com.pragma.chapter.backend.infrastructure.adapter.out.cache;

import com.pragma.chapter.backend.domain.model.Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

@Component
public class RedisCacheAdapter {

    @Autowired
    private RedisTemplate<String, Client> redisTemplate;

    public Client getClientFromCache(Long id) {
        return redisTemplate.opsForValue().get("client:" + id);
    }

    public void saveClientToCache(Client client) {
        redisTemplate.opsForValue().set("client:" + client.getId(), client);
    }

    public void deleteClientFromCache(Long id) {
        redisTemplate.delete("client:" + id);
    }
}