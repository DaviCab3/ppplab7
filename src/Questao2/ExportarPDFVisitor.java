package Questao2;

public class ExportarPDFVisitor implements Visitor {

    @Override
    public void visitar(Paragrafo p) {
        System.out.println("PDF -> " + p.getTexto());
    }

    @Override
    public void visitar(Imagem i) {
        System.out.println("PDF -> " + i.getNomeArquivo());
    }

    @Override
    public void visitar(Tabela t) {
        System.out.println("PDF -> tabela");
    }
}
