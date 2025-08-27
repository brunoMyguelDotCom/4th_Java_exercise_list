/*
 Autor: Guilherme P. Friedrich
 Objetivo: Escreva uma função que receba uma String e verifique se contém a palavra "Java"
 */

package src;

import java.util.Scanner;

public class Exercicio18 {

    public static Boolean verificacaoPalavra(String frase) {

        return frase.contains("java");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite uma frase para verificar se contém a palavra \"java\": ");
        String fraseUsuario = sc.nextLine();
        boolean contemJava = verificacaoPalavra(fraseUsuario);
        System.out.println("A frase contém a palavra indicada: " + contemJava);

        sc.close();

    }

}
