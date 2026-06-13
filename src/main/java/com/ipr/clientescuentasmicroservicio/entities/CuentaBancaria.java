package com.ipr.clientescuentasmicroservicio.entities;

import java.math.BigDecimal;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "cuentas_bancarias")
@Data
public class CuentaBancaria {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sq_cuenta_bancaria_gen")
    @SequenceGenerator(name = "sq_cuenta_bancaria_gen", sequenceName = "cuenta_bancaria_seq", allocationSize = 1)
    @Column(name = "id")
    private Long id;

    @Column(name = "tipo_cuenta")
    private String tipoCuenta;

    // El uso de BigDecimal es mejor que Double para gestionar cantidades de dinero,
    // ya que la precisión es mayor y evita problemas en el redondeo, por lo que he
    // decidido cambiar el tipo de dato del enunciado ya que no altera la lógica de
    // negocio
    @Column(name = "total")
    private BigDecimal total;

    @ManyToOne(cascade = { CascadeType.PERSIST, CascadeType.MERGE })
    @JoinColumn(name = "dni_cliente", referencedColumnName = "dni")
    private Cliente cliente;

}
