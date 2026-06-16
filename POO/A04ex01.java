

/**
 * Atividade A04ex01 - Contador progressivo
 * Aluno: Rafael Novo da Rosa
 * Data: 2026
 * Descrição: Solicita valor inicial e valor final e mostra um contador progressivo
 */

import java.util.Scanner;

public class A04ex01 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== CONTADOR PROGRESSIVO ===");
        System.out.print("Digite o valor inicial: ");
        int inicio = scanner.nextInt();
        
        System.out.print("Digite o valor final: ");
        int fim = scanner.nextInt();
        
        System.out.println("\nContando...");
        
        // Verifica se o valor inicial é menor que o final
        if (inicio <= fim) {
            for (int i = inicio; i <= fim; i++) {
                System.out.print(i);
                if (i < fim) {
                    System.out.print(" → ");
                }
            }
        } else {
            System.out.println("Erro: O valor inicial deve ser menor que o valor final.");
        }
        
        System.out.println("\n\nFim do contador!");
        scanner.close();
    }
}