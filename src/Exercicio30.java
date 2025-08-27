// Autor: Bruno Myguel

package src;

class Exercicio30 {

    public static boolean verificacao(int num) {
        if (num < 0 || num < 10 || num > 30) {
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        int numero = 16;

        boolean resultado = verificacao(numero);
        System.out.println("O numero " + numero + " esta fora do intervalo de 10 a 30? " + resultado);
    }
}