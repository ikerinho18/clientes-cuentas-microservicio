package com.ipr.clientescuentasmicroservicio.services.clientes;

import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Service;

import com.ipr.clientescuentasmicroservicio.dtos.ClienteDTO;
import com.ipr.clientescuentasmicroservicio.services.cuentas.CuentasSearchService;
import com.ipr.clientescuentasmicroservicio.utils.ClienteFilter;

import lombok.extern.log4j.Log4j2;

@Service
@Log4j2
public class ClientesSearchServiceImpl implements ClientesSearchService {

    private final NamedParameterJdbcTemplate jdbcTemplate;
    private final CuentasSearchService cuentasSearchService;

    public ClientesSearchServiceImpl(NamedParameterJdbcTemplate jdbcTemplate,
            CuentasSearchService cuentasSearchService) {
        this.jdbcTemplate = jdbcTemplate;
        this.cuentasSearchService = cuentasSearchService;
    }

    // Las queries de recuperación de datos para mostrar se hacen mediante JDBC ya
    // que ofrece mayor velocidad y la posibilidad de hacer consultas paginadas
    // (aunque no se haya pedido para este ejemplo). De este modo se optimiza la
    // carga de páginas de presentación.
    @Override
    public List<ClienteDTO> findAllClientes() {
        log.info("ClientesSearchService.findAllClientes | Se solicita la búsqueda de todos los clientes.");

        String query = " select dni, nombre, apellido_1, apellido_2, fecha_nacimiento from cliente ";

        List<ClienteDTO> clientes = jdbcTemplate.query(query, new ClienteRowMapper());
        addCuentasBancarias(clientes);

        log.info("ClientesSearchService.findAllClientes | Finaliza la búsqueda de clientes con {} resultados.",
                clientes.size());
        return clientes;
    }

    @Override
    public List<ClienteDTO> findClientesWithFilters(
            ClienteFilter clienteFilter) {
        log.info("ClientesSearchService.findClientesWithFilters | Se solicita la búsqueda de clientes con filtros: {}",
                clienteFilter);

        StringBuilder query = new StringBuilder(
                " select dni, nombre, apellido_1, apellido_2, fecha_nacimiento from cliente where 1=1");

        Map<String, Object> params = new HashMap<>();
        addFilters(query, params, clienteFilter);

        List<ClienteDTO> clientes = jdbcTemplate.query(query.toString(), params, new ClienteRowMapper());
        addCuentasBancarias(clientes);

        log.info(
                "ClientesSearchService.findClientesWithFilters | Finaliza la búsqueda de clientes con filtros: {} con {} resultados.",
                clienteFilter, clientes.size());
        return clientes;
    }

    private void addCuentasBancarias(List<ClienteDTO> clientes) {
        clientes.forEach(cliente -> cliente
                .setCuentasBancarias(cuentasSearchService.findCuentasByDniCliente(cliente.getDni())));
    }

    private static void addFilters(StringBuilder sql, Map<String, Object> params, ClienteFilter filter) {
        if (null != filter.getEdadMinima()) {
            sql.append(" and fecha_nacimiento <= :edadMinima ");
            params.put("edadMinima", Date.valueOf(LocalDate.now().minusYears(filter.getEdadMinima())));
        }

        if (null != filter.getCantidadMinima()) {
            sql.append(
                    " and (select sum(total) from cuentas_bancarias where dni_cliente = dni) > :cantidadMinima ");
            params.put("cantidadMinima", filter.getCantidadMinima());
        }

        if (null != filter.getDni()) {
            sql.append(" and dni = :dni ");
            // Se podría hacer el trim en la query, pero en caso de copiar el dni con un
            // tabulado y no un espacio, no se matchearía correctamente
            params.put("dni", filter.getDni().trim().toUpperCase());
        }
    }

    private class ClienteRowMapper implements RowMapper<ClienteDTO> {

        @Override
        public ClienteDTO mapRow(ResultSet rs, int rowNum) throws SQLException {
            ClienteDTO cliente = new ClienteDTO();
            cliente.setDni(rs.getString("dni"));
            cliente.setNombre(rs.getString("nombre"));
            cliente.setApellido1(rs.getString("apellido_1"));
            cliente.setApellido2(rs.getString("apellido_2"));
            cliente.setFechaNacimiento(
                    Optional.ofNullable(rs.getDate("fecha_nacimiento")).map(java.sql.Date::toLocalDate).orElse(null));
            return cliente;
        }
    }

}
