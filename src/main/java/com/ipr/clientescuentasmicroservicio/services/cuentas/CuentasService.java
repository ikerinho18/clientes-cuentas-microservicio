package com.ipr.clientescuentasmicroservicio.services.cuentas;

import java.math.BigDecimal;

import org.springframework.dao.EmptyResultDataAccessException;

import com.ipr.clientescuentasmicroservicio.dtos.CuentaBancariaDTO;
import com.ipr.clientescuentasmicroservicio.entities.CuentaBancaria;

public interface CuentasService {

    public CuentaBancaria altaCuenta(CuentaBancariaDTO cuentaBancariaDTO);

    public CuentaBancariaDTO actualizarDineroCuenta(Long idCuenta, BigDecimal total)
            throws EmptyResultDataAccessException;

}
