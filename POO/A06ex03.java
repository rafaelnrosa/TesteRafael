/**
 * Atividade A06ex03 - Método 'imprimir' que mostra mensagem gráfica
 * Aluno: Rafael Novo da Rosa
 * Data: 2026
 * Descrição: Método que recebe um texto e exibe em janela gráfica (JOptionPane)
 */

import javax.swing.JOptionPane;

public class A06ex03 {
    
    // Método que exibe mensagem gráfica
    public static void imprimir(String mensagem) {
        JOptionPane.showMessageDialog(null, 
                mensagem,
                "Mensagem - Rafael Novo da Rosa",
                JOptionPane.INFORMATION_MESSAGE);
    }
    
    public static void main(String[] args) {
        System.out.println("=== EXERCÍCIO 3 - Mensagem Gráfica ===");
        System.out.println("Aluno: Rafael Novo da Rosa\n");
        
        String texto = JOptionPane.showInputDialog(null,
                "Digite a mensagem que deseja exibir:",
                "Entrada de Texto - Rafael Novo da Rosa",
                JOptionPane.QUESTION_MESSAGE);
        
        if (texto != null && !texto.isEmpty()) {
            imprimir(texto);
        }
        
        // Teste adicional
        System.out.println("Testando com mensagem padrão...");
        imprimir("Olá! Esta é uma mensagem gráfica gerada pelo método 'imprimir'.");
    }
}