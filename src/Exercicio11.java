// Autor: Vinicius Barbosa

package src;

public class Exercicio11 {
    public static int tamanhoDaString(String texto) {
        if (texto == null) {
            return 0;
        }
        return texto.length();
    }

    public static void main(String[] args) {
        String texto = "Hello, World!";
        int tamanho = tamanhoDaString(texto);
        if (tamanho == 0) {
            System.out.println("A string está vazia.");
        } else {
            System.out.println("O tamanho da string é: " + tamanho);
        }
    }
}
