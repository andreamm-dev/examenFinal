package com.liceolapaz.daw.amm.examen2.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.liceolapaz.daw.amm.examen2.entities.Nave;

@Repository
public interface NaveRepository extends JpaRepository<Nave,Long>{
   
    List<Nave> findByNombre_nave(String nombre_nave);

}
