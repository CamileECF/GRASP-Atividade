// GRASP: Controller

package controller;

import service.ProdutoService;
import model.Produto;
import java.util.List;

// A classe ProdutoController aplica o padrão Controller porque centraliza e gerencia as solicitações do sistema,
// recebendo os comandos (ex: adicionar ou listar produtos) e delegando a execução ao ProdutoService.

public class ProdutoController {

    private ProdutoService service = new ProdutoService();

    public void adicionarProduto(String nome, double preco) {
        service.criarProduto(nome, preco);
    }

    public List<Produto> listarProdutos() {
        return service.listar();
    }
}
// Isso separa a lógica de controle da lógica de negócio, mantendo baixo acoplamento e alta coesão.
