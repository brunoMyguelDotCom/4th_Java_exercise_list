// Autor: Vinicius Barbosa

package src;

public class Exercicio15 {
    public static void comecaComA(String texto) {
        if (texto.charAt(0) == 'A' || texto.charAt(0) == 'a') {
            System.out.println("A string começa com 'A'");
        } else {
            System.out.println("A string não começa com 'A'");
        }
    }

    public static void main(String[] args) {
        comecaComA("Cavalo");
        comecaComA("Abacaxi");
    }
}
