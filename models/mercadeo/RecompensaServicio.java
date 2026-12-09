package models.mercadeo;

import java.util.List;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import com.sazon.mercadeo.models.Campana;
import com.sazon.mercadeo.models.Recompensa;
import com.sazon.mercadeo.repositories.ICampanaRepositorio;
import com.sazon.mercadeo.repositories.IRecompensaRepositorio;
import com.sazon.mercadeo.validations.RecompensaValidacion;

@Service
public class RecompensaServicio {

    @Autowired
    private IRecompensaRepositorio recompensaRepositorio;

    @Autowired
    private RecompensaValidacion recompensaValidacion;

    @Autowired
    private ICampanaRepositorio campanaRepositorio;

    public Recompensa guardar(UUID idCampana, Recompensa datos) {
        recompensaValidacion.validarNombre(datos.getNombre());
        recompensaValidacion.validarPuntosRequeridos(datos.getPuntosRequeridos());
        recompensaValidacion.validarStock(datos.getStock());

        Campana campana = campanaRepositorio.findById(idCampana)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Campaña no encontrada"));

        datos.setCampana(campana);
        return recompensaRepositorio.save(datos);
    }

    public Recompensa buscarPorId(UUID id) {
        return recompensaRepositorio.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Recompensa no encontrada"));
    }

    
    public Recompensa modificar(UUID id, Recompensa datos) {
        Recompensa enDb = buscarPorId(id);

        recompensaValidacion.validarNombre(datos.getNombre());
        recompensaValidacion.validarPuntosRequeridos(datos.getPuntosRequeridos());
        recompensaValidacion.validarStock(datos.getStock());

        enDb.setNombre(datos.getNombre());
        enDb.setDescripcion(datos.getDescripcion());
        enDb.setPuntosRequeridos(datos.getPuntosRequeridos());
        enDb.setStock(datos.getStock());

        return recompensaRepositorio.save(enDb);
    }

    public void eliminar(UUID id) {
        Recompensa enDb = buscarPorId(id);
        recompensaRepositorio.delete(enDb);
    }

    public List<Recompensa> buscarPorCampanaId(UUID idCampana) {
        return recompensaRepositorio.buscarPorCampanaId(idCampana);
    }

    public List<Recompensa> buscarPorStockGreaterThan(Integer stock) {
        return recompensaRepositorio.buscarPorStockGreaterThan(stock);
    }

    public List<Recompensa> buscarPorPuntosRequeridosLessThanEqual(Integer puntos) {
        return recompensaRepositorio.buscarPorPuntosRequeridosLessThanEqual(puntos);
    }
}