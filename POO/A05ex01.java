/**
 * Atividade A05ex01 - Matriz 8x8 com substituição de posições pares
 * Aluno: Rafael Novo da Rosa
 * Data: 2026
 * Descrição: Cria uma matriz 8x8, exibe a matriz original, solicita um valor ao usuário
 *            e substitui todas as posições pares (índices i e j pares) pelo valor informado
 */

import java.util.Scanner;

public class A05ex01 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Tamanho da matriz
        final int LINHAS = 8;
        final int COLUNAS = 8;
        
        // Declaração da matriz
        int[][] matriz = new int[LINHAS][COLUNAS];
        
        // Preenchendo a matriz com valores aleatórios (1 a 99) para demonstração
        System.out.println("=== MATRIZ ORIGINAL (8x8) ===");
        for (int i = 0; i < LINHAS; i++) {
            for (int j = 0; j < COLUNAS; j++) {
                matriz[i][j] = (int) (Math.random() * 99) + 1;
                System.out.printf("%4d", matriz[i][j]);
            }
            System.out.println();
        }
        
        // Solicita o valor ao usuário
        System.out.print("\nDigite um valor inteiro para substituir as posições pares: ");
        int valor = scanner.nextInt();
        
        // Substitui as posições pares (i par e j par)
        for (int i = 0; i < LINHAS; i++) {
            for (int j = 0; j < COLUNAS; j++) {
                if (i % 2 == 0 && j % 2 == 0) {
                    matriz[i][j] = valor;
                }
            }
        }
        
        // Exibe a matriz modificada
        System.out.println("\n=== MATRIZ MODIFICADA ===");
        System.out.println("Posições onde (linha par E coluna par) foram substituídas por " + valor);
        System.out.println();
        
        for (int i = 0; i < LINHAS; i++) {
            for (int j = 0; j < COLUNAS; j++) {
                // Destaca as posições substituídas
                if (i % 2 == 0 && j % 2 == 0) {
                    System.out.printf("[%2d]", matriz[i][j]);
                } else {
                    System.out.printf(" %2d ", matriz[i][j]);
                }
            }
            System.out.println();
        }
        
        scanner.close();
    }
}