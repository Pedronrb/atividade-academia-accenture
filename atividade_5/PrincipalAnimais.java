package atividade_5;

public class PrincipalAnimais {
    public static void main(String[] args) {
        
        Gato gato1 = new Gato("Accen", 2);
        Dog dog1 = new Dog("Ture", 3);

        gato1.emitirSom();
        dog1.emitirSom();
    }
}