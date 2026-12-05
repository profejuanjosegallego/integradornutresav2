package validations.planificador;
import java.time.LocalDate;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import com.cesde.sazon.planificador.repository.IPlanSemanalRepositorio;

@Component
public class PlanSemanalValidacion {

@Autowired 
private IPlanSemanalRepositorio repositorio;
//Crea la clase `PlanSemanalValidacion` en `com.sazon.planificador.validations` con `@Component`, igual que `UsuarioValidacion` en clase. Cada método es `public void`: si el dato está mal, **lanza** `ResponseStatusException(HttpStatus.BAD_REQUEST, "mensaje claro")`; si está bien, no hace nada.

//**Validaciones de formato** (revisan el dato solo):
//`validarNombre(String nombre)` → obligatorio, entre 3 y 60 caracteres.
// `validarFechaFin(LocalDate fechaFin)` → obligatorio y posterior a fechaInicio (máximo 7 días después).

//**Validación de negocio** (necesita consultar la BD):
// `validarUnSoloPlanActivo(UUID idUsuario, Boolean activo) → si el plan llega activo, el usuario no puede tener ya otro plan activo. Usa: `existsByIdUsuarioAndActivoTrue(UUID idUsuario).

//Las validaciones de negocio se apoyan en el repositorio (el tuyo o el de tu compañero), que se inyecta con `@Autowired` como en clase. Si necesitas un `existsBy...` que no está entre tus 3 consultas, agrégalo al repositorio: no cuenta dentro de las 3.

public void validarNombre(String nombre){
 if (nombre == null || nombre.trim().length() < 3 || nombre.trim().length() > 60) {
    throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El nombre es obligatorio, y debe ser entre 3 y 60 carácteres");
 }
}

public void validarFechaFin (LocalDate fechaFin, LocalDate fechaInicio){
    if (fechaInicio == null) {
    throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La fecha de inicio es obligatoria para validar la fecha fin.");
 }
    if (fechaFin == null || !fechaFin.isAfter(fechaInicio) || fechaFin.isAfter(fechaInicio.plusDays(7))) {
        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La fecha fin es obligatoria, debe ser posterior a la fecha de inicio y máximo 7 días después.");
    }
}

public void validarUnSoloPlanActivo (UUID idUsuario, Boolean activo){
    if (idUsuario == null) {
         throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El id del Usuario es obligatorio.");
    }
   if (Boolean.TRUE.equals(activo) && this.repositorio.existsByIdUsuarioAndActivoTrue(idUsuario)) {
    throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El usuario no puede tener ya otro plan activo.");

   }
}


}
