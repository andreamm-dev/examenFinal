package com.liceolapaz.daw.amm.examen2.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.liceolapaz.daw.amm.examen2.entities.Persona;

@Repository
public interface PersonaRepository extends JpaRepository<Long, Persona>{

    List<Persona> findfindByLicencia_Estelar();
}
