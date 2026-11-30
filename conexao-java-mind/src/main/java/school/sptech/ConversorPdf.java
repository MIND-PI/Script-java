package school.sptech;

import com.openhtmltopdf.pdfboxout.PdfRendererBuilder;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class ConversorPdf {

    public void converterHtmlParaPdf(File pastaRelatorios, String html, String nomeArquivo) {
        System.out.printf("Iniciando conversão do HTML para %s%n", nomeArquivo);

        // Se a pasta existe, listo os arquivos da pasta e excluído cada um

        try (OutputStream arquivo = new FileOutputStream(pastaRelatorios + "/" + nomeArquivo)) {
            PdfRendererBuilder builder = new PdfRendererBuilder();
            builder.useFastMode();
            // O segundo parâmetro (baseUri) é usado para resolver caminhos relativos, como imagens
            builder.withHtmlContent(html, null);
            builder.toStream(arquivo);
            builder.run();

            System.out.println("Arquivo gerado com sucesso!");
        } catch (Exception e) {
            throw new RuntimeException("Erro ao gerar o PDF: " + e.getMessage(), e);
        }
    }
}
