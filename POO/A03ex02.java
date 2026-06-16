/**
 * Atividade A03ex02 - Calcula quantidade de tijolos para uma parede com JOptionPane
 * Aluno: Rafael Novo da Rosa
 * Data: 2026
 * Descrição: Usa JOptionPane para entrada e saída de dados
 *            Nome do aluno aparece como título da janela
 */

import javax.swing.JOptionPane;

public class A03ex02 {
    public static void main(String[] args) {
        // Constante: 20 tijolos por metro quadrado
        final int TIJOLOS_POR_M2 = 20;
        
        // Título da janela com o nome do aluno
        String titulo = "Rafael Novo da Rosa - Cálculo de Tijolos";
        
        // Entrada da largura
        String larguraStr = JOptionPane.showInputDialog(null, 
                "Digite a largura da parede (em metros):", 
                titulo, 
                JOptionPane.QUESTION_MESSAGE);
        double largura = Double.parseDouble(larguraStr);
        
        // Entrada da altura
        String alturaStr = JOptionPane.showInputDialog(null, 
                "Digite a altura da parede (em metros):", 
                titulo, 
                JOptionPane.QUESTION_MESSAGE);
        double altura = Double.parseDouble(alturaStr);
        
        // Cálculo da área e quantidade de tijolos
        double area = largura * altura;
        int quantidadeTijolos = (int) (area * TIJOLOS_POR_M2);
        
        // Montagem da mensagem de resultado
        String resultado = String.format(
                "=== RESULTADO ===\n" +
                "Nome: Rafael Novo da Rosa\n" +
                "Largura: %.2f m\n" +
                "Altura: %.2f m\n" +
                "Área: %.2f m²\n" +
                "Tijolos necessários: %d",
                largura, altura, area, quantidadeTijolos);
        
        // Exibição do resultado
        JOptionPane.showMessageDialog(null, resultado, titulo, JOptionPane.INFORMATION_MESSAGE);
    }
}