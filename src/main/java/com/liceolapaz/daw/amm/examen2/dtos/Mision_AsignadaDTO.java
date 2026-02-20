package com.liceolapaz.daw.amm.examen2.dtos;

import java.math.BigDecimal;

import com.liceolapaz.daw.amm.examen2.enums.Estado_Mision;

public record Mision_AsignadaDTO(
    BigDecimal fecha_estelar,
    Estado_Mision estado_mision,
    BigDecimal presupuesto_mision
) {

}
