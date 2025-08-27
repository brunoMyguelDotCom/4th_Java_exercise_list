/*
 Autor: Guilherme P. Friedrich
 Objetivo: Desenvolva uma função que receba uma String e verifique se termina com a
 letra "z".
 */

package src;

public class Exercicio20 {

    public static boolean finalComZ(String texto) {
        return texto.endsWith("z");
    }

    public static void main(String[] args) {

        System.out.println(finalComZ("Programar em Java me traz paz"));
        System.out.println(finalComZ("Programar em Java é meu passatempo favorito"));
    }

}