import java.sql.SQLException;
import java.util.Scanner;

import service.ProdutoService;

public class App {

    private static Scanner scanner = new Scanner(System.in);    
     ProdutoService produtoService = new ProdutoService();
   

    public static void main(String[] args) throws Exception {
        new App().executar();


    }

    private void mostrarMenuEstoque() {
        System.out.println("1 - Listar todos");
        System.out.println("2 - Adicionar");
        System.out.println("3 - Pedido");
        System.out.println("0 - Sair");
        System.out.print("Escolha: ");
    }
    

    public void executar() throws SQLException {
        int menu;
        do {
            System.out.println("\n=== Bem vindo ao Estoque do Zé ===");
                        
            mostrarMenuEstoque();
            menu = scanner.nextInt();
            scanner.nextLine(); // Limpar buffer
                        
            switch(menu) {
                case 1: produtoService.listar(); break;
                case 2: produtoService.adicionar(); break;
                case 3: produtoService.pedido(); break;
                case 0: System.out.println("Sair"); break;
                default: System.out.println("Opção inválida!"); break;
            }                    
                        
        } while(menu != 0);
        
        scanner.close();
    }

    

    
}
