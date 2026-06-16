/**
 * Atividade A06ex05 - Sobrecarga dos métodos com tipo de mensagem (1=texto, 2=gráfica)
 * Aluno: Rafael Novo da Rosa
 * Data: 2026
 * Descrição: Sobrecarga dos métodos dos exercícios anteriores para receber também
 *            o tipo da mensagem (1 para texto, 2 para gráfico)
 */

import javax.swing.JOptionPane;

public class A06ex05 {
    
    // ========== EXERCÍCIO 1 - Sobrecarga ==========
    public static String obterNomePorCodigo(int codigo) {
        switch (codigo) {
            case 1: return "Rafael Novo da Rosa";
            case 2: return "João Paulo Lemos Escola";
            case 3: return "Maria Silva";
            case 4: return "José Santos";
            default: return "Código não cadastrado";
        }
    }
    
    // Sobrecarga: com tipo de mensagem
    public static void obterNomePorCodigo(int codigo, int tipoMensagem) {
        String nome = obterNomePorCodigo(codigo);
        exibirMensagem("Nome encontrado: " + nome, tipoMensagem);
    }
    
    // ========== EXERCÍCIO 2 - Sobrecarga ==========
    public static void mostrarMaior(double a, double b) {
        exibirMensagemNoTerminal(a, b);
    }
    
    // Sobrecarga: com tipo de mensagem
    public static void mostrarMaior(double a, double b, int tipoMensagem) {
        String resultado;
        if (a > b) {
            resultado = "O maior número é: " + a;
        } else if (b > a) {
            resultado = "O maior número é: " + b;
        } else {
            resultado = "Os dois números são iguais: " + a;
        }
        exibirMensagem(resultado, tipoMensagem);
    }
    
    // ========== EXERCÍCIO 3 - Sobrecarga ==========
    public static void imprimir(String mensagem) {
        imprimir(mensagem, 2); // Por padrão, gráfico
    }
    
    // Sobrecarga: com tipo de mensagem
    public static void imprimir(String mensagem, int tipoMensagem) {
        exibirMensagem(mensagem, tipoMensagem);
    }
    
    // ========== EXERCÍCIO 4 e 5 - Sobrecarga ==========
    public static String obterNomeDia(int dia) {
        switch (dia) {
            case 1: return "Domingo";
            case 2: return "Segunda-feira";
            case 3: return "Terça-feira";
            case 4: return "Quarta-feira";
            case 5: return "Quinta-feira";
            case 6: return "Sexta-feira";
            case 7: return "Sábado";
            default: return "Dia inválido! Digite um valor entre 1 e 7.";
        }
    }
    
    // Sobrecarga: com tipo de mensagem
    public static void obterNomeDia(int dia, int tipoMensagem) {
        String nomeDia = obterNomeDia(dia);
        exibirMensagem("Dia da semana: " + nomeDia, tipoMensagem);
    }
    
    // ========== MÉTODOS AUXILIARES ==========
    private static void exibirMensagem(String mensagem, int tipo) {
        if (tipo == 1) {
            // Mensagem em texto (console)
            System.out.println(mensagem);
        } else {
            // Mensagem gráfica (JOptionPane)
            JOptionPane.showMessageDialog(null, 
                    mensagem,
                    "Mensagem - Rafael Novo da Rosa",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private static void exibirMensagemNoTerminal(double a, double b) {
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
    
    // ========== MAIN PARA TESTES ==========
    public static void main(String[] args) {
        System.out.println("=== EXERCÍCIO 5 - Teste de Sobrecarga ===");
        System.out.println("Aluno: Rafael Novo da Rosa\n");
        
        // Teste 1 - obterNomePorCodigo
        System.out.println("--- Teste 1: obterNomePorCodigo (texto) ---");
        obterNomePorCodigo(1, 1);
        
        System.out.println("\n--- Teste 2: obterNomePorCodigo (gráfico) ---");
        obterNomePorCodigo(2, 2);
        
        // Teste 2 - mostrarMaior
        System.out.println("\n--- Teste 3: mostrarMaior (texto) ---");
        mostrarMaior(10, 5, 1);
        
        // Teste 3 - imprimir
        System.out.println("\n--- Teste 4: imprimir (gráfico) ---");
        imprimir("Mensagem gráfica via método imprimir!");
        
        // Teste 4 - obterNomeDia
        System.out.println("\n--- Teste 5: obterNomeDia (texto) ---");
        obterNomeDia(3, 1);
        
        System.out.println("\n--- Fim dos testes ---");
    }
}
