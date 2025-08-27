/*
 Autor: Guilherme P. Friedrich
 Objetivo: Crie uma função que receba três números inteiros e retorne true se todos forem diferentes.
 */

package src;

public class Exercicio25 {

    public static boolean numDif (int a , int b , int c) {

        return ( a != b) && ( b != c) && (c != a);
    }

    public static void main(String [] args) {
        System.out.println(numDif(14, 538, 248));
        System.out.println(numDif(232, 278, 232));
        System.out.println(numDif(345, 111, 248));
        System.out.println(numDif(14, 138, 14));
    }
    
}
