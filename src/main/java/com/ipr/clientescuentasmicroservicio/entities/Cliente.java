package com.ipr.clientescuentasmicroservicio.entities;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "cliente")
@Data
public class Cliente {

    // Bajo mi criterio debería incluírse un id autogenerado,
    // ofrece una mejor gestión de la BD y las relaciones entre tablas,
    // además que permite el borrado lógico de un cliente y una futura nueva alta
    // del mismo
    // El enunciado indica explícitamente que el DNI es la PK

    @Id
    @Column(name = "dni")
    private String dni;

    @Column(name = "nombre")
    private String nombre;

    // En este caso he modificado el nombre de las columnas con nombre compuesto en
    // la BD en memoria para
    // que cumplan con el formato estándar en SQL, puesto que en el enunciado se
    // indicaban en camelCase

    @Column(name = "apellido_1")
    private String apellido1;

    @Column(name = "apellido_2")
    private String apellido2;

    @Column(name = "fecha_nacimiento")
    private LocalDate fechaNacimiento;

    // He incluído la relación bidireccional para hacer de forma más sencilla la
    // recuperación de las cuentas bancarias de un cliente
    @OneToMany(mappedBy = "cliente")
    List<CuentaBancaria> cuentasBancarias;
}
