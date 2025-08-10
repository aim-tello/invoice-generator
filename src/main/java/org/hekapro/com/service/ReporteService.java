package org.hekapro.com.service;

import java.util.Map;

import org.hekapro.com.model.ContenidoReporte;

import jakarta.ws.rs.core.Response;

public interface ReporteService {
    Response generaReporte(Map<String, Object> datos);

    Map<String, Object> llenaReporte();

    Map<String, Object> llenaReporte(ContenidoReporte contenido);
}
