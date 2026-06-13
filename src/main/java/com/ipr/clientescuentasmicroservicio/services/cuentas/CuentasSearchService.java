package com.ipr.clientescuentasmicroservicio.services.cuentas;

import java.util.List;

import com.ipr.clientescuentasmicroservicio.dtos.CuentaBancariaDTO;

public interface CuentasSearchService {

    public List<CuentaBancariaDTO> findCuentasByDniCliente(String dniCliente);

}
