package Questao2;

public class ContadorPalavrasVisitor implements Visitor {

    private int total = 0;

    @Override
    public void visitar(Paragrafo p) {
        total += p.getTexto().split(" ").length;
    }

    @Override
    public void visitar(Imagem i) {
        // não conta palavras
    }

    @Override
    public void visitar(Tabela t) {
        // não conta palavras
    }

    public int getTotal() {
        return total;
    }
}