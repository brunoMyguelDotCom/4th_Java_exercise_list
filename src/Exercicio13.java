// Autor: Vinicius Barbosa

package src;

public class Exercicio13 {
    public static void verificaVogal(char c) {
        c = Character.toLowerCase(c);
        if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
            System.out.println(c + " é uma vogal.");
        } else {
            System.out.println(c + " não é uma vogal.");
        }
    }

    public static void main(String[] args) {
        verificaVogal('a');
        verificaVogal('b');
        verificaVogal('E');
        verificaVogal('f');
    }
}