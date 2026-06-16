/**
 * Atividade A06ex04 - Método que retorna nome do dia da semana
 * Aluno: Rafael Novo da Rosa
 * Data: 2026
 * Descrição: Método que recebe inteiro (1 a 7) e retorna o nome do dia correspondente
 */

import java.util.Scanner;

public class A06ex04 {
    
    // Método que retorna o nome do dia baseado no número
    public static String obterNomeDia(int dia) {
        switch (dia) {
            case 1:
                return "Domingo";
            case 2:
                return "Segunda-feira";
            case 3:
                return "Terça-feira";
            case 4:
                return "Quarta-feira";
            case 5:
                return "Quinta-feira";
            case 6:
                return "Sexta-feira";
            case 7:
                return "Sábado";
            default:
                return "Dia inválido! Digite um valor entre 1 e 7.";
        }
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== EXERCÍCIO 4 - Nome do Dia da Semana ===");
        System.out.println("Aluno: Rafael Novo da Rosa\n");
        
        System.out.print("Digite um número (1 a 7) para saber o dia da semana: ");
        int dia = scanner.nextInt();
        
        System.out.println("\nResultado: " + obterNomeDia(dia));
        
        scanner.close();
    }
}