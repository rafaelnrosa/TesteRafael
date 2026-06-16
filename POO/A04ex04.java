

//package POO2;

/**
 * Atividade A04ex04 - Chatbot com respostas inteligentes
 * Aluno: Rafael Novo da Rosa
 * Data: 2026
 * Descrição: 3 perguntas respondidas pelo usuário. O sistema responde com base
 *            em um dicionário interno (3 palavras por pergunta).
 *            Se a resposta contiver alguma palavra do dicionário, responde positivamente;
 *            caso contrário, responde "Disso eu não gosto muito!"
 */

import java.util.Scanner;

public class A04ex04 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== CHATBOT - Conhecendo você ===");
        System.out.println("Olá! Eu sou um assistente virtual. Vamos conversar um pouco?\n");
        
        // PERGUNTA 1 - Prato preferido
        System.out.println("1. Qual é o seu prato preferido?");
        String prato = scanner.nextLine().toLowerCase();
        
        String[] dicionarioPrato = {"lasanha", "pizza", "churrasco"};
        if (contemPalavra(prato, dicionarioPrato)) {
            System.out.println("→ Eu adoro " + extrairPalavra(prato, dicionarioPrato) + "! É uma excelente escolha!\n");
        } else {
            System.out.println("→ Disso eu não gosto muito! Mas respeito seu gosto.\n");
        }
        
        // PERGUNTA 2 - Hobby favorito
        System.out.println("2. Qual é o seu hobby favorito?");
        String hobby = scanner.nextLine().toLowerCase();
        
        String[] dicionarioHobby = {"futebol", "leitura", "musica"};
        if (contemPalavra(hobby, dicionarioHobby)) {
            System.out.println("→ Que legal! Eu também gosto de " + extrairPalavra(hobby, dicionarioHobby) + "! É muito divertido.\n");
        } else {
            System.out.println("→ Disso eu não gosto muito! Mas cada um tem seu jeito de se divertir.\n");
        }
        
        // PERGUNTA 3 - Lugar preferido para viajar
        System.out.println("3. Qual é o seu lugar preferido para viajar?");
        String lugar = scanner.nextLine().toLowerCase();
        
        String[] dicionarioLugar = {"praia", "montanha", "cidade"};
        if (contemPalavra(lugar, dicionarioLugar)) {
            System.out.println("→ Que incrível! " + capitalizar(extrairPalavra(lugar, dicionarioLugar)) + " é um destino maravilhoso! Eu adoro!\n");
        } else {
            System.out.println("→ Disso eu não gosto muito! Mas quem sabe um dia eu descubra o encanto desse lugar.\n");
        }
        
        System.out.println("=== FIM DA CONVERSA ===");
        System.out.println("Aluno: Rafael Novo da Rosa");
        System.out.println("Obrigado por conversar comigo!");
        
        scanner.close();
    }
    
    // Método que verifica se a resposta contém alguma palavra do dicionário
    private static boolean contemPalavra(String resposta, String[] dicionario) {
        for (String palavra : dicionario) {
            if (resposta.contains(palavra)) {
                return true;
            }
        }
        return false;
    }
    
    // Método que retorna a palavra encontrada do dicionário
    private static String extrairPalavra(String resposta, String[] dicionario) {
        for (String palavra : dicionario) {
            if (resposta.contains(palavra)) {
                return palavra;
            }
        }
        return "";
    }
    
    // Método para capitalizar a primeira letra
    private static String capitalizar(String texto) {
        if (texto == null || texto.isEmpty()) {
            return texto;
        }
        return texto.substring(0, 1).toUpperCase() + texto.substring(1);
    }
}