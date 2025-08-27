/*
 Autor: Guilherme P. Friedrich
 Objetivo: Implemente uma função que receba um número e retorne true se for ímpar e maior que 50.
 */

package src;

public class Exercicio22 {

    public static boolean numImparCin(int num) {

        if (num < 50 && num % 2 == 0) {

            return false;
        }

        return true;
    }

    public static void main(String[] args) {

        int num = 77;
        System.out.println("O número " + num + " é ímpar e maior que 50? : " + numImparCin(num));

    }

}
