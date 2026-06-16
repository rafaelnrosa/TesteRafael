/**
 * Atividade A05ex02 - Matriz 8x8 com incremento em pares e decremento em ímpares
 * Aluno: Rafael Novo da Rosa
 * Data: 2026
 * Descrição: Cria uma matriz 8x8, exibe a matriz original, solicita um valor ao usuário,
 *            incrementa as posições pares (i e j pares) com o valor informado,
 *            e decrementa as posições ímpares (caso contrário) com o mesmo valor
 */

import java.util.Scanner;

public class A05ex02 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Tamanho da matriz
        final int LINHAS = 8;
        final int COLUNAS = 8;
        
        // Declaração da matriz
        int[][] matriz = new int[LINHAS][COLUNAS];
        
        // Preenchendo a matriz com valores aleatórios (1 a 50) para demonstração
        System.out.println("=== MATRIZ ORIGINAL (8x8) ===");
        for (int i = 0; i < LINHAS; i++) {
            for (int j = 0; j < COLUNAS; j++) {
                matriz[i][j] = (int) (Math.random() * 50) + 1;
                System.out.printf("%4d", matriz[i][j]);
            }
            System.out.println();
        }
        
        // Solicita o valor ao usuário
        System.out.print("\nDigite um valor inteiro para incrementar pares e decrementar ímpares: ");
        int valor = scanner.nextInt();
        
        // Aplica as operações:
        // - Posições pares (i par E j par): incrementa (+= valor)
        // - Posições ímpares (demais casos): decrementa (-= valor)
        int paresModificadas = 0;
        int imparesModificadas = 0;
        
        for (int i = 0; i < LINHAS; i++) {
            for (int j = 0; j < COLUNAS; j++) {
                if (i % 2 == 0 && j % 2 == 0) {
                    matriz[i][j] += valor;  // Incrementa posições pares
                    paresModificadas++;
                } else {
                    matriz[i][j] -= valor;  // Decrementa posições ímpares
                    imparesModificadas++;
                }
            }
        }
        
        // Exibe a matriz modificada
        System.out.println("\n=== MATRIZ MODIFICADA ===");
        System.out.println("Posições pares (linha par E coluna par): +" + valor);
        System.out.println("Posições ímpares (demais): -" + valor);
        System.out.println();
        
        for (int i = 0; i < LINHAS; i++) {
            for (int j = 0; j < COLUNAS; j++) {
                // Formatação para destacar as posições
                if (i % 2 == 0 && j % 2 == 0) {
                    System.out.printf("[%3d]", matriz[i][j]);  // Pares com colchetes
                } else {
                    System.out.printf(" %3d ", matriz[i][j]);  // Ímpares sem destaque
                }
            }
            System.out.println();
        }
        
        // Exibe resumo das operações
        System.out.println("\n=== RESUMO ===");
        System.out.println("Aluno: Rafael Novo da Rosa");
        System.out.println("Valor utilizado: " + valor);
        System.out.println("Posições incrementadas (pares): " + paresModificadas);
        System.out.println("Posições decrementadas (ímpares): " + imparesModificadas);
        
        scanner.close();
    }
}