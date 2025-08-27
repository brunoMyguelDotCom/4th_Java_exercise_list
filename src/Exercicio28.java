// Autor: Bruno Myguel

package src;

public class Exercicio28 {

    public static int fatorial(int numero) {
        if (numero == 0 || numero == 1) {
            return 1;
        }

        for (int i = numero - 1; i >= 1; i--) {
            numero *= i;
        }
        return numero;

    }

    public static void main(String[] args) {
        int numero = 16;

        int resultado = fatorial(numero);
        System.out.println("O fatorial de " + numero + " é: " + resultado);
    }
}
