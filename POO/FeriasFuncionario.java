/**
 * Tarefa 9 - Programa de Cálculo de Período de Férias
 * Aluno: Rafael Novo da Rosa
 * Data: 2026
 * Descrição: Solicita data de início e término das férias via JOptionPane
 *            e exibe uma lista com o número do dia e a data para todo o período
 */

import javax.swing.JOptionPane;
import java.time.LocalDate;
import java.time.DayOfWeek;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

public class FeriasFuncionario {
    
    // Constantes
    private static final String TITULO = "Sistema de Férias - Rafael Novo da Rosa";
    private static final String NOME_FUNCIONARIO = "Rafael Novo da Rosa";
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final int DIAS_MAX_FERIAS = 30;
    private static final String REGEX_DATA = "Formato: dd/MM/aaaa\nExemplo: 01/12/2026";
    
    // Array com nomes dos dias da semana em português
    private static final String[] DIAS_SEMANA_PT = {
        "Segunda-feira", "Terça-feira", "Quarta-feira", "Quinta-feira",
        "Sexta-feira", "Sábado", "Domingo"
    };
    
    public static void main(String[] args) {
        
        // Cabeçalho no console
        exibirCabecalho();
        
        try {
            // Solicitar e validar datas
            LocalDate dataInicio = solicitarData("INÍCIO");
            if (dataInicio == null) {
                cancelarOperacao();
                return;
            }
            
            LocalDate dataFim = solicitarData("TÉRMINO");
            if (dataFim == null) {
                cancelarOperacao();
                return;
            }
            
            // Validar intervalo de datas
            if (dataInicio.isAfter(dataFim)) {
                exibirErroDataInvalida(dataInicio, dataFim);
                return;
            }
            
            // Calcular dias totais
            long diasTotais = ChronoUnit.DAYS.between(dataInicio, dataFim) + 1;
            
            // Validar limite de férias
            if (!validarLimiteFerias(diasTotais)) {
                cancelarOperacao();
                return;
            }
            
            // Gerar e exibir lista de férias
            exibirFerias(dataInicio, dataFim, diasTotais);
            
        } catch (java.time.format.DateTimeParseException e) {
            exibirErroFormatoData();
        } catch (Exception e) {
            exibirErroGenerico(e);
        }
    }
    
    /**
     * Exibe cabeçalho no console
     */
    private static void exibirCabecalho() {
        System.out.println("=== SISTEMA DE FÉRIAS ===");
        System.out.println("Aluno: " + NOME_FUNCIONARIO + "\n");
    }
    
    /**
     * Solicita uma data ao usuário via JOptionPane
     * @param tipoData "INÍCIO" ou "TÉRMINO"
     * @return LocalDate digitada ou null se cancelado
     */
    private static LocalDate solicitarData(String tipoData) {
        String input = JOptionPane.showInputDialog(null,
                "Digite a data de " + tipoData + " das férias:\n\n" + REGEX_DATA,
                TITULO,
                JOptionPane.QUESTION_MESSAGE);
        
        if (input == null) {
            return null;
        }
        
        return LocalDate.parse(input, FORMATTER);
    }
    
    /**
     * Exibe mensagem de cancelamento
     */
    private static void cancelarOperacao() {
        JOptionPane.showMessageDialog(null,
                "Operação cancelada pelo usuário.",
                TITULO,
                JOptionPane.WARNING_MESSAGE);
    }
    
    /**
     * Exibe erro quando data de início é posterior à data de término
     */
    private static void exibirErroDataInvalida(LocalDate dataInicio, LocalDate dataFim) {
        JOptionPane.showMessageDialog(null,
                "ERRO: A data de início não pode ser posterior à data de término!\n\n" +
                "Data de início: " + dataInicio.format(FORMATTER) + "\n" +
                "Data de término: " + dataFim.format(FORMATTER),
                TITULO,
                JOptionPane.ERROR_MESSAGE);
    }
    
    /**
     * Valida se o período de férias não ultrapassa o limite
     * @return true se válido, false caso contrário
     */
    private static boolean validarLimiteFerias(long diasTotais) {
        if (diasTotais <= DIAS_MAX_FERIAS) {
            return true;
        }
        
        int confirm = JOptionPane.showConfirmDialog(null,
                "Atenção: O período de férias tem " + diasTotais + " dias.\n" +
                "O período máximo recomendado é de " + DIAS_MAX_FERIAS + " dias.\n\n" +
                "Deseja continuar mesmo assim?",
                TITULO,
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);
        
        return confirm == JOptionPane.YES_OPTION;
    }
    
    /**
     * Exibe a lista completa de férias
     */
    private static void exibirFerias(LocalDate dataInicio, LocalDate dataFim, long diasTotais) {
        List<LocalDate> listaFerias = gerarListaFerias(dataInicio, dataFim);
        
        // Montar mensagem com a lista
        StringBuilder mensagem = new StringBuilder();
        mensagem.append("=== PERÍODO DE FÉRIAS ===\n\n");
        mensagem.append("Funcionário: ").append(NOME_FUNCIONARIO).append("\n");
        mensagem.append("Data de início: ").append(dataInicio.format(FORMATTER)).append("\n");
        mensagem.append("Data de término: ").append(dataFim.format(FORMATTER)).append("\n");
        mensagem.append("Total de dias: ").append(diasTotais).append(" dia(s)\n\n");
        mensagem.append("=== LISTA DE DIAS ===\n\n");
        
        // Adiciona cada dia da lista com numeração
        for (int i = 0; i < listaFerias.size(); i++) {
            int numeroDia = i + 1;
            LocalDate data = listaFerias.get(i);
            String dataFormatada = data.format(FORMATTER);
            String diaSemana = obterDiaSemana(data);
            
            mensagem.append(String.format("Dia %2d: %s (%s)\n", 
                    numeroDia, dataFormatada, diaSemana));
        }
        
        // Exibir no console
        System.out.println(mensagem.toString());
        
        // Exibir em janela gráfica
        JOptionPane.showMessageDialog(null,
                mensagem.toString(),
                "Lista de Férias - " + NOME_FUNCIONARIO,
                JOptionPane.INFORMATION_MESSAGE);
        
        // Exibir resumo
        String resumo = String.format(
                "✅ FÉRIAS REGISTRADAS COM SUCESSO!\n\n" +
                "📅 Período: %s a %s\n" +
                "📆 Total de dias: %d dia(s)\n\n" +
                "📋 A lista completa foi exibida na janela anterior\n" +
                "   e também está disponível no console.",
                dataInicio.format(FORMATTER),
                dataFim.format(FORMATTER),
                diasTotais
        );
        
        JOptionPane.showMessageDialog(null,
                resumo,
                "Confirmação - " + NOME_FUNCIONARIO,
                JOptionPane.INFORMATION_MESSAGE);
    }
    
    /**
     * Gera lista de datas para o período de férias
     */
    private static List<LocalDate> gerarListaFerias(LocalDate dataInicio, LocalDate dataFim) {
        List<LocalDate> lista = new ArrayList<>();
        LocalDate dataAtual = dataInicio;
        
        while (!dataAtual.isAfter(dataFim)) {
            lista.add(dataAtual);
            dataAtual = dataAtual.plusDays(1);
        }
        
        return lista;
    }
    
    /**
     * Exibe erro de formato de data inválido
     */
    private static void exibirErroFormatoData() {
        JOptionPane.showMessageDialog(null,
                "ERRO: Formato de data inválido!\n\n" +
                "Utilize o formato: " + REGEX_DATA,
                "Erro - " + NOME_FUNCIONARIO,
                JOptionPane.ERROR_MESSAGE);
    }
    
    /**
     * Exibe erro genérico
     */
    private static void exibirErroGenerico(Exception e) {
        JOptionPane.showMessageDialog(null,
                "ERRO INESPERADO!\n\n" +
                "Detalhes: " + e.getMessage(),
                "Erro - " + NOME_FUNCIONARIO,
                JOptionPane.ERROR_MESSAGE);
        
        System.err.println("Erro ao processar as datas:");
        e.printStackTrace();
    }
    
    /**
     * Obtém o nome do dia da semana em português
     * @param data Data a ser verificada
     * @return Nome do dia da semana em português
     */
    private static String obterDiaSemana(LocalDate data) {
        DayOfWeek dayOfWeek = data.getDayOfWeek();
        // getValue() retorna 1-7 (segunda a domingo)
        return DIAS_SEMANA_PT[dayOfWeek.getValue() - 1];
    }
}