package com.biblioteca.auxiliar.service;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Map;

@Service
public class MultaService {

    private static final Map<String, BigDecimal> TARIFAS_POR_DIA = Map.of(
            "GENERAL", new BigDecimal("0.50"),
            "INFANTIL", new BigDecimal("0.25"),
            "REFERENCIA", new BigDecimal("1.00")
    );

    public BigDecimal multaPorDia(String seccion) {
        return TARIFAS_POR_DIA.get(seccion);
    }

    public BigDecimal multaTotal(String seccion, int diasAtraso) {
        return multaPorDia(seccion)
                .multiply(BigDecimal.valueOf(diasAtraso))
                .setScale(2, RoundingMode.HALF_UP);
    }
}
