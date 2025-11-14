package com.salesianostriana.dam.apirestspringboot.repository;

import com.salesianostriana.dam.apirestspringboot.model.Monumento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MonumentoRepository extends JpaRepository<Monumento, Long>{}