//GRASP Creator:

package service;

import java.util.ArrayList;
import java.util.List;
import model.Produto;

public class ProdutoService {

    private List<Produto> produtos = new ArrayList<>();
    
// A classe ProdutoService cria instâncias de Produto porque ela gerencia e mantém uma coleção deles.
    public Produto criarProduto(String nome, double preco) {
        Produto p = new Produto(nome, preco);
        produtos.add(p);
        return p;
    }

    public List<Produto> listar() {
        return produtos;
    }
}
// Assim, aplica-se o princípio Creator, que indica que quem usa ou agrega objetos deve criá-los.
