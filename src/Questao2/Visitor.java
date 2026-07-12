package Questao2;


public interface Visitor {

    void visitar(Paragrafo p);

    void visitar(Imagem i);

    void visitar(Tabela t);

}
