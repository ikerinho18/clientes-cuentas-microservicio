package com.ipr.clientescuentasmicroservicio.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ipr.clientescuentasmicroservicio.entities.CuentaBancaria;

public interface CuentaBancariaRepository extends JpaRepository<CuentaBancaria, Long> {

}
