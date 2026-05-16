package dao;

import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import modelo.UsuarioEstacao;

public class DaoUsuarioEstacao extends Dao {
	private final String TABELA = "UsuarioEstacao";
	private final String PARAMETROS = "idUsuario, idEstacao";
	
	public void inserir(UsuarioEstacao ue) {
		try {
			pst = abreConexao().prepareStatement(
					"INSERT INTO " + TABELA + " ( " + PARAMETROS + " ) VALUES "	+ "(?, ?)",
					Statement.RETURN_GENERATED_KEYS);

			pst.setInt(1, ue.getIdUsuario());
			pst.setInt(2, ue.getIdEstacao());

			pst.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			fechar(pst);
		}
	}
	
	public List<UsuarioEstacao> listarUsuarios(int idEstacao){
		List<UsuarioEstacao> lue = new ArrayList<UsuarioEstacao>();
		
		try {
			stm = abreConexao().createStatement();
			rs = stm.executeQuery("SELECT " + PARAMETROS + " FROM " + TABELA + " WHERE idEstacao = " + idEstacao);
			
			while (rs.next()) {
				UsuarioEstacao ue = new UsuarioEstacao();
				ue.setIdUsuario(rs.getInt(1));
				ue.setIdEstacao(rs.getInt(2));
				lue.add(ue);
			}
		} catch (Exception e) {
			System.out.println("Erro ao consultar: " + e.getMessage());
		} finally {
			fechar(stm);
		}
		
		return lue;
	}
	
	public void deletar(UsuarioEstacao ue) {
		try {
			stm = abreConexao().createStatement();

			stm.executeUpdate("DELETE FROM " + TABELA + " WHERE idUsuario = " + ue.getIdUsuario() +
					" AND idEstacao = " + ue.getIdEstacao());
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			fechar(stm);
		}
	}
	
	public void deletarTodos(int idUsuario) {
		try {
			stm = abreConexao().createStatement();

			stm.executeUpdate("DELETE FROM " + TABELA + " WHERE idUsuario = " + idUsuario);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			fechar(stm);
		}
	}
}