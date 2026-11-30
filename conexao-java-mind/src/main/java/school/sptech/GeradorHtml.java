package school.sptech;


import java.time.LocalDateTime;
import java.util.List;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;
import org.thymeleaf.templatemode.TemplateMode;
import org.thymeleaf.templateresolver.ClassLoaderTemplateResolver;

public class GeradorHtml {

    private final TemplateEngine templateEngine;

    public GeradorHtml() {
        // Diz ao Thymeleaf onde procurar os templates: src/main/resources/templates/*.html
        ClassLoaderTemplateResolver resolver = new ClassLoaderTemplateResolver();
        resolver.setPrefix("templates/");
        resolver.setSuffix(".html");
        resolver.setTemplateMode(TemplateMode.HTML);
        resolver.setCharacterEncoding("UTF-8");

        templateEngine = new TemplateEngine();
        templateEngine.setTemplateResolver(resolver);
    }

    public String gerarHtmlRelatorioAlertas(List<Violacao> violacoes, String nomeEmpresa) {
        Integer TotalAlestas = 0;
        for (Violacao violacao : violacoes) {
            TotalAlestas += violacao.getOcorrencias();
        }

        // Variáveis que o template vai enxergar como ${produtos}, ${valorTotal} e ${dataGeracao}
        Context contexto = new Context();
        contexto.setVariable("nomeEmpresa", nomeEmpresa);
        contexto.setVariable("violacoes", violacoes);
        contexto.setVariable("totalAlertas", TotalAlestas);
        contexto.setVariable("dataGeracao", LocalDateTime.now());

        return templateEngine.process("relatorio-alertas", contexto);
    }

    public String gerarHtmlRelatorioClp(Clp clp, String nomeEmpresa) {
        Context contexto = new Context();
        contexto.setVariable("nomeEmpresa", nomeEmpresa);
        contexto.setVariable("clp", clp);
        contexto.setVariable("leituras", clp.getLeituras());
        contexto.setVariable("dataGeracao", LocalDateTime.now());
        return templateEngine.process("relatorio-clp", contexto);
    }
}
