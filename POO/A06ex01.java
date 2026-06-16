/**
 * Atividade A06ex01 - Método que retorna nome do indivíduo de acordo com código inteiro
 * Aluno: Rafael Novo da Rosa
 * Data: 2026
 * Descrição: Método que recebe um código inteiro e retorna o nome correspondente
 */

import javax.swing.JOptionPane;

public class A06ex01 {
    
    // Método que retorna o nome baseado no código
    public static String obterNomePorCodigo(int codigo) {
        switch (codigo) {
            case 1:
                return "Rafael Novo da Rosa";
            case 2:
                return "João Paulo Lemos Escola";
            case 3:
                return "Maria Silva";
            case 4:
                return "José Santos";
            default:
                return "Código não cadastrado";
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== EXERCÍCIO 1 - Nome por Código ===");
        System.out.println("Aluno: Rafael Novo da Rosa\n");
        
        // Testando o método
        int[] codigos = {1, 2, 3, 4, 5};
        
        for (int codigo : codigos) {
            System.out.println("Código " + codigo + " → " + obterNomePorCodigo(codigo));
        }
        
        // Versão com JOptionPane
        String input = JOptionPane.showInputDialog(null, 
                "Digite um código (1 a 4):\n1 - Rafael\n2 - João\n3 - Maria\n4 - José",
                "Buscar Nome - Rafael Novo da Rosa",
                JOptionPane.QUESTION_MESSAGE);
        
        if (input != null) {
            int codigo = Integer.parseInt(input);
            JOptionPane.showMessageDialog(null, 
                    "Nome: " + obterNomePorCodigo(codigo),
                    "Resultado - Rafael Novo da Rosa",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }
}