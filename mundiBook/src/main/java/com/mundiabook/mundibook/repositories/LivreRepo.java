package com.mundiabook.mundibook.repositories;

import com.mundiabook.mundibook.entities.Livre;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivreRepo extends JpaRepository<Livre, Long> {
}
