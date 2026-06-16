

/**
 * Atividade A04ex02 - Calculadora com operações
 * Aluno: Rafael Novo da Rosa
 * Data: 2026
 * Descrição: Solicita operação (soma, subtração, multiplicação, divisão, resto, potência)
 *            e dois valores, retorna o resultado formatado com DecimalFormat
 */

import java.util.Scanner;
import java.text.DecimalFormat;

public class A04ex02 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("#,##0.00");
        
        System.out.println("=== CALCULADORA ===");
        System.out.println("Operações disponíveis:");
        System.out.println("1 - Soma (+)");
        System.out.println("2 - Subtração (-)");
        System.out.println("3 - Multiplicação (*)");
        System.out.println("4 - Divisão (/)");
        System.out.println("5 - Resto da divisão (%)");
        System.out.println("6 - Potência (^)");
        
        System.out.print("\nEscolha a operação (1 a 6): ");
        int opcao = scanner.nextInt();
        
        System.out.print("Digite o primeiro valor: ");
        double valor1 = scanner.nextDouble();
        
        System.out.print("Digite o segundo valor: ");
        double valor2 = scanner.nextDouble();
        
        double resultado = 0;
        String operacao = "";
        boolean operacaoValida = true;
        
        switch (opcao) {
            case 1:
                resultado = valor1 + valor2;
                operacao = "+";
                break;
            case 2:
                resultado = valor1 - valor2;
                operacao = "-";
                break;
            case 3:
                resultado = valor1 * valor2;
                operacao = "*";
                break;
            case 4:
                if (valor2 != 0) {
                    resultado = valor1 / valor2;
                    operacao = "/";
                } else {
                    System.out.println("Erro: Divisão por zero!");
                    operacaoValida = false;
                }
                break;
            case 5:
                resultado = valor1 % valor2;
                operacao = "%";
                break;
            case 6:
                resultado = Math.pow(valor1, valor2);
                operacao = "^";
                break;
            default:
                System.out.println("Opção inválida!");
                operacaoValida = false;
        }
        
        if (operacaoValida) {
            System.out.println("\n=== RESULTADO ===");
            System.out.println("Aluno: Rafael Novo da Rosa");
            System.out.printf("%.2f %s %.2f = ", valor1, operacao, valor2);
            System.out.println(df.format(resultado));
        }
        
        scanner.close();
    }
}