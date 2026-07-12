package Questao2;

public class Main {

    public static void main(String[] args) {

        ElementoDocumento[] elementos = {
                new Paragrafo("Olá mundo"),
                new Imagem("foto.png"),
                new Tabela(3, 4),
                new Paragrafo("Visitor é muito legal")
        };

        Visitor html = new ExportarHTMLVisitor();

        for (ElementoDocumento e : elementos) {
            e.aceitar(html);
        }

        System.out.println("----------------");

        ContadorPalavrasVisitor contador = new ContadorPalavrasVisitor();

        for (ElementoDocumento e : elementos) {
            e.aceitar(contador);
        }

        System.out.println("Total de palavras: " + contador.getTotal());
    }
}
