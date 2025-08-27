/*
 Autor: Guilherme P. Friedrich
 Objetivo: Desenvolva uma função que receba uma String e retorne true se ela contém
apenas letras (sem números).
 */

package src;

public class Exercicio16 {

    public static boolean apenasLetras(String texto) {
        return texto.matches("[a-zA-Z]+");
    }
    
    public static void main (String[] args  ) {

        System.out.println(apenasLetras ("Hello world "));


    }
    
}
