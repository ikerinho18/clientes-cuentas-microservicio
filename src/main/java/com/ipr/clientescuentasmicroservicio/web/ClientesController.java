package com.ipr.clientescuentasmicroservicio.web;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ipr.clientescuentasmicroservicio.dtos.ClienteDTO;
import com.ipr.clientescuentasmicroservicio.services.clientes.ClientesSearchService;
import com.ipr.clientescuentasmicroservicio.utils.ClienteFilter;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.log4j.Log4j2;

@RestController
@RequestMapping("/clientes")
@Tag(name = "Clientes", description = "Operaciones de búsqueda y gestión de clientes.")
@Log4j2
public class ClientesController {

    private static final int MAYORIA_EDAD = 18;

    private final ClientesSearchService clientesSearchService;

    public ClientesController(ClientesSearchService clientesSearchService) {
        this.clientesSearchService = clientesSearchService;
    }

    @GetMapping
    @Operation(summary = "Buscar todos los clientes registrados", description = "Se devuelve la lista completa de clientes registrados junto con sus cuentas bancarias.")
    public ResponseEntity<List<ClienteDTO>> findAllClientes() {
        log.info("ClientesController.findAllClientes | Se recibe la petición para obtener todos los clientes.");
        return new ResponseEntity<>(clientesSearchService.findAllClientes(), HttpStatus.OK);
    }

    @GetMapping("/mayores-de-edad")
    @Operation(summary = "Buscar clientes mayores de edad", description = "Se devuelve la lista de clientes que son mayores de edad junto con sus cuentas bancarias.")
    public ResponseEntity<List<ClienteDTO>> findClientesMayoresDeEdad() {
        log.info(
                "ClientesController.findClientesMayoresDeEdad | Se recibe la petición para obtener clientes mayores de edad.");
        ClienteFilter clienteFilter = new ClienteFilter();
        clienteFilter.setEdadMinima(MAYORIA_EDAD);

        return new ResponseEntity<>(clientesSearchService.findClientesWithFilters(clienteFilter), HttpStatus.OK);
    }

    @GetMapping("/con-cuenta-superior-a/{cantidad}")
    @Operation(summary = "Buscar clientes con cuentas superiores a una cantidad", description = "Se devuelve la lista de clientes cuya suma total de sus cuentas sea superior a la cantidad especificada.")
    public ResponseEntity<List<ClienteDTO>> findClientesConCuentaSuperiorA(
            @Parameter(description = "Cantidad mínima de la cuenta", example = "1000.00") @PathVariable Double cantidad) {
        log.info(
                "ClientesController.findClientesConCuentaSuperiorA | Se recibe la petición para obtener clientes cuya suma total de sus cuentas sea superior a: {}.",
                cantidad);
        ClienteFilter clienteFilter = new ClienteFilter();
        clienteFilter.setCantidadMinima(cantidad);

        return new ResponseEntity<>(clientesSearchService.findClientesWithFilters(clienteFilter), HttpStatus.OK);
    }

    @GetMapping("/{dni}")
    @Operation(summary = "Buscar cliente por DNI", description = "Se devuelve el cliente con el DNI especificado junto con sus cuentas bancarias.")
    public ResponseEntity<ClienteDTO> findClientePorDni(
            @Parameter(description = "DNI del cliente", example = "12345678X") @PathVariable String dni) {
        log.info("ClientesController.findClientesPorDni | Se recibe la petición para obtener el cliente con DNI: {}.",
                dni);
        ClienteFilter clienteFilter = new ClienteFilter();
        clienteFilter.setDni(dni);

        List<ClienteDTO> clientes = clientesSearchService.findClientesWithFilters(clienteFilter);
        return new ResponseEntity<>(null != clientes && !clientes.isEmpty() ? clientes.get(0) : null, HttpStatus.OK);
    }

}
