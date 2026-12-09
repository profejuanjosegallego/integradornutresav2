package validations.mercadeo;

import org.springframework.stereotype.Component;

import models.mercadeo.Recompensa;

@Component
public class RecompensaValidacion implements IRecompensaValidacion {

    @Override
    public void validar(Recompensa r) {
        // Formato 1: nombre obligatorio, máximo 80 caracteres (igual que la columna)
        if (r.getNombre() == null || r.getNombre().isBlank() || r.getNombre().length() > 80) {
            throw new IllegalArgumentException("El nombre es obligatorio y de máximo 80 caracteres");
        }

        // Formato 2: puntos requeridos mayores que cero
        if (r.getPuntosRequeridos() == null || r.getPuntosRequeridos() <= 0) {
            throw new IllegalArgumentException("Los puntos requeridos deben ser mayores a 0");
        }

        // Negocio: toda recompensa debe pertenecer a una campaña
        if (r.getCampaña() == null) {
            throw new IllegalStateException("La recompensa debe estar asociada a una campaña");
        }
    }
}