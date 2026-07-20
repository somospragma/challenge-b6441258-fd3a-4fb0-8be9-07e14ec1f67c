package com.pragma.chapter.backend.infrastructure.adapter.out.persistence;

import com.pragma.chapter.backend.domain.model.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {}