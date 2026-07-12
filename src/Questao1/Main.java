package Questao1;

public class Main {

    public static void main(String[] args) {

        Veiculo carro = new Carro("Preto", "Toyota", "Corolla");
        Veiculo bicicleta = new Bicicleta("Azul");
        Veiculo onibus = new Onibus(48, 2022);

        Visitor impressao = new ImpressaoVisitor();
        Visitor mensagem = new MensagemVisitor();

        carro.aceitar(impressao);
        bicicleta.aceitar(impressao);
        onibus.aceitar(impressao);

        System.out.println("------------------");

        carro.aceitar(mensagem);
        bicicleta.aceitar(mensagem);
        onibus.aceitar(mensagem);

    }
}
