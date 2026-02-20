package com.liceolapaz.daw.amm.examen2.entities;

import java.util.List;

import com.liceolapaz.daw.amm.examen2.enums.Rango;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "persona")
public class Persona {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "rango", nullable = false)
    @Enumerated(EnumType.STRING)
    private Rango rango;

    @Column(name = "nombre", nullable = false)
    private String nombre;

    @Column(name = "licencia_estelar", nullable = false, unique = true)
    private String licencia_estelar;

    @OneToMany(mappedBy = "persona", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Mision_Asignada> misiones_asignadas;

    public Persona() {
    }

    public Persona(Long id, Rango rango, String nombre, String licencia_estelar,
            List<Mision_Asignada> misiones_asignadas) {
        this.id = id;
        this.rango = rango;
        this.nombre = nombre;
        this.licencia_estelar = licencia_estelar;
        this.misiones_asignadas = misiones_asignadas;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Rango getRango() {
        return rango;
    }

    public void setRango(Rango rango) {
        this.rango = rango;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getLicencia_estelar() {
        return licencia_estelar;
    }

    public void setLicencia_estelar(String licencia_estelar) {
        this.licencia_estelar = licencia_estelar;
    }

    public List<Mision_Asignada> getMisiones_asignadas() {
        return misiones_asignadas;
    }

    public void setMisiones_asignadas(List<Mision_Asignada> misiones_asignadas) {
        this.misiones_asignadas = misiones_asignadas;
    }

    @Override
    public String toString() {
        return "Persona [id=" + id + ", rango=" + rango + ", nombre=" + nombre + ", licencia_estelar="
                + licencia_estelar + ", misiones_asignadas=" + misiones_asignadas + "]";
    }

}
