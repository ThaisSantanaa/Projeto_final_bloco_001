package pet_shop.model;

public class Racao extends Produto {
	
	private String racao;

	public Racao(int id, String nome, int categoria, float preco, String Racao) {
		super(id, nome, categoria, preco);
		this.racao = racao;
		
	}

	public String getRacao() {
		return racao;
	}

	public void setRacao(String racao) {
		this.racao = racao;
	}
	
	public void visualizar() {
		super.visualizar();
		System.out.printf("Ração: %s\n", this.racao);
	}
}
