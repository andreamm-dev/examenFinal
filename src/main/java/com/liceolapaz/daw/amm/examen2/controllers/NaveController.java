package com.liceolapaz.daw.amm.examen2.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.liceolapaz.daw.amm.examen2.entities.Nave;
import com.liceolapaz.daw.amm.examen2.services.INaveService;

@RestController
@RequestMapping("/nave")
public class NaveController {

    private final INaveService naveService;

    public NaveController(INaveService naveService) {
        this.naveService = naveService;
    }

    @GetMapping
    public List<Nave> listar(){
        return naveService.findAll();
    }

    @PostMapping
    public Nave crear(@RequestBody Nave nave){
        return naveService.crearNave(nave);
    }

    @PutMapping("/{id}")
    public Nave editarNave(@RequestParam Long id, @RequestBody Nave nave){
        return naveService.editarNave(id, nave);
    }

    @DeleteMapping("/{id}")
    public void deleteNave(@RequestParam Long id){
        naveService.deleteNave(id);
    }
}
