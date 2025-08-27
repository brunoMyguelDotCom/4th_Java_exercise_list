// Autor: Bruno Myguel

package src;

public class Exercicio12 {

    public static String verificaString(String text01, String texto02) {
        if (text01.equalsIgnoreCase(texto02)) {
            return "As strings são iguais.";
        } else {
            return "As strings são diferentes.";
        }
    }

    public static void main(String[] args) {
        String nome = "João";
        String sobrenome = "joão";

        System.out.println(verificaString(nome, sobrenome));
    }
}
