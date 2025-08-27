// Autor: Vinicius Barbosa

package src;

public class Exercicio09 {
    public static int somaSePositivos(int a, int b) {
        if (a > 0 && b > 0) {
            return a + b;
        }
        return 0;
    }

    public static void main(String[] args) {
        int resultado = somaSePositivos(10, 20);
        System.out.println("A soma dos números positivos é: " + resultado);
        resultado = somaSePositivos(-10, 5);
        if (resultado == 0) {
            System.out.println("Nenhum número positivo foi somado.");
        }
    }
}