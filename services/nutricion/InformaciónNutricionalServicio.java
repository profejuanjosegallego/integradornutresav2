package com.sazon.nutricion.services;

import com.example.NutreAppBack2.models.nutricion.Alergeno;
import com.example.NutreAppBack2.models.nutricion.InformacionNutricional;
import com.sazon.nutricion.repositories.IAlérgenoRepositorio;
import com.sazon.nutricion.repositories.IInformaciónNutricionalRepositorio;
import com.sazon.nutricion.validations.InformaciónNutricionalValidacion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class InformaciónNutricionalServicio {

    @Autowired
    private IInformaciónNutricionalRepositorio repositorio;

    @Autowired
    private InformaciónNutricionalValidacion validacion;

    @Autowired
    private IAlérgenoRepositorio alérgenoRepositorio;

    public InformacionNutricional guardar(UUID idAlérgeno, InformacionNutricional datos) {
        validacion.validarCalorías(datos.getCalorías());
        validacion.validarSodioMg(datos.getSodioMg());
        validacion.validarProductoSinTabla(datos.getIdProducto(), idAlérgeno);

        Alergeno alergeno = null;
        if (idAlérgeno != null) {
            alergeno = alérgenoRepositorio.findById(idAlérgeno).get();
        }

        datos.setId(null);
        datos.setAlergeno(alergeno);
        return repositorio.save(datos);
    }

    public InformacionNutricional buscarPorId(UUID id) {
        return repositorio.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "No existe información nutricional con id " + id));
    }

    public List<InformacionNutricional> buscarTodos() {
        return repositorio.findAll();
    }

    public InformacionNutricional modificar(UUID id, InformacionNutricional datos) {
        InformacionNutricional existente = buscarPorId(id);

        validacion.validarCalorías(datos.getCalorías());
        validacion.validarSodioMg(datos.getSodioMg());

        existente.setCalorías(datos.getCalorías());
        existente.setProteínasG(datos.getProteínasG());
        existente.setCarbohidratosG(datos.getCarbohidratosG());
        existente.setGrasasG(datos.getGrasasG());
        existente.setSodioMg(datos.getSodioMg());

        return repositorio.save(existente);
    }

    public boolean eliminar(UUID id) {
        InformacionNutricional existente = buscarPorId(id);
        repositorio.delete(existente);
        return true;
    }

    public Optional<InformacionNutricional> buscarPorIdProducto(UUID idProducto) {
        return repositorio.findByIdProducto(idProducto);
    }

    public List<InformacionNutricional> buscarPorCaloríasLessThanEqual(Double calorías) {
        return repositorio.findByCaloríasLessThanEqual(calorías);
    }

    public List<InformacionNutricional> buscarPorProteínasGGreaterThanEqual(Double gramos) {
        return repositorio.findByProteínasGGreaterThanEqual(gramos);
    }
}