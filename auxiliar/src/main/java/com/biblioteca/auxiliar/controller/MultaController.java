package com.biblioteca.auxiliar.controller;

import com.biblioteca.auxiliar.service.MultaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.Map;

@RestController
public class MultaController {

    private final MultaService multas;

    public MultaController(MultaService multas) {
        this.multas = multas;
    }

    @GetMapping("/")
    public Map<String, String> salud() {
        return Map.of("servicio", "auxiliar", "estado", "ok");
    }

    @GetMapping("/api/multas/calcular")
    public ResponseEntity<Map<String, Object>> calcular(
            @RequestParam(required = false) String seccion,
            @RequestParam(required = false) Integer diasAtraso) {
        if (diasAtraso == null || diasAtraso < 0) {
            return ResponseEntity.badRequest().body(Map.of(
                    "message", "diasAtraso es requerido y debe ser un entero mayor o igual a cero"));
        }
        if (seccion == null) {
            return ResponseEntity.badRequest().body(Map.of(
                    "message", "seccion debe ser GENERAL, INFANTIL o REFERENCIA"));
        }

        BigDecimal multaPorDia = multas.multaPorDia(seccion);
        if (multaPorDia == null) {
            return ResponseEntity.badRequest().body(Map.of(
                    "message", "seccion debe ser GENERAL, INFANTIL o REFERENCIA"));
        }

        return ResponseEntity.ok(Map.of(
                "seccion", seccion,
                "diasAtraso", diasAtraso,
                "multaPorDia", multaPorDia,
                "multaTotal", multas.multaTotal(seccion, diasAtraso)
        ));
    }
}
