/**
 * Atividade A03ex03 - Calcula tijolos e classifica a parede (alta/média/baixa)
 * Aluno: Rafael Novo da Rosa
 * Data: 2026
 * Descrição: Usa JOptionPane, calcula tijolos e classifica a altura da parede:
 *            - Alta: acima de 3,5m
 *            - Média: entre 3m e 3,5m (inclusive)
 *            - Baixa: abaixo de 3m
 */

import javax.swing.JOptionPane;

public class A03ex03 {
    public static void main(String[] args) {
        // Constante: 20 tijolos por metro quadrado
        final int TIJOLOS_POR_M2 = 20;
        
        // Título da janela com o nome do aluno
        String titulo = "Rafael Novo da Rosa - Cálculo de Tijolos com Classificação";
        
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
        
        // Classificação da parede
        String classificacao;
        
        if (altura > 3.5) {
            classificacao = "ALTA (acima de 3,5m)";
        } else if (altura >= 3.0) {
            classificacao = "MÉDIA (entre 3m e 3,5m)";
        } else {
            classificacao = "BAIXA (abaixo de 3m)";
        }
        
        // Montagem da mensagem de resultado
        String resultado = String.format(
                "=== RESULTADO ===\n\n" +
                "Aluno: Rafael Novo da Rosa\n" +
                "Largura: %.2f m\n" +
                "Altura: %.2f m\n" +
                "Área: %.2f m²\n" +
                "Tijolos necessários: %d\n\n" +
                "Classificação da parede: %s\n" +
                "(Padrão de referência: 3,0m a 3,5m)",
                largura, altura, area, quantidadeTijolos, classificacao);
        
        // Exibição do resultado
        JOptionPane.showMessageDialog(null, resultado, titulo, JOptionPane.INFORMATION_MESSAGE);
    }
}