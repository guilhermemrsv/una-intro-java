import java.util.Scanner;

public class OperacoesBasicas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Leitura dos números
        System.out.print("Digite o primeiro número: ");
        int num1 = scanner.nextInt();
        System.out.print("Digite o segundo número: ");
        int num2 = scanner.nextInt();

        // Subtração
        int subtracao = num1 - num2;
        System.out.println("Subtração: " + num1 + " - " + num2 + " = " + subtracao);

        // Multiplicação
        int multiplicacao = num1 * num2;
        System.out.println("Multiplicação: " + num1 + " * " + num2 + " = " + multiplicacao);

        // Divisão
        if (num2 != 0) {
            double divisao = (double) num1 / num2;
            System.out.println("Divisão: " + num1 + " / " + num2 + " = " + divisao);
        } else {
            System.out.println("Erro: Divisão por zero não permitida.");
        }

        scanner.close();
    }
}
