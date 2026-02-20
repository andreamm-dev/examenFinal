package com.liceolapaz.daw.amm.examen2.entities;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "nave")
public class Nave {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre_nave", nullable = false)
    private String nombre_nave;

    @Column(name = "modelo", nullable = false)
    private String modelo;

    @Column(name = "capacidad_pasajeros", nullable = false)
    private Integer capacidad_pasajeros;

    @OneToMany(mappedBy = "nave", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Mision_Asignada> misiones_asignadas;

    public Nave() {
    }

    public Nave(Long id, String nombre_nave, String modelo, Integer capacidad_pasajeros,
            List<Mision_Asignada> misiones_asignadas) {
        this.id = id;
        this.nombre_nave = nombre_nave;
        this.modelo = modelo;
        this.capacidad_pasajeros = capacidad_pasajeros;
        this.misiones_asignadas = misiones_asignadas;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre_nave() {
        return nombre_nave;
    }

    public void setNombre_nave(String nombre_nave) {
        this.nombre_nave = nombre_nave;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public Integer getCapacidad_pasajeros() {
        return capacidad_pasajeros;
    }

    public void setCapacidad_pasajeros(Integer capacidad_pasajeros) {
        this.capacidad_pasajeros = capacidad_pasajeros;
    }

    public List<Mision_Asignada> getMisiones_asignadas() {
        return misiones_asignadas;
    }

    public void setMisiones_asignadas(List<Mision_Asignada> misiones_asignadas) {
        this.misiones_asignadas = misiones_asignadas;
    }

    @Override
    public String toString() {
        return "Nave [id=" + id + ", nombre_nave=" + nombre_nave + ", modelo=" + modelo + ", capacidad_pasajeros="
                + capacidad_pasajeros + ", misiones_asignadas=" + misiones_asignadas + "]";
    }
}
