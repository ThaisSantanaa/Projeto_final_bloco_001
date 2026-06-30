package pet_shop.model;

public class Brinquedo extends Produto {
	
	private String brinquedo;

	public Brinquedo(int id, String nome, int categoria, float preco, String brinquedo) {
		super(id, nome, categoria, preco);
		
		this.brinquedo = brinquedo;
	
	}


	
	public String getBrinquedo() {
		return brinquedo;
	}

	public void setBrinquedo(String brinquedo) {
		this.brinquedo = brinquedo;
	}

	public void visualizar() {
		super.visualizar();
		System.out.printf("Nome do brinquedo: %s\n", this.brinquedo);
	}
	
	
}