package com.sazon.mercadeo.services;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import jakarta.persistence.EntityManager;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.sazon.mercadeo.models.Campaña;
import com.sazon.mercadeo.models.Cupon;
import com.sazon.mercadeo.repositories.CuponRepository;
import com.sazon.mercadeo.validations.CuponValidacion;

@Service
public class CuponServicio {

    private final CuponRepository cuponRepository;
    private final CuponValidacion cuponValidacion;
    private final EntityManager entityManager;

    public CuponServicio(
            CuponRepository cuponRepository,
            CuponValidacion cuponValidacion,
            EntityManager entityManager) {
        this.cuponRepository = cuponRepository;
        this.cuponValidacion = cuponValidacion;
        this.entityManager = entityManager;
    }

    @Transactional
    public Cupon guardar(UUID idCampania, Cupon datos) {
        validarDatos(datos);
        Campaña campaña = buscarCampania(idCampania);
        cuponValidacion.validarCodigoNoRepetido(datos.getCodigo(), idCampania, null);

        datos.setId(null);
        datos.setCampaña(campaña);
        return cuponRepository.save(datos);
    }

    @Transactional(readOnly = true)
    public List<Cupon> listar() {
        return cuponRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Cupon buscarPorId(UUID id) {
        return cuponRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cupón no encontrado."));
    }

    @Transactional(readOnly = true)
    public Cupon buscarPorCodigo(String codigo) {
        return cuponRepository.findByCodigo(codigo)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cupón no encontrado."));
    }

    @Transactional(readOnly = true)
    public List<Cupon> buscarPorCampania(UUID idCampania) {
        return cuponRepository.findByCampaña_Id(idCampania);
    }

    @Transactional(readOnly = true)
    public List<Cupon> buscarPorFechaVencimientoAfter(LocalDate fecha) {
        return cuponRepository.findByFechaVencimientoAfter(fecha);
    }

    @Transactional
    public Cupon actualizar(UUID id, Cupon datos) {
        validarDatos(datos);
        Cupon actual = buscarPorId(id);
        UUID idCampania = actual.getCampaña().getId();
        cuponValidacion.validarCodigoNoRepetido(datos.getCodigo(), idCampania, id);

        actual.setCodigo(datos.getCodigo());
        actual.setPorcentajeDescuento(datos.getPorcentajeDescuento());
        actual.setFechaVencimiento(datos.getFechaVencimiento());
        actual.setUsosMaximos(datos.getUsosMaximos());
        return cuponRepository.save(actual);
    }

    @Transactional
    public void eliminar(UUID id) {
        Cupon cupon = buscarPorId(id);
        cuponRepository.delete(cupon);
    }

    private void validarDatos(Cupon datos) {
        if (datos == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El cupón es obligatorio.");
        }
        cuponValidacion.validarCodigo(datos.getCodigo());
        cuponValidacion.validarPorcentajeDescuento(datos.getPorcentajeDescuento());
        if (datos.getFechaVencimiento() == null || datos.getUsosMaximos() == null || datos.getUsosMaximos() <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La fecha de vencimiento y los usos máximos son obligatorios; los usos máximos deben ser positivos.");
        }
    }

    private Campaña buscarCampania(UUID idCampania) {
        if (idCampania == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El id de campaña es obligatorio.");
        }
        Campaña campaña = entityManager.find(Campaña.class, idCampania);
        if (campaña == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Campaña no encontrada.");
        }
        return campaña;
    }
}
