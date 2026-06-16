/**
 * Atividade A02t03 - Programa que recebe dois valores via args[] e calcula:
 * - Resto da divisão
 * - Produto (multiplicação)
 * - Média aritmética
 * Aluno: Rafael Novo da Rosa
 * Data: 2026
 * 
 * Como executar:
 * java A02t03 10 3
 * Saída esperada para 10 e 3: Resto=1, Produto=30, Média=6.5
 */

public class A02t03 {
    public static void main(String[] args) {
        // Verificação se os argumentos foram passados
        if (args.length < 2) {
            System.out.println("Erro: informe dois valores como argumentos.");
            System.out.println("Exemplo: java A02t03 10 3");
            return;
        }
        
        // Conversão dos argumentos (String -> double)
        double valor1 = Double.parseDouble(args[0]);
        double valor2 = Double.parseDouble(args[1]);
        
        // Cálculos
        double resto = valor1 % valor2;
        double produto = valor1 * valor2;
        double media = (valor1 + valor2) / 2;
        
        // Exibição dos resultados
        System.out.println("=== Operações Matemáticas ===");
        System.out.println("Valor 1: " + valor1);
        System.out.println("Valor 2: " + valor2);
        System.out.printf("Resto da divisão (%.0f %% %.0f): %.0f\n", valor1, valor2, resto);
        System.out.printf("Produto (%.0f x %.0f): %.0f\n", valor1, valor2, produto);
        System.out.printf("Média aritmética: %.2f\n", media);
    }
}