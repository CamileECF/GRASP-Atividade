package controller;

import service.ProdutoService;
import model.Produto;
import java.util.List;


public class ProdutoController {

    private ProdutoService service = new ProdutoService();

    public void adicionarProduto(String nome, double preco) {
        service.criarProduto(nome, preco);
    }

    public List<Produto> listarProdutos() {
        return service.listar();
    }
}
