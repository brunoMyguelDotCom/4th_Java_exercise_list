// Autor: Vinicius Barbosa

package src;

public class Exercicio27 {
    public static float potencia(float a, float b) {
        float resultado = 1;
        for (int i = 0; i < b; i++) {
            resultado *= a;
        }
        return resultado;
    }

    public static void main(String[] args) {
        float resultado = potencia(5, 5);
        System.out.println(resultado);
    }
}
