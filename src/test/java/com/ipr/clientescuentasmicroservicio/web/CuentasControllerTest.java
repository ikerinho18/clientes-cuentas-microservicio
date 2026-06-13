package com.ipr.clientescuentasmicroservicio.web;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ipr.clientescuentasmicroservicio.dtos.ClienteDTO;
import com.ipr.clientescuentasmicroservicio.dtos.CuentaBancariaDTO;

@SpringBootTest
@AutoConfigureMockMvc
class CuentasControllerTest {

    private static final String DNI_CLIENTE_EXISTENTE = "11111111A";
    private static final String DNI_CLIENTE_INEXISTENTE = "99999999R";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void anhadirCuentaClienteExistente() throws Exception {
        // Se hace una búsqueda de los datos del cliente previo al guardado de la nueva
        // cuenta
        MvcResult resultadoCliente = mockMvc.perform(get("/clientes/" + DNI_CLIENTE_EXISTENTE)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andReturn();
        String json = resultadoCliente.getResponse().getContentAsString();
        ClienteDTO clientePreGuardado = objectMapper.readValue(json, ClienteDTO.class);

        CuentaBancariaDTO cuenta = new CuentaBancariaDTO();
        cuenta.setDniCliente(DNI_CLIENTE_EXISTENTE);
        cuenta.setTipoCuenta("NORMAL");
        cuenta.setTotal(BigDecimal.valueOf(1500.50));
        mockMvc.perform(post("/cuentas")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(cuenta)))
                .andExpect(status().isCreated());

        // Se hace una búsqueda de los datos del cliente posterior al guardado de la
        // nueva cuenta
        resultadoCliente = mockMvc.perform(get("/clientes/" + DNI_CLIENTE_EXISTENTE)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andReturn();
        json = resultadoCliente.getResponse().getContentAsString();
        ClienteDTO clientePostGuardado = objectMapper.readValue(json, ClienteDTO.class);

        // Con los datos del cliente en los dos instantes, comprobamos que tiene una
        // cuenta más
        assertEquals(clientePreGuardado.getCuentasBancarias().size() + 1,
                clientePostGuardado.getCuentasBancarias().size());
    }

    @Test
    void anhadirCuentaClienteInexistente() throws Exception {
        // Se hace una búsqueda de los datos del cliente previo al guardado de la nueva
        // cuenta
        MvcResult resultadoClienteExistente = mockMvc.perform(get("/clientes/" + DNI_CLIENTE_INEXISTENTE)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andReturn();
        String json = resultadoClienteExistente.getResponse().getContentAsString();
        // Comprobación de que el cliente no existe en la BD
        assertEquals("", json);

        CuentaBancariaDTO cuenta = new CuentaBancariaDTO();
        cuenta.setDniCliente(DNI_CLIENTE_INEXISTENTE);
        cuenta.setTipoCuenta("NORMAL");
        cuenta.setTotal(BigDecimal.valueOf(1500.50));
        mockMvc.perform(post("/cuentas")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(cuenta)))
                .andExpect(status().isCreated());

        // Se hace una búsqueda de los datos del cliente posterior al guardado de la
        // nueva cuenta
        resultadoClienteExistente = mockMvc.perform(get("/clientes/" + DNI_CLIENTE_INEXISTENTE)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andReturn();
        json = resultadoClienteExistente.getResponse().getContentAsString();
        ClienteDTO clienteExistente = objectMapper.readValue(json, ClienteDTO.class);

        // Se comprueba que el nuevo cliente tiene una cuenta asociada
        assertEquals(1,
                clienteExistente.getCuentasBancarias().size());
    }

    @Test
    void actualizarSaldo() throws Exception {
        MvcResult resultadoCliente = mockMvc.perform(get("/clientes/" + DNI_CLIENTE_EXISTENTE)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andReturn();
        String jsonCliente = resultadoCliente.getResponse().getContentAsString();
        ClienteDTO cliente = objectMapper.readValue(jsonCliente, ClienteDTO.class);
        Long idCuenta = cliente.getCuentasBancarias().get(0).getId();

        CuentaBancariaDTO cuenta = new CuentaBancariaDTO();
        cuenta.setTotal(BigDecimal.ZERO);
        MvcResult resultadoCuenta = mockMvc.perform(put("/cuentas/" + idCuenta)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(cuenta)))
                .andExpect(status().isOk())
                .andReturn();
        String jsonCuenta = resultadoCuenta.getResponse().getContentAsString();
        CuentaBancariaDTO cuentaActualizada = objectMapper.readValue(jsonCuenta, CuentaBancariaDTO.class);

        assertNotEquals(cliente.getCuentasBancarias().get(0).getTotal(), cuentaActualizada.getTotal());
    }
}
