package pet_shop.model;

public class Racao extends Produto {
	
	private String sabor;

	public Racao(int id, String nome, int categoria, float preco, String sabor) {
		super(id, nome, categoria, preco);
		this.sabor = sabor;
	}
	
	
	public String getSabor() {
		return sabor;
	}



	public void setSabor(String sabor) {
		this.sabor = sabor;
	}



	public void visualizar() {
		super.visualizar();
		System.out.printf("Ração: %s\n", this.sabor);
	}
}
