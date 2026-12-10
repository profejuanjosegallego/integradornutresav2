package com.sazon.mercadeo.validations;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import com.sazon.mercadeo.repositories.CuponRepository;

@Component
public class CuponValidacion {

    private final CuponRepository cuponRepository;

    public CuponValidacion(CuponRepository cuponRepository) {
        this.cuponRepository = cuponRepository;
    }

    public void validarCodigo(String codigo) {
        if (codigo == null || !codigo.matches("[A-Z0-9]{8,20}")) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El código es obligatorio y debe tener entre 8 y 20 letras mayúsculas o números.");
        }
    }

    public void validarPorcentajeDescuento(Double porcentajeDescuento) {
        if (porcentajeDescuento == null || porcentajeDescuento <= 0 || porcentajeDescuento > 100) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El porcentaje de descuento debe ser mayor que 0 y menor o igual a 100.");
        }
    }

    public void validarCodigoNoRepetido(String codigo, UUID idCampania, UUID idCupon) {
        boolean repetido = idCupon == null
                ? cuponRepository.existsByCodigoAndCampaña_Id(codigo, idCampania)
                : cuponRepository.existsByCodigoAndCampaña_IdAndIdNot(codigo, idCampania, idCupon);

        if (repetido) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Ya existe un cupón con ese código para la campaña.");
        }
    }
}
