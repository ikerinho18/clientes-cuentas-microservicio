package com.ipr.clientescuentasmicroservicio.dtos;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ErrorDTO {

    private LocalDateTime timestamp;
    private int status;
    private String error;
    private String mensaje;

    public ErrorDTO(int status, String error, String mensaje) {
        this.timestamp = LocalDateTime.now();
        this.status = status;
        this.error = error;
        this.mensaje = mensaje;
    }

}
