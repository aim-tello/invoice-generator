package org.hekapro.com.resources;

import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.pdf.PdfWriter;
import io.quarkus.qute.Template;
import io.quarkus.qute.TemplateInstance;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.io.ByteArrayOutputStream;
import java.io.StringReader;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

import org.xhtmlrenderer.pdf.ITextRenderer; // Flying Saucer renderer (opcional para HTML -> PDF)

@Path("/reporte")
public class ReporteResource {

    @Inject
    Template index; // se refiere al archivo documento.html

    @GET
    @Produces("application/pdf")
    public Response generarPdf() {
        Map<String, Object> datos = new HashMap<>();
        datos.put("nombre", "Andres");
        datos.put("fecha", LocalDate.now().toString());

        // Renderiza HTML desde Qute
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
                    .header("Content-Disposition", "inline; filename=\"reporte.pdf\"")
                    .build();
        } catch (Exception e) {
            throw new WebApplicationException("Error generando PDF", e);
        }
    }
}
