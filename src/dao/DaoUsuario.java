package dao;

import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import modelo.Usuario;

public class DaoUsuario extends Dao {
	private final String TABELA = "Usuario";
	private final String PARAMETROS = "nome, tipo, email, login, senha";
	private final String ASTERISCO = "id, " + PARAMETROS;
	
	private void preparar(Usuario usuario){
		try {
			pst.setString(1, usuario.getNome());
			pst.setString(2, usuario.getTipo().toString());
			pst.setString(3, usuario.getEmail());
			pst.setString(4, usuario.getLogin());
			pst.setString(5, usuario.getSenha());
		} catch (Exception e) {
			System.out.println("Erro ao inserir: " + e.getMessage());
		}
	}
	
	public void inserir(Usuario usuario){
		try {
			pst = abreConexao().prepareStatement(
					"INSERT INTO " + TABELA + " (" + PARAMETROS + ") VALUES (" + values(PARAMETROS) + ")",
					Statement.RETURN_GENERATED_KEYS);
			
			preparar(usuario);
			
			pst.executeUpdate();
		} catch (Exception e) {
			System.out.println("Erro ao inserir: " + e.getMessage());
		} finally {
			fechar(pst);
		}
	}
	
	private void carregar(Usuario usuario, ResultSet rs){
		try {
			usuario.setId(rs.getInt(1));
			usuario.setNome(rs.getString(2));
			usuario.setTipo(rs.getString(3)); //????? -> No banco: String, no Java: Enum, como converter?
			usuario.setEmail(rs.getString(4));
			usuario.setLogin(rs.getString(5));
			usuario.setHash(rs.getString(6));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public Usuario selecionar(int id){
		Usuario usuario = new Usuario();
		
		try {
			stm = abreConexao().createStatement();
			rs = stm.executeQuery("SELECT " + ASTERISCO + " FROM " + TABELA + " WHERE id = " + id);
			
			while (rs.next()) {
				carregar(usuario, rs);
			}
		} catch (Exception e) {
			System.out.println("Erro ao consultar: " + e.getMessage());
		} finally {
			fechar(stm);
		}
		
		return usuario;
	}
	
	public Usuario selecionar(String login){
		Usuario usuario = new Usuario();
		
		try {
			stm = abreConexao().createStatement();
			rs = stm.executeQuery("SELECT " + ASTERISCO + " FROM " + TABELA + " WHERE login = '" + login + "'");
			
			while (rs.next()) {
				carregar(usuario, rs);
			}
		} catch (Exception e) {
			System.out.println("Erro ao consultar: " + e.getMessage());
		} finally {
			fechar(stm);
		}
		
		return usuario;
	}
	
	public List<Usuario> listar(){
		List<Usuario> lista = new ArrayList<Usuario>();
		
		try {
			stm = abreConexao().createStatement();
			rs = stm.executeQuery("SELECT " + ASTERISCO + " FROM " + TABELA + " ORDER BY nome");
			
			while (rs.next()) {
				Usuario usuario = new Usuario();
				carregar(usuario, rs);
				lista.add(usuario);
			}
		} catch (Exception e) {
			System.out.println("Erro ao consultar: " + e.getMessage());
		} finally {
			fechar(stm);
		}
		
		return lista;
	}
	
	public void alterar(Usuario usuario) {
		try {
			pst = abreConexao().prepareStatement(
					"UPDATE " + TABELA + " SET " + sets(PARAMETROS) + " WHERE id = ?");
			
			preparar(usuario);
			pst.setInt(6, usuario.getId());
			
			pst.executeUpdate();
		} catch (Exception e) {
			System.out.println("Erro ao atualizar: " + e.getMessage());
		} finally {
			fechar(pst);
		}
	}

	public void deletar(int id) {
		try {
			stm = abreConexao().createStatement();
			stm.executeUpdate("DELETE FROM " + TABELA + " WHERE id = " + id + "");
			//stm.executeUpdate("UPDATE " + TABELA + " SET ativo = 0 WHERE id = " + id + "");
			
			if(stm.getUpdateCount() > 0)
				System.out.println("Usuario excluído!");
			else
				System.out.println("Não encontrado.");
		} catch (Exception e) {
			System.out.println("Erro ao excluir: " + e.getMessage());
		} finally {
			fechar(stm);
		}
	}
}