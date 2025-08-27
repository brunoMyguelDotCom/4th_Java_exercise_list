// Autor: Bruno Myguel

package src;

public class Exercicio10 {

    public static int raizQuadrada(int n) {
        int i = 0;
        while (i * i <= n) {
            if (i * i == n)
                return i;
            i++;
        }

        return -1;
    }

    public static boolean quadradoPerfeito(int n) {
        int raiz = raizQuadrada(n);

        if (raiz != -1) {
            return true;

        } else {
            return false;
        }
    }

    public static void main(String[] args) {

        int numero = 16;
        int numeroDois = 20;

        boolean resultado = quadradoPerfeito(numero);
        boolean resultadoDois = quadradoPerfeito(numeroDois);

        System.out.println("numero " + numero + " eh quadrado perfeito? " + resultado);

        System.out.println("numero " + numeroDois + " eh quadrado perfeito? " + resultadoDois);
    }
}
