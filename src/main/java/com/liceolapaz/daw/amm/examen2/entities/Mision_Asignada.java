package com.liceolapaz.daw.amm.examen2.entities;

import java.math.BigDecimal;

import com.liceolapaz.daw.amm.examen2.enums.Estado_Mision;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "mision_asignada")
public class Mision_Asignada {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "fecha_estelar", nullable = false)
    private BigDecimal fecha_estelar;

    @Column(name = "estado_mision", nullable = false)
    @Enumerated(EnumType.STRING)
    private Estado_Mision estado_mision;

    @Column(name = "presupuesto_mision", nullable = false)
    private BigDecimal presupuesto_mision;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tripulante_id")
    private Persona persona;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "nave_id")
    private Nave nave;

    public Mision_Asignada() {
    }

    public Mision_Asignada(Long id, BigDecimal fecha_estelar, Estado_Mision estado_mision,
            BigDecimal presupuesto_mision, Persona persona, Nave nave) {
        this.id = id;
        this.fecha_estelar = fecha_estelar;
        this.estado_mision = estado_mision;
        this.presupuesto_mision = presupuesto_mision;
        this.persona = persona;
        this.nave = nave;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getFecha_estelar() {
        return fecha_estelar;
    }

    public void setFecha_estelar(BigDecimal fecha_estelar) {
        this.fecha_estelar = fecha_estelar;
    }

    public Estado_Mision getEstado_mision() {
        return estado_mision;
    }

    public void setEstado_mision(Estado_Mision estado_mision) {
        this.estado_mision = estado_mision;
    }

    public BigDecimal getPresupuesto_mision() {
        return presupuesto_mision;
    }

    public void setPresupuesto_mision(BigDecimal presupuesto_mision) {
        this.presupuesto_mision = presupuesto_mision;
    }

    public Persona getPersona() {
        return persona;
    }

    public void setPersona(Persona persona) {
        this.persona = persona;
    }

    public Nave getNave() {
        return nave;
    }

    public void setNave(Nave nave) {
        this.nave = nave;
    }

    @Override
    public String toString() {
        return "Mision_Asignada [id=" + id + ", fecha_estelar=" + fecha_estelar + ", estado_mision=" + estado_mision
                + ", presupuesto_mision=" + presupuesto_mision + ", persona=" + persona + ", nave=" + nave + "]";
    }
}
