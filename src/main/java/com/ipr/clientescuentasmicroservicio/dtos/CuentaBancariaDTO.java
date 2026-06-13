package com.ipr.clientescuentasmicroservicio.dtos;

import java.math.BigDecimal;

import com.ipr.clientescuentasmicroservicio.validation.CuentaBancariaGruposValidacion;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CuentaBancariaDTO {

    private Long id;

    @NotNull(groups = { CuentaBancariaGruposValidacion.crearCuenta.class })
    @NotEmpty(groups = { CuentaBancariaGruposValidacion.crearCuenta.class })
    private String tipoCuenta;

    @NotNull(groups = { CuentaBancariaGruposValidacion.crearCuenta.class,
            CuentaBancariaGruposValidacion.actualizarCuenta.class })
    private BigDecimal total;

    @NotNull(groups = { CuentaBancariaGruposValidacion.crearCuenta.class })
    @NotEmpty(groups = { CuentaBancariaGruposValidacion.crearCuenta.class })
    private String dniCliente;
}
