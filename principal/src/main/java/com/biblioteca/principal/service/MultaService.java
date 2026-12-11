package com.biblioteca.principal.service;

import com.biblioteca.principal.entity.Seccion;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.Map;

@Service
public class MultaService {

    private final RestClient cliente;

    public MultaService(@Value("${aux.url}") String urlAuxiliar) {
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(Duration.ofSeconds(2));
        factory.setReadTimeout(Duration.ofSeconds(3));
        this.cliente = RestClient.builder()
                .baseUrl(urlAuxiliar)
                .requestFactory(factory)
                .build();
    }

    public BigDecimal multaPorDia(Seccion seccion) {
        try {
            Object respuesta = cliente.get()
                    .uri(uri -> uri.path("/api/multas/calcular")
                            .queryParam("seccion", seccion.name())
                            .queryParam("diasAtraso", 0)
                            .build())
                    .retrieve()
                    .body(Object.class);
            return extraerMulta(respuesta);
        } catch (Exception exception) {
            return null;
        }
    }

    private BigDecimal extraerMulta(Object respuesta) {
        if (respuesta instanceof Number numero) {
            return new BigDecimal(numero.toString());
        }
        if (respuesta instanceof Map<?, ?> valores) {
            for (String campo : new String[]{"multaPorDia", "multa", "valor", "importe", "resultado"}) {
                Object valor = valores.get(campo);
                if (valor instanceof Number numero) {
                    return new BigDecimal(numero.toString());
                }
            }
        }
        return null;
    }
}
