/**
 * Atividade Aula7 - Classe Fabricante
 * Aluno: Rafael Novo da Rosa
 * Data: 2026
 * Descrição: Classe que representa um fabricante de produtos
 */

public class Fabricante {
    
    // Atributos
    private String nome;
    
    // Construtor vazio
    public Fabricante() {
        this.nome = "";
    }
    
    // Construtor completo
    public Fabricante(String nome) {
        this.nome = nome;
    }
    
    // Métodos getters e setters
    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    // Método toString para exibir informações
    @Override
    public String toString() {
        return nome;
    }
}