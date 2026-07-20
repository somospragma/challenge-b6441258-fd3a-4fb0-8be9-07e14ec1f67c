package com.pragma.chapter.backend.application.service;

import com.pragma.chapter.backend.application.port.in.ClientServicePort;
import com.pragma.chapter.backend.domain.model.Client;
import com.pragma.chapter.backend.infrastructure.adapter.out.persistence.ClientRepository;
import com.pragma.chapter.backend.infrastructure.adapter.out.cache.RedisCacheAdapter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ClientService implements ClientServicePort {

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private RedisCacheAdapter redisCacheAdapter;

    @Override
    public Client getClientById(Long id) {
        return redisCacheAdapter.getClientFromCache(id);
    }

    @Override
    public List<Client> getAllClients() {
        return clientRepository.findAll();
    }

    @Override
    public Client createClient(Client client) {
        Client savedClient = clientRepository.save(client);
        redisCacheAdapter.saveClientToCache(savedClient);
        return savedClient;
    }

    @Override
    public void deleteClient(Long id) {
        clientRepository.deleteById(id);
        redisCacheAdapter.deleteClientFromCache(id);
    }
}