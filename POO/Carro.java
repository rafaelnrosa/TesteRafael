// CLASSE - É o molde/planta
public class Carro {
    String cor;
    String modelo;
    
    void ligar() {
        System.out.println("Carro ligado!");
    }
}

// OBJETO - É o carro real construído a partir da classe
public class Main2 {
    public static void main(String[] args) {
        Carro meuCarro = new Carro();  // ← OBJETO criado
        meuCarro.cor = "Vermelho";
        meuCarro.modelo = "Fusca";
        meuCarro.ligar();
    }
}