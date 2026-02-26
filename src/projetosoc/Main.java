package projetosoc;

public class Main {
	public static void main(String[] args) {
		
		ClienteDao clienteDao = new ClienteDao();
		Cliente cliente = clienteDao.findById(1);
		
		System.out.println("Nome: " + cliente.getNome());
		System.out.println("Email: " + cliente.getEmail());
		
		ProdutoDao produtoDao = new ProdutoDao();
		Produto produto = produtoDao.findById(1);
		
		System.out.println("Descrição: " + produto.getDescricao());
		
		
		
	}

}
