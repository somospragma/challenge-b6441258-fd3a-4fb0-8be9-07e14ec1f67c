package com.pragma.chapter.backend.application.port.in;

import com.pragma.chapter.backend.domain.model.Client;

import java.util.List;

public interface ClientServicePort {
    Client getClientById(Long id);
    List<Client> getAllClients();
    Client createClient(Client client);
    void deleteClient(Long id);
}