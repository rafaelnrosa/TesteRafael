/**
 * Atividade Aula7 - Classe Produto
 * Aluno: Rafael Novo da Rosa
 * Data: 2026
 * Descrição: Classe que representa um produto com nome, modelo e fabricante
 */

public class Produto {
    
    // Atributos
    private String nome;
    private String modelo;
    private Fabricante fabricante;
    
    // Construtor vazio
    public Produto() {
        this.nome = "";
        this.modelo = "";
        this.fabricante = null;
    }
    
    // Construtor completo
    public Produto(String nome, String modelo, Fabricante fabricante) {
        this.nome = nome;
        this.modelo = modelo;
        this.fabricante = fabricante;
    }
    
    // Métodos getters e setters
    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public String getModelo() {
        return modelo;
    }
    
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    
    public Fabricante getFabricante() {
        return fabricante;
    }
    
    public void setFabricante(Fabricante fabricante) {
        this.fabricante = fabricante;
    }
    
    // Método para exibir as informações completas do produto
    public void exibirInformacoes() {
        System.out.println("=== INFORMAÇÕES DO PRODUTO ===");
        System.out.println("Nome do produto: " + nome);
        System.out.println("Modelo: " + modelo);
        System.out.println("Fabricante: " + (fabricante != null ? fabricante.getNome() : "Não informado"));
    }
    
    // Método toString
    @Override
    public String toString() {
        return "Produto{" +
               "nome='" + nome + '\'' +
               ", modelo='" + modelo + '\'' +
               ", fabricante=" + (fabricante != null ? fabricante.getNome() : "null") +
               '}';
    }
}