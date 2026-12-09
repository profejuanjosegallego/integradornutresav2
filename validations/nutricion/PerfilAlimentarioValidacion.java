package com.sazon.nutricion.validations;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import com.sazon.nutricion.repositories.IPerfilAlimentarioRepositorio;

@Component
public class PerfilAlimentarioValidacion {

    @Autowired
    private IPerfilAlimentarioRepositorio repositorio;

    //Validaciones de formato

    //1. validar que las calorías diarias sean obligatorias y estén entre 800 y 6000
    public void validarCaloriasDiarias(Integer caloriasDiarias){
        if(caloriasDiarias==null){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"El campo caloriasDiarias es obligatorio");
        }
        if(caloriasDiarias<800 || caloriasDiarias>6000){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"El campo caloriasDiarias debe estar entre 800 y 6000");
        }
    }

    //2. validar que el peso sea obligatorio y esté entre 20 y 300 kg
    public void validarPesoKg(Double pesoKg){
        if(pesoKg==null){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"El campo pesoKg es obligatorio");
        }
        if(pesoKg<20 || pesoKg>300){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"El campo pesoKg debe estar entre 20 y 300");
        }
    }

    //Validaciones del negocio

    //1. Validar que el usuario no tenga ya un perfil alimentario (solo se permite uno por usuario)
    public void validarUsuarioSinPerfil(UUID idUsuario){
        if(idUsuario==null){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"El campo idUsuario es obligatorio");
        }
        if(this.repositorio.existsByIdUsuario(idUsuario)){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"El usuario "+idUsuario+" ya tiene un perfil alimentario, solo se permite uno por usuario");
        }
    }

}
