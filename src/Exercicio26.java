// Autor: Bruno Myguel

package src;

public class Exercicio26 {

    public static int raizQuadrada(int numero) {
        int i = 0;
        while (i * i <= numero) {
            if (i * i == numero) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static void main(String[] args) {
        int numero = 25;

        int resultado = raizQuadrada(numero);
        System.out.println("A raiz quadrada de " + numero + " é: " + resultado);
    }
}
