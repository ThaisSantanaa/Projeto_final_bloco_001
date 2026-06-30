package pet_shop;
import java.util.Scanner;

public class Menu {
	
	private static final Scanner leia = new Scanner(System.in);

	public static void main(String[] args) {
		
	
	
           int opcao = 0;
           
           while (true) {
			
		    System.out.println("*****************************************************");		
			System.out.println("                                                     ");
			System.out.println("                AMOR EM QUATRO PATAS                 ");
			System.out.println("                                                     ");
			System.out.println("*****************************************************");
			System.out.println("                                                     ");
			System.out.println("            1 - Criar Produto                        ");
			System.out.println("            2 - Listar todos os Produtos             ");
			System.out.println("            3 - Buscar Produto por ID                ");
			System.out.println("            4 - Atualizar Dados do Produto           ");
			System.out.println("            5 - Apagar Produto                       ");
			System.out.println("            0 - Sair                                 ");
			System.out.println("                                                     ");
			System.out.println("*****************************************************");
			System.out.println("Entre com a opção desejada:                          ");
			System.out.println("                                                     ");
			

			if (opcao == 0) {
				System.out.println("\nAmor em cada patinha!");
			
			switch (opcao) {
			case 1:
				System.out.println("Criar Produto\n\n");
				keyPress();
				break;
			case 2:
				System.out.println("Listar todos os Produtos\n\n");
				keyPress();
				break;
			case 3:
				System.out.println("Consultar dados do Produto - por ID\n\n");
				keyPress();
				break;
			case 4:
				System.out.println("Atualizar dados do Produto\n\n");
				keyPress();
				break;
			case 5:
				System.out.println("Apagar o Produto\n\n");
				keyPress();
				break;
			default:
				System.out.println("\nOpção Inválida!\n");
				keyPress();
				break;
			}
		}
	}

           
	}
			public static void sobre() {
				System.out.println("\n*********************************************************");
				System.out.println("Projeto Desenvolvido por: Thais De Lima Santana ");
				System.out.println("Thaislimasantana9@gmail.com");
				System.out.println("https://github.com/ThaisSantanaa");
				System.out.println("*********************************************************");
				
			}
			
			
			
			public static void keyPress() {
				System.out.println("\n\nPressione Enter para continuar...");
				leia.nextLine();
				
			}
}