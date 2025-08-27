// Autor: Vinicius Barbosa

package src;

public class Exercicio29 {
    public static boolean verificaNumeroPerfeito(int numero) {
        int soma = 0;

        for (int i = 1; i < numero; i++) {
            if (numero % i == 0) {
                soma += i;
            }
        }

        if (soma == numero) {
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args) {
        System.out.println(verificaNumeroPerfeito(5));
        System.out.println(verificaNumeroPerfeito(6));
    }
}
