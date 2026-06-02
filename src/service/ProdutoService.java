package service;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import model.Produto;
import repository.ProdutoRepository;

public class ProdutoService {
    private List<Produto> listaProdutos = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);
    private ProdutoRepository prodRepo = new ProdutoRepository();

    public void listar() {
        listaProdutos = prodRepo.listarTodos();
        if(listaProdutos.isEmpty()) {
            System.out.println("Lista vazia!");
            return;
        }
        
        System.out.println("\n=== Lista de Produtos ===");
        for(Produto p : listaProdutos) {
            System.out.println(p);
        }
        System.out.println("Total: " + listaProdutos.size() + " produtos");
    }

    public void pedido(){
        //scanner.nextLine();
        System.out.println("\n--- Novo Pedido ---");
        listar();
        if(listaProdutos.isEmpty()) return;

        System.out.print("Digite o ID do produto que deseja: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Produto produtoSelecionado = prodRepo.listarPorId(id);
        
        if(produtoSelecionado == null) {
            System.out.println("Produto não encontrado!");
            return;
        }

        System.out.print("Digite a quantidade do produto: ");
        int qtde = scanner.nextInt();
        scanner.nextLine(); // Limpar buffer

        if (qtde < produtoSelecionado.getQtde()) {
            if (prodRepo.atualizar(produtoSelecionado, qtde))
                System.out.println("Pedido realizado com sucesso.");
            
        } else {
            System.out.println("Estoque insuficiente.");
        }
        
    }

    public void adicionar() {
        System.out.println("\n--- Novo Produto ---");
        System.out.print("Digite o nome do produto: ");
        String nome = scanner.nextLine();
        System.out.print("Digite a quantidade do produto: ");
        int qtde = scanner.nextInt();

        Produto novoProduto = new Produto(nome, qtde);
        if (prodRepo.adicionar(novoProduto)) {
            System.out.println("Produto adicionado com sucesso!");     
        }else{
            System.out.println("Erro ao adicionar um novo Produto");
        }
      
    }
}
