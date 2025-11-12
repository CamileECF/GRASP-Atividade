package main;

import java.util.Scanner;
import controller.ProdutoController;
import model.Produto;

public class Main {

    public static void main(String[] args) {

        ProdutoController controller = new ProdutoController();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1 - Adicionar Produto");
            System.out.println("2 - Listar Produtos");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            int opcao = sc.nextInt();
            sc.nextLine(); // limpar buffer

            if (opcao == 1) {
                System.out.print("Nome do produto: ");
                String nome = sc.nextLine();

                System.out.print("Preço: ");
                double preco = sc.nextDouble();

                controller.adicionarProduto(nome, preco);
                System.out.println("Produto adicionado!");

            } else if (opcao == 2) {
                System.out.println("\n--- Produtos cadastrados ---");
                for (Produto p : controller.listarProdutos()) {
                    System.out.println(p);
                }

            } else if (opcao == 0) {
                System.out.println("Encerrando...");
                break;
            }
        }

        sc.close();
    }
}
