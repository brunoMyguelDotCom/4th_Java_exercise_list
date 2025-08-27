// Autor: Vinicius Barbosa

package src;

public class Exercicio05 {
    public static double valorAbsoluto(double numero) {
        if (numero < 0) {
            return -numero;
        } else {
            return numero;
        }
    }

    public static void main(String[] args) {
        double numero = -5.0;
        System.out.println(valorAbsoluto(numero));
    }
}
