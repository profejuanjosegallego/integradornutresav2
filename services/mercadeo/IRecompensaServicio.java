package services.mercadeo;

import java.util.List;
import java.util.UUID;
import models.mercadeo.Recompensa;

public interface IRecompensaServicio {
    Recompensa crear(Recompensa r);
    Recompensa obtener(UUID id);
    List<Recompensa> listar();
    Recompensa actualizar(UUID id, Recompensa datos);
    void eliminar(UUID id);
    List<Recompensa> listarPorCampania(UUID idCampania);
    List<Recompensa> listarDisponibles();
    List<Recompensa> listarPorPuntosMaximos(Integer puntos);
}
