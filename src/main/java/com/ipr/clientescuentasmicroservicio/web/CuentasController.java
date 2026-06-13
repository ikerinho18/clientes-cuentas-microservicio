package com.ipr.clientescuentasmicroservicio.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ipr.clientescuentasmicroservicio.dtos.CuentaBancariaDTO;
import com.ipr.clientescuentasmicroservicio.entities.CuentaBancaria;
import com.ipr.clientescuentasmicroservicio.services.cuentas.CuentasService;
import com.ipr.clientescuentasmicroservicio.validation.CuentaBancariaGruposValidacion;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.log4j.Log4j2;

@RestController
@RequestMapping("/cuentas")
@Tag(name = "Cuentas", description = "Gestión de cuentas bancarias.")
@Log4j2
public class CuentasController {

    private final CuentasService cuentasService;

    public CuentasController(CuentasService cuentasService) {
        this.cuentasService = cuentasService;
    }

    @PostMapping
    @Operation(summary = "Dar de alta una nueva cuenta", description = "Se crea una nueva cuenta bancaria para el cliente especificado. Si el cliente no existe se crea.")
    public ResponseEntity<CuentaBancariaDTO> altaCuenta(
            @Validated(CuentaBancariaGruposValidacion.crearCuenta.class) @RequestBody CuentaBancariaDTO cuentaBancariaDTO) {
        log.info("CuentasController.altaCuenta | Se recibe la petición para crear una nueva cuenta.");

        CuentaBancaria cuentaBancaria = cuentasService.altaCuenta(cuentaBancariaDTO);
        cuentaBancariaDTO.setId(cuentaBancaria.getId());

        return new ResponseEntity<>(cuentaBancariaDTO, HttpStatus.CREATED);
    }

    @PutMapping("/{idCuenta}")
    @Operation(summary = "Actualizar el dinero de una cuenta", description = "Se actualiza el saldo de una cuenta bancaria existente.")
    public ResponseEntity<CuentaBancariaDTO> actualizarDineroCuenta(@PathVariable Long idCuenta,
            @Validated(CuentaBancariaGruposValidacion.actualizarCuenta.class) @RequestBody CuentaBancariaDTO cuentaBancariaDTO) {
        log.info(
                "CuentasController.actualizarDineroCuenta | Se recibe la petición para actualizar el dinero de la cuenta con ID: {}.",
                idCuenta);

        return new ResponseEntity<>(cuentasService.actualizarDineroCuenta(idCuenta, cuentaBancariaDTO.getTotal()),
                HttpStatus.OK);
    }

}
