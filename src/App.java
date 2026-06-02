import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import service.ProdutoService;
import util.Conexao;


public class App {

    private static Scanner scanner = new Scanner(System.in);    
     ProdutoService produtoService = new ProdutoService();
   

    public static void main(String[] args) throws Exception {
        new App().executar();


    }

    private void mostrarMenuEstoque() {
        System.out.println("\n=== SISTEMA DE ESTOQUE DO ZE ===");
        
        System.out.println("1 - Listar todos");
        System.out.println("2 - Adicionar");
        System.out.println("3 - Pedido");
        System.out.println("0 - Voltar");
        System.out.print("Escolha: ");
    }
    

    public void executar() throws SQLException {
        int menuPrincipal, submenu;
        do {
            System.out.println("\n=== Bem vindo ao Aula1 ===");
            System.out.println("1 - Gerenciar Pedido");
            System.out.println("0 - Sair");
            System.out.println("Escolha a opção: ");
            menuPrincipal = scanner.nextInt();
            
            switch (menuPrincipal) {
                case 0: System.out.println("Aplicação encerrada."); break;
                
                case 1: 
                    do{
                        mostrarMenuEstoque();
                        submenu = scanner.nextInt();
                        scanner.nextLine(); // Limpar buffer
                        
                        switch(submenu) {
                            case 1: produtoService.listar(); break;
                            case 2: produtoService.adicionar(); break;
                            case 3: produtoService.pedido(); break;
                            case 0: System.out.println("Voltar"); break;
                            default: System.out.println("Opção inválida!"); break;
                        }                    
                    }while (submenu != 0);
                break; 

                default: System.out.println("Opção inválida!"); break;                  
            }            
        } while(menuPrincipal != 0);
        
        scanner.close();
    }

    

    
}
