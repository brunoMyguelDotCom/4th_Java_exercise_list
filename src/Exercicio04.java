// Autor: Vinicius Barbosa

package src;

public class Exercicio04 {

    public static boolean verificaSeNumeroEhPar(int numero) {
        if (numero % 2 == 0) {
            System.out.println("O numero " + numero + " eh par.");
            return true;
        } else {
            System.out.println("O numero " + numero + " eh impar.");
            return false;
        }
    }

    public static void main(String[] args) {
        int numeroVerificado = 5;

        verificaSeNumeroEhPar(numeroVerificado);
    }
}
