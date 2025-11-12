//GRASP Creator:
// O padrão Creator é aplicado no sistema quando a classe ProdutoService cria instâncias de Produto.
package model;

// A classe Produto representa o objeto criado — ela define os atributos e comportamentos do produto,
public class Produto {
    private String nome;
    private double preco;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    @Override
    public String toString() {
        return nome + " - R$ " + preco;
    }
}
// Enquanto ProdutoService é responsável por instanciá-lo, seguindo o princípio Creator.
