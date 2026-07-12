package Questao1;

public class MensagemVisitor implements Visitor {

    @Override
    public void visitar(Carro carro) {
        System.out.println("Favor atualizar dados do IPVA.");
    }

    @Override
    public void visitar(Bicicleta bicicleta) {
        System.out.println("Comemore no parque o dia do ciclismo.");
    }

    @Override
    public void visitar(Onibus onibus) {
        System.out.println("Atenção para atualização das licenças.");
    }
}