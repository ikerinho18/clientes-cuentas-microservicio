package com.ipr.clientescuentasmicroservicio.services.cuentas;

import java.math.BigDecimal;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ipr.clientescuentasmicroservicio.dtos.CuentaBancariaDTO;
import com.ipr.clientescuentasmicroservicio.entities.Cliente;
import com.ipr.clientescuentasmicroservicio.entities.CuentaBancaria;
import com.ipr.clientescuentasmicroservicio.repositories.ClienteRepository;
import com.ipr.clientescuentasmicroservicio.repositories.CuentaBancariaRepository;

import lombok.extern.log4j.Log4j2;

@Service
@Log4j2
public class CuentasServiceImpl implements CuentasService {

    private final CuentaBancariaRepository cuentaBancariaRepository;
    private final ClienteRepository clienteRepository;

    public CuentasServiceImpl(CuentaBancariaRepository cuentaBancariaRepository,
            ClienteRepository clienteRepository) {
        this.cuentaBancariaRepository = cuentaBancariaRepository;
        this.clienteRepository = clienteRepository;
    }

    @Override
    @Transactional
    public CuentaBancaria altaCuenta(CuentaBancariaDTO cuentaBancariaDTO) {
        log.info(
                "CuentasService.altaCuenta | Se inicia el proceso de alta de una nueva cuenta para el usuario con dni: {}.",
                cuentaBancariaDTO.getDniCliente());

        Cliente cliente = clienteRepository.findById(cuentaBancariaDTO.getDniCliente()).orElse(null);
        if (null == cliente) {
            log.info(
                    "CuentasService.altaCuenta | No se ha encontrado un cliente con dni: {}. Se procede a dar de alta.",
                    cuentaBancariaDTO.getDniCliente());
            cliente = new Cliente();
            cliente.setDni(cuentaBancariaDTO.getDniCliente());
        }

        CuentaBancaria cuentaBancaria = new CuentaBancaria();
        cuentaBancaria.setTipoCuenta(cuentaBancariaDTO.getTipoCuenta());
        cuentaBancaria.setTotal(cuentaBancariaDTO.getTotal());
        cuentaBancaria.setCliente(cliente);
        cuentaBancaria = cuentaBancariaRepository.save(cuentaBancaria);

        log.info("CuentasService.altaCuenta | Finaliza el proceso de alta de cuenta para el usuario con dni: {}.",
                cuentaBancariaDTO.getDniCliente());
        return cuentaBancaria;
    }

    @Override
    @Transactional
    public CuentaBancariaDTO actualizarDineroCuenta(Long idCuenta, BigDecimal total)
            throws EmptyResultDataAccessException {
        log.info(
                "CuentasService.actualizarDineroCuenta | Se inicia el proceso de actualización del dinero de la cuenta con ID: {}.",
                idCuenta);

        CuentaBancaria cuentaBancaria = cuentaBancariaRepository.findById(idCuenta)
                .orElseThrow(() -> new EmptyResultDataAccessException(
                        String.format("No se ha encontrado una cuenta con ID: %d.", idCuenta), 1));

        cuentaBancaria.setTotal(total);
        cuentaBancaria = cuentaBancariaRepository.save(cuentaBancaria);

        CuentaBancariaDTO cuentaBancariaDTO = new CuentaBancariaDTO();
        cuentaBancariaDTO.setId(cuentaBancaria.getId());
        cuentaBancariaDTO.setDniCliente(cuentaBancaria.getCliente().getDni());
        cuentaBancariaDTO.setTipoCuenta(cuentaBancaria.getTipoCuenta());
        cuentaBancariaDTO.setTotal(cuentaBancaria.getTotal());

        log.info(
                "CuentasService.actualizarDineroCuenta | Finaliza el proceso de actualización del dinero de la cuenta con ID: {}.",
                idCuenta);
        return cuentaBancariaDTO;
    }

}
