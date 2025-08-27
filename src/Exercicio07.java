// Autor: Vinicius Barbosa

package src;

public class Exercicio07 {
    public static void estaNoIntervalo(int numero) {
        if (numero >= 1 && numero <= 100) {
            System.out.println("O número " + numero + " está no intervalo.");
        } else {
            System.out.println("O número " + numero + " está fora do intervalo.");
        }
    }

    public static void main(String[] args) {
        int numero = 50;
        estaNoIntervalo(numero);
        numero = 150;
        estaNoIntervalo(numero);
    }
}
