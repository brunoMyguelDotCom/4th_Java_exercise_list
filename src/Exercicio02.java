// Autor: Vinicius Barbosa

package src;

public class Exercicio02 {
    public static int maior(int a, int b) {
        if (a > b) {
            return a;
        } else {
            return b;
        }
    }

    public static void main(String[] args) {
        int resultado = maior(10, 20);
        System.out.println("O maior número é: " + resultado);
    }
}