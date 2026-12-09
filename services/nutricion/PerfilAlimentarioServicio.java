package com.sazon.nutricion.services;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.sazon.nutricion.models.PerfilAlimentario;
import com.sazon.nutricion.models.helpers.TipoDieta;
import com.sazon.nutricion.repositories.IPerfilAlimentarioRepositorio;
import com.sazon.nutricion.validations.PerfilAlimentarioValidacion;

@Service
public class PerfilAlimentarioServicio {

    //INYECCION DE DEPENDENCIAS
    @Autowired
    private IPerfilAlimentarioRepositorio repositorio;

    @Autowired
    private PerfilAlimentarioValidacion validador;


    //metodo para guardar un perfil alimentario
    public PerfilAlimentario guardar(PerfilAlimentario datos){
        this.validador.validarCaloriasDiarias(datos.getCaloriasDiarias());
        this.validador.validarPesoKg(datos.getPesoKg());
        this.validador.validarUsuarioSinPerfil(datos.getIdUsuario());
        if(datos.getTipoDieta()==null){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"El campo tipoDieta es obligatorio");
        }
        if(datos.getEstaturaCm()==null){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"El campo estaturaCm es obligatorio");
        }
        //el id lo genera la base de datos
        datos.setId(null);
        return this.repositorio.save(datos);
    }

    //Metodo para buscar por ID (404 si no existe)
    public PerfilAlimentario buscarPorId(UUID id){
        Optional<PerfilAlimentario> perfilBuscado = this.repositorio.findById(id);
        if(!perfilBuscado.isPresent()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"No existe un perfil alimentario con el id "+id);
        }else{
            return perfilBuscado.get();
        }
    }

    //Metodo para buscar todos
    public List<PerfilAlimentario> buscarTodos(){
        return this.repositorio.findAll();
    }

    //Metodo para actualizar(modificar)
    public PerfilAlimentario modificar(UUID id, PerfilAlimentario datos){

        //1. PRECARGAR LA INFO QUE EXISTE ACTUALMENTE EN BD (404 si no existe)
        PerfilAlimentario perfilEncontrado = this.buscarPorId(id);

        //2. Modificar solo lo que llega y es permitido (nunca el id ni el idUsuario)
        if(datos.getTipoDieta()!=null){
            perfilEncontrado.setTipoDieta(datos.getTipoDieta());
        }
        if(datos.getCaloriasDiarias()!=null){
            this.validador.validarCaloriasDiarias(datos.getCaloriasDiarias());
            perfilEncontrado.setCaloriasDiarias(datos.getCaloriasDiarias());
        }
        if(datos.getPesoKg()!=null){
            this.validador.validarPesoKg(datos.getPesoKg());
            perfilEncontrado.setPesoKg(datos.getPesoKg());
        }
        if(datos.getEstaturaCm()!=null){
            perfilEncontrado.setEstaturaCm(datos.getEstaturaCm());
        }

        //3. Volver a guardar el perfil que se acaba de modificar
        return this.repositorio.save(perfilEncontrado);
    }

    //metodo para eliminar (404 si no existe)
    public boolean eliminar(UUID id){
        this.buscarPorId(id);
        this.repositorio.deleteById(id);
        return true;
    }

    //Consultas

    //1. Buscar el perfil de un usuario
    public Optional<PerfilAlimentario> buscarPorIdUsuario(UUID idUsuario){
        return this.repositorio.findByIdUsuario(idUsuario);
    }

    //2. Buscar los perfiles por tipo de dieta
    public List<PerfilAlimentario> buscarPorTipoDieta(TipoDieta tipoDieta){
        return this.repositorio.findByTipoDieta(tipoDieta);
    }

    //3. Buscar los perfiles con calorías diarias entre un mínimo y un máximo
    public List<PerfilAlimentario> buscarPorCaloriasDiariasBetween(Integer minimo, Integer maximo){
        return this.repositorio.findByCaloriasDiariasBetween(minimo, maximo);
    }

}
