package com.liceolapaz.daw.amm.examen2.services;

import java.util.List;


import com.liceolapaz.daw.amm.examen2.entities.Nave;

public interface INaveService {

    List<Nave> findAll();
    Nave crearNave(Nave nave);
    Nave editarNave(Long id, Nave nave);
    void deleteNave(Long id);
}
