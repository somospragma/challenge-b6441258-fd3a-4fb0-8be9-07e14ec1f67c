package com.pragma.chapter.backend.application.service;

import com.pragma.chapter.backend.domain.model.Client;
import com.pragma.chapter.backend.infrastructure.adapter.out.persistence.ClientRepository;
import com.pragma.chapter.backend.infrastructure.adapter.out.cache.RedisCacheAdapter;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import java.util.Collections;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
public class ClientServiceTest {

    @Autowired
    private ClientService clientService;

    @MockBean
    private ClientRepository clientRepository;

    @MockBean
    private RedisCacheAdapter redisCacheAdapter;

    @Test
    public void testCreateClient() {
        Client client = new Client("John Doe", "john.doe@example.com");
        Mockito.when(clientRepository.save(client)).thenReturn(client);
        Client savedClient = clientService.createClient(client);
        assertNotNull(savedClient);
        assertEquals("John Doe", savedClient.getName());
    }

    @Test
    public void testGetAllClients() {
        Mockito.when(clientRepository.findAll()).thenReturn(Collections.singletonList(new Client()));
        List<Client> clients = clientService.getAllClients();
        assertNotNull(clients);
        assertEquals(1, clients.size());
    }
}