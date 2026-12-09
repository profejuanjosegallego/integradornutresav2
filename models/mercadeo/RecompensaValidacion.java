package validations.mercadeo;

import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;
import repositories.mercadeo.ICampañaRepositorio;

@Component
public class RecompensaValidacion {

    @Autowired
    private ICampañaRepositorio campañaRepositorio;

    public void validarPuntosRequeridos(Integer puntosRequeridos) {
        if (puntosRequeridos == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El campo puntosRequeridos es obligatorio");
        }
        if (puntosRequeridos <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El campo puntosRequeridos debe ser mayor que 0");
        }
    }


    public void validarStock(Integer stock) {
        if (stock == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El campo stock es obligatorio");
        }
        if (stock < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El campo stock debe ser mayor o igual que 0");
        }
    }

    public void validarCampañaExiste(UUID idCampaña) {
        if (idCampaña == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El campo idCampaña es obligatorio");
        }
        if (!campañaRepositorio.existsById(idCampaña)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La Campaña con id " + idCampaña + " no existe");
        }
    }
}