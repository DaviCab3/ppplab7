package Questao2;

public class Tabela implements ElementoDocumento {

    private int linhas;
    private int colunas;

    public Tabela(int linhas, int colunas) {
        this.linhas = linhas;
        this.colunas = colunas;
    }

    public int getLinhas() {
        return linhas;
    }

    public int getColunas() {
        return colunas;
    }

    @Override
    public void aceitar(Visitor visitor) {
        visitor.visitar(this);
    }
}
