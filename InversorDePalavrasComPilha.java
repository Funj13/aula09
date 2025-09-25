import java.util.Stack;
import java.util.Scanner;

public class InversorDePalavrasComPilha {

    public static String inverterLetrasDasPalavras(String fraseOriginal) {
        if (fraseOriginal == null || fraseOriginal.isEmpty()) {
            return "";
        }

        String[] palavras = fraseOriginal.split(" ");
        StringBuilder resultado = new StringBuilder();
        Stack<Character> pilhaDeLetras = new Stack<>();

        for (int i = 0; i < palavras.length; i++) {
            String palavra = palavras[i];

            for (char letra : palavra.toCharArray()) {
                pilhaDeLetras.push(letra);
            }

            while (!pilhaDeLetras.isEmpty()) {
                resultado.append(pilhaDeLetras.pop());
            }

            if (i < palavras.length - 1) {
                resultado.append(" ");
            }
        }

        return resultado.toString();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite a frase para inverter as letras de cada palavra:");
        String frase = scanner.nextLine();
        String resultado = inverterLetrasDasPalavras(frase);
        System.out.println("Resultado: " + resultado);
        scanner.close();
    }
}