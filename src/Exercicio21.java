/*
 Autor: Guilherme P. Friedrich
 Crie uma função que receba um número inteiro e retorne true se for primo
 */

package src;

import java.util.Scanner;

public class Exercicio21 {

    public static boolean numPrimo(int num) {

        if (num <= 1) {
            return false;
        }
        for (int i = 2; i < num; i++) {
            if (num % i == 0) {
                return false;
            }
        }

        return true;

    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um número inteiro para verificar se o mesmo é um Número Primo: ");
        int num = scanner.nextInt();
        scanner.close();

        boolean resultPrimo = numPrimo(num);
        System.out.print("O número " + num + " é classificado com um número primo? : " + resultPrimo);

    }

}