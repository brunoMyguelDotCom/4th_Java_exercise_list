// Autor: Bruno Myguel

package src;

public class Exercicio08 {
    public static int diferencaEmModulo(int a, int b) {
        if (a > b) {
            return a - b;
        } else {
            return b - a;
        }
    }

    public static void main(String[] args) {
        int numeroUm = 10;
        int numeroDois = 30;

        int diferenca = diferencaEmModulo(numeroUm, numeroDois);
        System.out.println("A diferença em modulo entre " + numeroUm + " e " + numeroDois + " eh: " + diferenca);
    }
}
