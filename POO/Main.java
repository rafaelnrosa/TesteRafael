/**
 * Atividade Aula7 - Classe Principal (Main)
 * Aluno: Rafael Novo da Rosa
 * Data: 2026
 * Descrição: Instancia os fabricantes (Logitech, Dell, Samsung) e produtos (HD, Mouse, Teclado)
 *            e exibe as informações do objeto HD (nome, modelo e nome do fabricante)
 */

public class Main {
    public static void main(String[] args) {
        
        System.out.println("=== ATIVIDADE AULA7 - POO ===");
        System.out.println("Aluno: Rafael Novo da Rosa\n");
        
        // ========== INSTANCIANDO OS FABRICANTES ==========
        System.out.println("--- Criando Fabricantes ---");
        
        Fabricante logitech = new Fabricante();
        logitech.setNome("Logitech");
        
        Fabricante dell = new Fabricante("Dell");
        
        Fabricante samsung = new Fabricante("Samsung");
        
        // Exibindo os fabricantes criados
        System.out.println("Fabricante 1: " + logitech.getNome());
        System.out.println("Fabricante 2: " + dell.getNome());
        System.out.println("Fabricante 3: " + samsung.getNome());
        
        System.out.println("\n--- Criando Produtos ---");
        
        // ========== INSTANCIANDO OS PRODUTOS ==========
        
        // Produto HD (fabricante Samsung)
        Produto hd = new Produto();
        hd.setNome("HD Externo");
        hd.setModelo("1TB USB 3.0");
        hd.setFabricante(samsung);
        
        // Produto Mouse (fabricante Logitech) - usando construtor completo
        Produto mouse = new Produto("Mouse Gamer", "MX Master 3", logitech);
        
        // Produto Teclado (fabricante Dell) - usando construtor completo
        Produto teclado = new Produto("Teclado", "KB216", dell);
        
        // Exibindo os produtos criados
        System.out.println("Produto 1: " + mouse.getNome() + " - " + mouse.getModelo() + " - " + mouse.getFabricante().getNome());
        System.out.println("Produto 2: " + teclado.getNome() + " - " + teclado.getModelo() + " - " + teclado.getFabricante().getNome());
        
        System.out.println("\n" + "=".repeat(50));
        
        // ========== MOSTRANDO INFORMAÇÕES DO OBJETO HD ==========
        System.out.println("\n--- Informações solicitadas (a partir do objeto HD) ---");
        System.out.println("Objeto: HD");
        System.out.println("Nome: " + hd.getNome());
        System.out.println("Modelo: " + hd.getModelo());
        System.out.println("Fabricante: " + hd.getFabricante().getNome());
        
        System.out.println("\n" + "=".repeat(50));
        
        // ========== USANDO O MÉTODO exibirInformacoes da classe Produto ==========
        System.out.println("\n--- Usando o método exibirInformacoes() ---");
        hd.exibirInformacoes();
        
        System.out.println("\n--- Fim da execução ---");
    }
}