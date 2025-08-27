// Autor: Bruno Myguel

package src;

public class Exercicio14 {
    public static String verificaPrimeiraLetra(String texto) {
        String primeiraLetra = String.valueOf(texto.charAt(0));
        return "Primeira letra: " + primeiraLetra;
    }

    public static void main(String[] args) {
        String nome = "João";

        verificaPrimeiraLetra(nome);

        System.out.println(verificaPrimeiraLetra(nome));

        String sobrenome = "Silva";
        verificaPrimeiraLetra(sobrenome);
        System.out.println(verificaPrimeiraLetra(sobrenome));
    }
}
