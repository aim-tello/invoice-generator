package org.hekapro.com.resources;

import java.util.Map;

import javax.print.attribute.standard.Media;

import org.hekapro.com.model.ContenidoReporte;
import org.hekapro.com.service.ReporteService;

import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/reporte")
public class ReporteResource {

    @Inject
    ReporteService rs;

    @GET
    @Produces("application/pdf")
    public Response generarPdf() {
        Map<String, Object> datos = rs.llenaReporte();
        return rs.generaReporte(datos);
    }

    @POST
    @Produces("application/pdf")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response generarPdfPrametrizado(ContenidoReporte contenido) {
        Map<String, Object> datos = rs.llenaReporte(contenido);
        return rs.generaReporte(datos);
    }

}
