

/**
 * Atividade A04ex03 - Remove vogais de um texto
 * Aluno: Rafael Novo da Rosa
 * Data: 2026
 * Descrição: Solicita um texto e retorna o mesmo texto sem as vogais
 *            Exemplo: "Aprendendo Java" → "prndnd Jv"
 */

import java.util.Scanner;

public class A04ex03 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== REMOVER VOGAIS ===");
        System.out.print("Digite um texto: ");
        String texto = scanner.nextLine();
        
        // Remove todas as vogais (maiúsculas e minúsculas)
        String textoSemVogais = texto.replaceAll("[AEIOUaeiou]", "");
        
        System.out.println("\n=== RESULTADO ===");
        System.out.println("Aluno: Rafael Novo da Rosa");
        System.out.println("Texto original: " + texto);
        System.out.println("Texto sem vogais: " + textoSemVogais);
        
        scanner.close();
    }
}