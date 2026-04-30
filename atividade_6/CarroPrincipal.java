package atividade_6;

public class CarroPrincipal {
    public static void main(String[] args) {
        Carro meuCarro = new Carro("Fiat", "Preto-123", 95000);

        meuCarro.Exibir();
        meuCarro.Movimentar();
        meuCarro.Ligar();
        meuCarro.Movimentar();        
        meuCarro.Buzinar();
    }
    
}
