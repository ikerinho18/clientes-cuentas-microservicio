package com.ipr.clientescuentasmicroservicio.services.clientes;

import java.util.List;

import com.ipr.clientescuentasmicroservicio.dtos.ClienteDTO;
import com.ipr.clientescuentasmicroservicio.utils.ClienteFilter;

public interface ClientesSearchService {

    public List<ClienteDTO> findAllClientes();

    public List<ClienteDTO> findClientesWithFilters(ClienteFilter clienteFilter);
}
