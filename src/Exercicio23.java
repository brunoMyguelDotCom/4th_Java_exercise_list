/*
 Autor: Guilherme P. Friedrich
 Objetivo: Desenvolva uma função que receba dois números e retorne true se pelo menos um deles for par.
*/

package src;

public class Exercicio23 {

    public static boolean numPar(int a, int b) {
        return (a % 2 == 0) || (b % 2 == 0);
    }

    public static void main(String[] args) {

        System.out.println(numPar(1, 5));
        System.out.println(numPar(18, 7));
        System.out.println(numPar(183, 254));
        System.out.println(numPar(243, 457));
    }

}
