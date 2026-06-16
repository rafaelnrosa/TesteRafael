/**
 * Atividade A06ex02 - Método que recebe dois números e mostra o maior deles
 * Aluno: Rafael Novo da Rosa
 * Data: 2026
 * Descrição: Método que compara dois números e exibe o maior
 */

import java.util.Scanner;

public class A06ex02 {
    
    // Método que mostra o maior de dois números
    public static void mostrarMaior(double a, double b) {
        System.out.println("=== RESULTADO ===");
        System.out.println("Primeiro número: " + a);
        System.out.println("Segundo número: " + b);
        
        if (a > b) {
            System.out.println("O maior número é: " + a);
        } else if (b > a) {
            System.out.println("O maior número é: " + b);
        } else {
            System.out.println("Os dois números são iguais: " + a);
        }
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== EXERCÍCIO 2 - Maior de dois números ===");
        System.out.println("Aluno: Rafael Novo da Rosa\n");
        
        System.out.print("Digite o primeiro número: ");
        double num1 = scanner.nextDouble();
        
        System.out.print("Digite o segundo número: ");
        double num2 = scanner.nextDouble();
        
        mostrarMaior(num1, num2);
        
        scanner.close();
    }
}