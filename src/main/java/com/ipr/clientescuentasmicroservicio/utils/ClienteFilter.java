package com.ipr.clientescuentasmicroservicio.utils;

import lombok.Data;

@Data
public class ClienteFilter {

    private Integer edadMinima;

    private Double cantidadMinima;

    private String dni;

}
