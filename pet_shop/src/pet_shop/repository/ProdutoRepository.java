package pet_shop.repository;

import pet_shop.model.Produto;

public interface ProdutoRepository {
	
	public void listarTodas();
	public void cadastrar(Produto produto);
	public void atualizar(Produto produto);
	public void procurarPorNumero(int id);
	public void deletar(int id);
	
}

