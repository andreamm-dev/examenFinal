package com.liceolapaz.daw.amm.examen2.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.liceolapaz.daw.amm.examen2.entities.Mision_Asignada;

@Repository
public interface Mision_AsignadaRepository extends JpaRepository<Long, Mision_Asignada>{

    List<Mision_Asignada> findByEstado_Mision();

    @Query("SELECT SUM(presupuesto_mision) FROM mision_asignada m WHERE m : id = tripulante_id")
    
}
