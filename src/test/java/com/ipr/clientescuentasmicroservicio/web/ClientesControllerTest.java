package com.ipr.clientescuentasmicroservicio.web;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Period;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ipr.clientescuentasmicroservicio.dtos.ClienteDTO;
import com.ipr.clientescuentasmicroservicio.dtos.CuentaBancariaDTO;

@SpringBootTest
@AutoConfigureMockMvc
class ClientesControllerTest {

    private static final BigDecimal CANTIDAD = BigDecimal.valueOf(2000);
    private static final String DNI = "11111111A";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void findAllClientes() throws Exception {
        MvcResult resultado = mockMvc.perform(get("/clientes")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andReturn();

        String json = resultado.getResponse().getContentAsString();
        List<ClienteDTO> clientes = objectMapper.readValue(json, new TypeReference<List<ClienteDTO>>() {
        });

        assertEquals(5, clientes.size());
    }

    @Test
    void findClientesMayoresDeEdad() throws Exception {
        MvcResult resultado = mockMvc.perform(get("/clientes/mayores-de-edad")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andReturn();

        String json = resultado.getResponse().getContentAsString();
        List<ClienteDTO> clientes = objectMapper.readValue(json, new TypeReference<List<ClienteDTO>>() {
        });

        LocalDate fechaActual = LocalDate.now();
        clientes.forEach(cliente -> {
            assertTrue(Period.between(cliente.getFechaNacimiento(), fechaActual).getYears() >= 18);
        });
    }

    @Test
    void findClientesConCuentaSuperiorA() throws Exception {
        MvcResult resultado = mockMvc.perform(get("/clientes/con-cuenta-superior-a/" + CANTIDAD)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andReturn();

        String json = resultado.getResponse().getContentAsString();
        List<ClienteDTO> clientes = objectMapper.readValue(json, new TypeReference<List<ClienteDTO>>() {
        });

        clientes.forEach(cliente -> {
            BigDecimal total = BigDecimal.ZERO;
            for (CuentaBancariaDTO cuenta : cliente.getCuentasBancarias()) {
                total = total.add(cuenta.getTotal());
            }
            assertTrue(total.compareTo(CANTIDAD) > 0);
        });
    }

    @Test
    void findClientePorDni() throws Exception {
        MvcResult resultado = mockMvc.perform(get("/clientes/" + DNI)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andReturn();

        String json = resultado.getResponse().getContentAsString();
        ClienteDTO cliente = objectMapper.readValue(json, ClienteDTO.class);

        assertEquals(DNI, cliente.getDni());
    }
}
