package Questao2;

public class ExportarHTMLVisitor implements Visitor {

    @Override
    public void visitar(Paragrafo p) {
        System.out.println("<p>" + p.getTexto() + "</p>");
    }

    @Override
    public void visitar(Imagem i) {
        System.out.println("<img src='" + i.getNomeArquivo() + "'>");
    }

    @Override
    public void visitar(Tabela t) {
        System.out.println("<table>");
    }
}
