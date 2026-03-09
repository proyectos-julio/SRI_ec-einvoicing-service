package com.ec.einvoicing.domain.service;

import com.ec.einvoicing.infrastructure.adapter.out.persistence.entity.DocumentoElectronicoEntity;
import com.ec.einvoicing.infrastructure.adapter.out.persistence.entity.DocumentoDetalleEntity;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ec.einvoicing.infrastructure.adapter.out.persistence.entity.DocumentoImpuestoEntity;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import io.quarkus.qute.Engine;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.xhtmlrenderer.pdf.ITextRenderer;
import java.io.ByteArrayOutputStream;
import java.util.Base64;

@ApplicationScoped
public class RideGeneratorService {

    @Inject
    Engine quteEngine;

    public byte[] generateFacturaRide(DocumentoElectronicoEntity doc) throws Exception {
        // 1. Generate Barcode Base64
        String barcodeBase64 = generateBarcodeBase64(doc.claveAcceso);

        // Parse adicionales JSON
        java.util.List<java.util.Map<String, String>> adicionalesList = new java.util.ArrayList<>();
        try {
            if (doc.infoAdicional != null && !doc.infoAdicional.isEmpty() && !doc.infoAdicional.equals("{}")) {
                ObjectMapper mapper = new ObjectMapper();
                adicionalesList = mapper.readValue(doc.infoAdicional,
                        new TypeReference<java.util.List<java.util.Map<String, String>>>() {
                        });
            }
        } catch (Exception e) {
            // Ignore parsing errors
        }

        // 2. Render HTML via Qute
        String htmlContent = quteEngine.getTemplate("ride_factura.html")
                .data("doc", doc)
                .data("empresa", doc.empresa)
                .data("barcodeBase64", barcodeBase64)
                .data("adicionales", adicionalesList)
                .render();

        // 3. Convert HTML to PDF using Flying Saucer
        try (ByteArrayOutputStream os = new ByteArrayOutputStream()) {
            ITextRenderer renderer = new ITextRenderer();

            // Flying Saucer strictly requires parsing the HTML string with base URL for
            // resolving resources (like fonts if needed)
            renderer.setDocumentFromString(htmlContent, null);
            renderer.layout();
            renderer.createPDF(os);

            return os.toByteArray();
        }
    }

    private String generateBarcodeBase64(String text) throws Exception {
        if (text == null || text.isEmpty()) {
            return "";
        }
        BitMatrix bitMatrix = new MultiFormatWriter().encode(text, BarcodeFormat.CODE_128, 400, 80);
        try (ByteArrayOutputStream pngOutputStream = new ByteArrayOutputStream()) {
            MatrixToImageWriter.writeToStream(bitMatrix, "PNG", pngOutputStream);
            byte[] pngData = pngOutputStream.toByteArray();
            return "data:image/png;base64," + Base64.getEncoder().encodeToString(pngData);
        }
    }
}
