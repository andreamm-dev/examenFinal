package com.liceolapaz.daw.amm.examen2.dtos;

import com.liceolapaz.daw.amm.examen2.enums.Rango;

public record PersonaDTO(
    String nombre,
    Rango rango,
    String licencia_estelar
) {

}
