package projetosoc;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ProdutoDao {
	
	public Produto findById(int id) {
		Produto produto = new Produto(); 
	
	try {
		
		Connection conn = DataBaseConnector.getConnection();
	
		Statement stmt = conn.createStatement();
		ResultSet rs = stmt.executeQuery("SELECT id, preco, descricao FROM produto WHERE id = " + id);
		
		
		if(rs.next()) {
			produto.setId(rs.getInt(id));
			produto.setPreco(rs.getDouble("preco"));
			produto.setDescricao(rs.getString("descricao"));
			
		}
		
		rs.close();
		stmt.close();
		conn.close();
		
	}catch(SQLException e) {
		e.printStackTrace();
	}
	
	return produto;
	
}

}
