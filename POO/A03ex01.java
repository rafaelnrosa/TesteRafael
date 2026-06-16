/**
 * Atividade A03ex01 - Calcula quantidade de tijolos para uma parede
 * Aluno: Rafael Novo da Rosa
 * Data: 2026
 * Descrição: Usa Scanner para ler largura e altura, calcula área e quantidade de tijolos
 *            (20 tijolos por metro quadrado)
 */

import java.util.Scanner;

public class A03ex01 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Constante: 20 tijolos por metro quadrado
        final int TIJOLOS_POR_M2 = 20;
        
        // Entrada de dados
        System.out.println("=== Cálculo de Tijolos para Parede ===");
        System.out.print("Digite a largura da parede (em metros): ");
        double largura = scanner.nextDouble();
        
        System.out.print("Digite a altura da parede (em metros): ");
        double altura = scanner.nextDouble();
        
        // Cálculo da área e quantidade de tijolos
        double area = largura * altura;
        int quantidadeTijolos = (int) (area * TIJOLOS_POR_M2);
        
        // Exibição do resultado
        System.out.printf("\nÁrea da parede: %.2f m²\n", area);
        System.out.println("Quantidade de tijolos necessários: " + quantidadeTijolos);
        
        scanner.close();
    }
}