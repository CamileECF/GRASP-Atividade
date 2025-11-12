package service;

import java.util.ArrayList;
import java.util.List;
import model.Produto;

public class ProdutoService {

    private List<Produto> produtos = new ArrayList<>();

    public Produto criarProduto(String nome, double preco) {
        Produto p = new Produto(nome, preco);
        produtos.add(p);
        return p;
    }

    public List<Produto> listar() {
        return produtos;
    }
}
