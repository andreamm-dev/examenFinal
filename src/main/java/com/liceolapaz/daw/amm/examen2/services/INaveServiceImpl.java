package com.liceolapaz.daw.amm.examen2.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.liceolapaz.daw.amm.examen2.entities.Nave;
import com.liceolapaz.daw.amm.examen2.repositories.NaveRepository;

@Service
public class INaveServiceImpl implements INaveService{

    private final NaveRepository naveRepository;

    public INaveServiceImpl(NaveRepository naveRepository) {
        this.naveRepository = naveRepository;
    }

    @Override
    public List<Nave> findAll() {
        return naveRepository.findAll();
    }

    @Override
    public Nave crearNave(Nave nave) {
        return naveRepository.save(nave);
    }

    @Override
    public Nave editarNave(Long id, Nave nave) {
        Nave existente = naveRepository.findById(id).orElse(null);

        if (existente != null) {
            existente.setNombre_nave(nave.getNombre_nave());
            existente.setModelo(nave.getModelo());
            existente.setCapacidad_pasajeros(nave.getCapacidad_pasajeros());

            return naveRepository.save(existente);
        }
        return null;
    }

    @Override
    public void deleteNave(Long id) {
        naveRepository.deleteById(id);
    }

}
