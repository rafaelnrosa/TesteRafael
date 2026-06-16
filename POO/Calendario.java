/**
 * Atividade A06ex06 - Classe Calendario com métodos dos exercícios 4 e 5
 * Aluno: Rafael Novo da Rosa
 * Data: 2026
 * Descrição: Classe que incorpora os métodos de nome do dia com sobrecarga
 */

import javax.swing.JOptionPane;

public class Calendario {
    
    // Atributo para armazenar o nome do aluno (título das janelas)
    private static final String TITULO = "Calendário - Rafael Novo da Rosa";
    
    /**
     * Método que retorna o nome do dia baseado no número (1 a 7)
     * @param dia Número do dia (1 a 7)
     * @return Nome do dia correspondente
     */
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
    
    /**
     * Sobrecarga: exibe o nome do dia conforme o tipo de mensagem
     * @param dia Número do dia (1 a 7)
     * @param tipoMensagem 1 para texto (console), 2 para gráfico (JOptionPane)
     */
    public static void obterNomeDia(int dia, int tipoMensagem) {
        String nomeDia = obterNomeDia(dia);
        String mensagem = "Dia da semana: " + nomeDia;
        
        if (tipoMensagem == 1) {
            // Exibe no console
            System.out.println(mensagem);
        } else if (tipoMensagem == 2) {
            // Exibe em janela gráfica
            JOptionPane.showMessageDialog(null, mensagem, TITULO, JOptionPane.INFORMATION_MESSAGE);
        } else {
            System.out.println("Tipo de mensagem inválido! Use 1 (texto) ou 2 (gráfico).");
        }
    }
    
    /**
     * Método adicional para validar se o dia é útil (segunda a sexta)
     * @param dia Número do dia (1 a 7)
     * @return true se for dia útil, false caso contrário
     */
    public static boolean isDiaUtil(int dia) {
        return (dia >= 2 && dia <= 6);
    }
    
    /**
     * Método adicional que retorna o final de semana (sábado/domingo)
     * @param dia Número do dia (1 a 7)
     * @return true se for final de semana, false caso contrário
     */
    public static boolean isFimDeSemana(int dia) {
        return (dia == 1 || dia == 7);
    }
    
    // ========== MÉTODO MAIN PARA TESTE DA CLASSE ==========
    public static void main(String[] args) {
        System.out.println("=== CLASSE CALENDARIO ===");
        System.out.println("Aluno: Rafael Novo da Rosa\n");
        
        // Teste dos métodos
        System.out.println("--- Teste 1: obterNomeDia (retorno String) ---");
        for (int i = 1; i <= 7; i++) {
            System.out.println("Dia " + i + ": " + obterNomeDia(i));
        }
        
        System.out.println("\n--- Teste 2: obterNomeDia com tipo de mensagem (console) ---");
        obterNomeDia(3, 1); // Terça-feira no console
        
        System.out.println("\n--- Teste 3: obterNomeDia com tipo de mensagem (gráfico) ---");
        obterNomeDia(5, 2); // Quinta-feira em janela gráfica
        
        System.out.println("\n--- Teste 4: isDiaUtil e isFimDeSemana ---");
        System.out.println("Dia 2 (Segunda): é dia útil? " + isDiaUtil(2));
        System.out.println("Dia 2 (Segunda): é fim de semana? " + isFimDeSemana(2));
        System.out.println("Dia 1 (Domingo): é dia útil? " + isDiaUtil(1));
        System.out.println("Dia 1 (Domingo): é fim de semana? " + isFimDeSemana(1));
        
        System.out.println("\n--- Fim dos testes da classe Calendario ---");
    }
}