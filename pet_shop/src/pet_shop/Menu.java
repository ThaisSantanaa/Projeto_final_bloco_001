package pet_shop;

import java.util.InputMismatchException;
import java.util.Scanner;

import pet_shop.controller.ProdutoController;
import pet_shop.model.Brinquedo;
import pet_shop.model.Produto;
import pet_shop.model.Racao;


public class Menu {

	private static final Scanner leia = new Scanner(System.in);
	private static final ProdutoController produtoController = new ProdutoController();

	public static void main(String[] args) {

		int opcao = 0;

		criarProdutosTeste();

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

			try {
				opcao = leia.nextInt();
				leia.nextLine();
			} catch (InputMismatchException e) {
				opcao = -1;
				System.out.println("\nDigite um número inteiro entre 0 e 5");
				leia.nextLine();
			}

			if (opcao == 0) {
				System.out.println("\nAmor em cada patinha!");

			}

			switch (opcao) {
			case 1:
				System.out.println("Criar Produto\n\n");
				cadastrarProduto();
				keyPress();
				break;
			case 2:
				System.out.println("Listar todos os Produtos\n\n");
				listarProdutos();
				keyPress();
				break;
			case 3:
				System.out.println("Consultar dados do Produto - por ID\n\n");
				procurarProdutoPorId();
				keyPress();
				break;
			case 4:
				System.out.println("Atualizar dados do Produto\n\n");
				atualizarProduto();
				keyPress();
				break;
			case 5:
				System.out.println("Apagar o Produto\n\n");
				deletarProduto();
				keyPress();
				break;
			default:
				System.out.println("\nOpção Inválida!\n");
				keyPress();
				break;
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

	private static void criarProdutosTeste() {
		produtoController
				.cadastrar(new Racao(produtoController.gerarId(), "Premier 2kg", 1, 15.00f, "frango"));
		produtoController
				.cadastrar(new Brinquedo(produtoController.gerarId(), "Osso", 2, 10.00f, "Zee.dog"));
	}

	private static void listarProdutos() {
		produtoController.listarTodas();
	}

	private static void cadastrarProduto() {

		System.out.print("Digite o nome do produto: ");
		String nome = leia.nextLine();

		System.out.print("Digite o Categoria do produto (1 - Racao | 2 - Brinquedo): ");
		int categoria = leia.nextInt();

		System.out.print("Digite o Preço do produto: ");
		float preco = leia.nextFloat();

		switch (categoria) {
		case 1 -> {
			System.out.print("Digite o sabor ração: ");
			leia.skip("\\R");
			String sabor = leia.nextLine();

			produtoController.cadastrar(new Racao(produtoController.gerarId(), nome, categoria, preco,sabor));
		}
		case 2 -> {
			System.out.print("Digite a marca do brinquedo");
			leia.skip("\\R");
			String marca = leia.nextLine();

			produtoController.cadastrar(new Brinquedo(produtoController.gerarId(), nome, categoria, preco,marca));
		}
		default -> System.out.println("Categoria de produto inválido!");
		}
	}

	private static void procurarProdutoPorId() {

		System.out.print("Digite o Id do produto: ");
		int id = leia.nextInt();
		leia.nextLine();

		produtoController.procurarPorId(id);
	}

	private static void deletarProduto() {

		System.out.print("Digite o Id do produto: ");
		int id = leia.nextInt();
		leia.nextLine();

		Produto produto = produtoController.buscarNaCollection(id);

		if (produto != null) {

			System.out.print("\nTem certeza que deseja excluir o produto? (S/N): ");
			String confirmacao = leia.nextLine();

			if (confirmacao.equalsIgnoreCase("S")) {
				produtoController.deletar(id);
			} else {
				System.out.println("\nOperação cancelada!");
			}

		} else {
			System.out.printf("\nO produto Id %d não foi encontrado!", id);
		}
	}

	private static void atualizarProduto() {

		System.out.print("Digite o Id do produto: ");
		int id = leia.nextInt();
		leia.nextLine();

		Produto produto = produtoController.buscarNaCollection(id);

		if (produto != null) {

			String nome = produto.getNome();
			int categoria = produto.getCategoria();
			float preco = produto.getPreco();

			System.out.printf(
					"Nome atual: %s\nDigite o novo nome do Produto (Pressione ENTER para manter o valor atual): ",
					nome);
			String entrada = leia.nextLine();
			nome = entrada.isEmpty() ? nome : entrada;

			System.out.printf("Preço atual: %.2f\nDigite o novo Preço (Pressione ENTER para manter o valor atual): ",
					preco);
			entrada = leia.nextLine();
			preco = entrada.isEmpty() ? preco : Float.parseFloat(entrada.replace(",", "."));

			switch (categoria) {
			case 1 -> {

				String sabor = ((Racao) produto).getSabor();

				System.out.printf(
						"marca atual é: %s\nDigite a nova marca da ração (Pressione ENTER para manter o valor atual): ",
						sabor);
				entrada = leia.nextLine();
				sabor = entrada.isEmpty() ? sabor : entrada;
				produtoController.atualizar(new Racao(id, nome, categoria, preco, sabor));

			}

			case 2 -> {
				String marca = ((Brinquedo) produto).getMarca();

				System.out.printf(
						"brinquedo atual é: %s\nDigite o nome do novo brinquedo (Pressione ENTER para manter o valor atual): ",
						marca);
				entrada = leia.nextLine();
				marca = entrada.isEmpty() ? marca : entrada;
				produtoController.atualizar(new Brinquedo(id, nome, categoria, preco, marca));
			}
			default -> System.out.println("Categoria de produto inválido!");
			}

		} else {
			System.out.printf("\nA produto número %d não foi encontrado!", id);
		}
	}

}
