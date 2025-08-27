/*
 Autor: Guilherme P. Friedrich
 Objetivo: . Implemente uma função que receba uma String e substitua todas as letra "a" por "@".
 */

package src;

public class Exercicio17 {

    public static String subsLetraA(String caracterString){
        if (caracterString == null) return null;
        return caracterString.replace('a', '@');
    }

    public static void main(String [] args) {

    String exemplo = "Eu amo java.";
    String resultado = subsLetraA(exemplo);
    System.out.println("Original: " + exemplo);
    System.out.println("Modificado: " + resultado);

    }

    
}
