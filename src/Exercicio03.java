// Autor: Vinicius Barbosa

package src;

public class Exercicio03 {
    public static int numeroMultiplo(int a, int b) {
        if (a % b == 0) {
            return a;
        } else {
            return 0;
        }
    }

    public static void main(String[] args) {
        int resultado = numeroMultiplo(10, 5);
        System.out.println(resultado);
    }
}