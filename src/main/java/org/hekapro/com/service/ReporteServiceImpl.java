package org.hekapro.com.service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.hekapro.com.model.ArticuloPresupuesto;
import org.hekapro.com.model.ContenidoReporte;
import org.xhtmlrenderer.pdf.ITextRenderer;

import io.quarkus.logging.Log;
import io.quarkus.qute.Template;
import io.quarkus.qute.TemplateInstance;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.core.Response;

@ApplicationScoped
public class ReporteServiceImpl implements ReporteService {

    final Locale localeWithScript = new Locale.Builder().setLanguage("es").setScript("Latn").setRegion("MX").build();
    final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yyyy", localeWithScript);

    @Inject
    Template index; // se refiere al archivo documento.html

    @Override
    public Response generaReporte(Map<String, Object> datos) {
        TemplateInstance instancia = index.data(datos);
        String html = instancia.render();

        try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
            // Convertimos HTML a PDF usando Flying Saucer + OpenPDF
            ITextRenderer renderer = new ITextRenderer();
            renderer.setDocumentFromString(html);
            renderer.layout();
            renderer.createPDF(baos);

            return Response.ok(baos.toByteArray())
                    .type("application/pdf")
                    .header("Content-Disposition", "attachment; filename=\"reporte.pdf\"")
                    .build();
        } catch (Exception e) {
            Log.debug(e);
        }
        return Response.serverError().build();
    }

    @Override
    public Map<String, Object> llenaReporte() {
        Map<String, Object> datos = new HashMap<>();
        ContenidoReporte contenido = new ContenidoReporte();
        contenido.setCliente("Andres");
        contenido.setHasIva(true);
        List<ArticuloPresupuesto> articulos = List.of(
                new ArticuloPresupuesto("Hosting (3 meses)", 1, 75),
                new ArticuloPresupuesto("Dominio (1 anio)", 1, 10),
                new ArticuloPresupuesto("Disenio de sitio web", 1, 300));
        contenido.setArticulos(articulos);
        contenido.setHasIsr(true);

        datos.put("contenido", contenido);
        llenaInformacionComun(datos);
        return datos;
    }

    @Override
    public Map<String, Object> llenaReporte(ContenidoReporte contenido) {
        Map<String, Object> datos = new HashMap<>();
        datos.put("contenido", contenido);
        llenaInformacionComun(datos);
        return datos;
    }

    private void llenaInformacionComun(Map<String, Object> datos) {
        datos.put("fechaCreacion", LocalDate.now().format(formatter).toString());
        datos.put("fechaValido", LocalDate.now().plusMonths(1).format(formatter).toString());
        datos.put("logoBase64", imagenABase64("src/main/resources/images/logo.png"));
    }

    private String imagenABase64(String path) {
        byte[] bytes;
        try {
            bytes = java.nio.file.Files.readAllBytes(java.nio.file.Paths.get(path));
            return java.util.Base64.getEncoder().encodeToString(bytes);
        } catch (IOException e) {

            Log.debug(e);
        }
        return "";
    }

}