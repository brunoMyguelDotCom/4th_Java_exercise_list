// Autor: Bruno Myguel

package src;

public class Exercicio06 {

    public static void verificaNumeroMenor(int numeroUm, int numeroDois, int numeroTres) {
        int menorNumero = 99999;
        if (numeroUm < menorNumero) {
            menorNumero = numeroUm;
        }

        if (numeroDois < menorNumero) {
            menorNumero = numeroDois;
        }

        if (numeroTres < menorNumero) {
            menorNumero = numeroTres;
        }

        System.out.println("O menor número eh: " + menorNumero);

    }

    public static void main(String[] args) {
        int numeroUm = 9182;
        int numeroDois = 875;
        int numeroTres = 52;

        verificaNumeroMenor(numeroUm, numeroDois, numeroTres);
    }
}