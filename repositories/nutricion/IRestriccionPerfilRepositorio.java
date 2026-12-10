package com.sazon.nutricion.repositories;

import com.sazon.nutricion.models.RestriccionPerfil;
import com.sazon.nutricion.models.helpers.TipoRestriccion;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IRestriccionPerfilRepositorio extends JpaRepository<RestriccionPerfil, UUID> {

    List<RestriccionPerfil> findByPerfilAlimentario_Id(UUID idPerfilAlimentario);

    List<RestriccionPerfil> findByAlergeno_Id(UUID idAlergeno);

    List<RestriccionPerfil> findByTipo(TipoRestriccion tipo);
}
