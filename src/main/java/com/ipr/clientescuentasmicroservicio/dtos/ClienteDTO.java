package com.ipr.clientescuentasmicroservicio.dtos;

import java.time.LocalDate;
import java.util.List;

import lombok.Data;

@Data
public class ClienteDTO {

    private String dni;

    private String nombre;

    private String apellido1;

    private String apellido2;

    private LocalDate fechaNacimiento;

    private List<CuentaBancariaDTO> cuentasBancarias;
}
