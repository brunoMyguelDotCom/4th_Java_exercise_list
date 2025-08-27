/*
 Autor: Guilherme P. Friedrich
 Crie uma função que receba uma String e retorne a mesma em letras maiúsculas.
*/

package src;

public class Exercicio19 {

    public static String letrasMaiuscula( String frase ) { 

        return frase.toUpperCase();

    }

    public static void main(String[] args) {

        String frase = ("eu amo java, demais.");
        String fraseModificada = letrasMaiuscula(frase);

        System.out.println("Frase Original: " + frase);
        System.out.println("Frase Modificada: " + fraseModificada);

        
    }
    
}
