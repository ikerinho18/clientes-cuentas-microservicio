package com.ipr.clientescuentasmicroservicio.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ipr.clientescuentasmicroservicio.entities.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, String> {

}
