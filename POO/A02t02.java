/**
 * Atividade A02t02 - Programa com nome, nota1 e nota2, mostrando a média
 * Aluno: Rafael Novo da Rosa
 * Data: 2026
 * Descrição: Calcula e exibe a média aritmética de duas notas
 */

public class A02t02 {
    public static void main(String[] args) {
        // Declaração das variáveis
        String nome = "Rafael Novo da Rosa";
        double nota1 = 8.5;
        double nota2 = 9.0;
        
        // Cálculo da média
        double media = (nota1 + nota2) / 2;
        
        // Exibição dos resultados
        System.out.println("=== Resultado do Aluno ===");
        System.out.println("Nome: " + nome);
        System.out.println("Nota 1: " + nota1);
        System.out.println("Nota 2: " + nota2);
        System.out.printf("Média: %.2f\n", media);
    }
}