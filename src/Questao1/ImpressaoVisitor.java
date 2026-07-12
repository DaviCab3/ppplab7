package Questao1;

public class ImpressaoVisitor implements Visitor {

    @Override
    public void visitar(Carro carro) {
        System.out.println("CARRO");
        System.out.println("Cor: " + carro.getCor());
        System.out.println("Marca: " + carro.getMarca());
        System.out.println("Modelo: " + carro.getModelo());
    }

    @Override
    public void visitar(Bicicleta bicicleta) {
        System.out.println("BICICLETA");
        System.out.println("Cor: " + bicicleta.getCor());
    }

    @Override
    public void visitar(Onibus onibus) {
        System.out.println("ÔNIBUS");
        System.out.println("Lugares: " + onibus.getQuantidadeLugares());
        System.out.println("Ano: " + onibus.getAnoFabricacao());
    }
}
