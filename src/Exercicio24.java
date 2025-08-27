/*
 Autor: Guilherme P. Friedrich
 Objetivo : Escreva uma função que receba um número e retorne true se for múltiplo de 3 e 5 ao mesmo tempo.
 */

package src;

public class Exercicio24 {

    public static boolean multiplos(int num) {
        return (num % 3 == 0) && (num % 5 == 0);
    }

    public static void main(String[] args) {
        System.out.println(multiplos(30));
        System.out.println(multiplos(15));
        System.out.println(multiplos(18));
        System.out.println(multiplos(45));
    }

}
