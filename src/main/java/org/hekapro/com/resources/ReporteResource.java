package org.hekapro.com.resources;

import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.pdf.PdfWriter;

import io.quarkus.logging.Log;
import io.quarkus.qute.Template;
import io.quarkus.qute.TemplateInstance;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.StringReader;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

import org.hekapro.com.service.ReporteService;
import org.xhtmlrenderer.pdf.ITextRenderer; // Flying Saucer renderer (opcional para HTML -> PDF)

@Path("/reporte")
public class ReporteResource {

    /*
     * final Locale localeWithScript = new
     * Locale.Builder().setLanguage("es").setScript("Latn").setRegion("MX").build();
     * final DateTimeFormatter formatter =
     * DateTimeFormatter.ofPattern("dd MMM yyyy", localeWithScript);
     */
    @Inject
    ReporteService rs; // se refiere al archivo documento.html

    @GET
    @Produces("application/pdf")
    public Response generarPdf() {
        Map<String, Object> datos = rs.llenaReporte();
        return rs.generaReporte(datos);
    }

    @POST
    @Produces("application/pdf")
    public Response generarPdfPrametrizado() {
        Map<String, Object> datos = rs.llenaReporte();
        return rs.generaReporte(datos);
    }

    /*
     * private Response generaReporte(Map<String, Object> datos) {
     * TemplateInstance instancia = index.data(datos);
     * String html = instancia.render();
     * 
     * try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
     * // Convertimos HTML a PDF usando Flying Saucer + OpenPDF
     * ITextRenderer renderer = new ITextRenderer();
     * renderer.setDocumentFromString(html);
     * renderer.layout();
     * renderer.createPDF(baos);
     * 
     * return Response.ok(baos.toByteArray())
     * .type("application/pdf")
     * .header("Content-Disposition", "inline; filename=\"reporte.pdf\"")
     * .build();
     * } catch (Exception e) {
     * Log.debug(e);
     * }
     * return Response.serverError().build();
     * }
     * 
     * private Map<String, Object> llenaReporte() {
     * Map<String, Object> datos = new HashMap<>();
     * 
     * datos.put("nombre", "Andres");
     * llenaInformacionComun(datos);
     * return datos;
     * }
     */

    /*
     * private void llenaInformacionComun(Map<String, Object> datos) {
     * datos.put("fechaCreacion", LocalDate.now().format(formatter).toString());
     * datos.put("fechaValido",
     * LocalDate.now().plusMonths(1).format(formatter).toString());
     * datos.put("logoBase64", imagenABase64("src/main/resources/images/logo.png"));
     * }
     * 
     * private String imagenABase64(String path) {
     * byte[] bytes;
     * try {
     * bytes = java.nio.file.Files.readAllBytes(java.nio.file.Paths.get(path));
     * return java.util.Base64.getEncoder().encodeToString(bytes);
     * } catch (IOException e) {
     * 
     * Log.debug(e);
     * }
     * return "";
     * }
     */
}
