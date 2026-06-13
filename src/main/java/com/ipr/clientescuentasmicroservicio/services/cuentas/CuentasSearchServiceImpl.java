package com.ipr.clientescuentasmicroservicio.services.cuentas;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Collections;
import java.util.List;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Service;

import com.ipr.clientescuentasmicroservicio.dtos.CuentaBancariaDTO;

import lombok.extern.log4j.Log4j2;

@Service
@Log4j2
public class CuentasSearchServiceImpl implements CuentasSearchService {

    private final NamedParameterJdbcTemplate jdbcTemplate;

    public CuentasSearchServiceImpl(NamedParameterJdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<CuentaBancariaDTO> findCuentasByDniCliente(String dniCliente) {
        log.info(
                "CuentasSearchService.findCuentasByDniCliente | Se solicita la búsqueda de cuentas para el cliente con DNI: {}",
                dniCliente);

        String query = " select id, tipo_cuenta, total, dni_cliente from cuentas_bancarias where dni_cliente = :dniCliente ";

        List<CuentaBancariaDTO> cuentas = jdbcTemplate.query(query, Collections.singletonMap("dniCliente", dniCliente),
                new CuentaBancariaRowMapper());

        log.info(
                "CuentasSearchService.findCuentasByDniCliente | Finaliza la búsqueda de cuentas con {} resultados.",
                cuentas.size());
        return cuentas;
    }

    private class CuentaBancariaRowMapper implements RowMapper<CuentaBancariaDTO> {

        @Override
        public CuentaBancariaDTO mapRow(ResultSet rs, int rowNum) throws SQLException {
            CuentaBancariaDTO cuenta = new CuentaBancariaDTO();
            cuenta.setId(rs.getLong("id"));
            cuenta.setTipoCuenta(rs.getString("tipo_cuenta"));
            cuenta.setTotal(rs.getBigDecimal("total"));
            cuenta.setDniCliente(rs.getString("dni_cliente"));
            return cuenta;
        }
    }

}
