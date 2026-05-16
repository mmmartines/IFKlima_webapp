package dao;

import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import modelo.Estacao;

public class DaoEstacao extends Dao {
	private final String TABELA = "Estacao";
	private final String PARAMETROS = "nomeLocal, descLocal, altitude, latitude, longitude, estado";
	private final String ASTERISCO = "id, " + PARAMETROS;
	
	public void inserir(Estacao estacao){
		try {
			pst = abreConexao().prepareStatement(
					"INSERT INTO " + TABELA + " (" + PARAMETROS + ") VALUES (" + values(PARAMETROS) + ")",
					Statement.RETURN_GENERATED_KEYS);
			
			pst.setString(1, estacao.getNomeLocal());
			pst.setString(2, estacao.getDescLocal());
			pst.setFloat(3, estacao.getAltitude());
			pst.setString(4, estacao.getLatitude());
			pst.setString(5, estacao.getLongitude());
			pst.setBoolean(6, estacao.getEstado());
			
			pst.executeUpdate();
		} catch (Exception e) {
			System.out.println("Erro ao inserir: " + e.getMessage());
		} finally {
			fechar(pst);
		}
	}
	
	private void carregar(Estacao estacao, ResultSet rs){
		try {
			estacao.setId(rs.getInt(1));
			estacao.setNomeLocal(rs.getString(2));
			estacao.setDescLocal(rs.getString(3));
			estacao.setAltitude(Float.parseFloat(rs.getString(4)));
			estacao.setLatitude(rs.getString(5));
			estacao.setLongitude(rs.getString(6));
			estacao.setEstado(rs.getBoolean(7));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public Estacao selecionar(int id){
		Estacao estacao = new Estacao();
		
		try {
			stm = abreConexao().createStatement();
			rs = stm.executeQuery("SELECT " + ASTERISCO + " FROM " + TABELA + " WHERE id = " + id);
			
			while (rs.next()) {
				carregar(estacao, rs);
			}
		} catch (Exception e) {
			System.out.println("Erro ao consultar: " + e.getMessage());
		} finally {
			fechar(stm);
		}
		
		return estacao;
	}
	
	public Estacao selecionar(String local){
		Estacao estacao = new Estacao();
		
		try {
			stm = abreConexao().createStatement();
			rs = stm.executeQuery("SELECT " + ASTERISCO + " FROM " + TABELA + " WHERE nomeLocal = '" + local + "'");
			
			while (rs.next()) {
				carregar(estacao, rs);
			}
		} catch (Exception e) {
			System.out.println("Erro ao consultar: " + e.getMessage());
		} finally {
			fechar(stm);
		}
		
		return estacao;
	}
	
	public List<Estacao> listar(){
		List<Estacao> lista = new ArrayList<Estacao>();
		
		try {
			stm = abreConexao().createStatement();
			rs = stm.executeQuery("SELECT " + ASTERISCO + " FROM " + TABELA + " WHERE estado = true ORDER BY id");
			
			while (rs.next()) {
				Estacao estacao = new Estacao();
				carregar(estacao, rs);
				lista.add(estacao);
			}
		} catch (Exception e) {
			System.out.println("Erro ao consultar: " + e.getMessage());
		} finally {
			fechar(stm);
		}
		
		return lista;
	}
	
	public void alterar(Estacao estacao) {
		try {
			pst = abreConexao().prepareStatement(
					"UPDATE " + TABELA + " SET nomeLocal = ?, descLocal = ?, "
							+ "altitude = ?, latitude = ?, longitude = ?, estado = ? WHERE id = ?");
			
			pst.setString(1, estacao.getNomeLocal());
			pst.setString(2, estacao.getDescLocal());
			pst.setFloat(3, estacao.getAltitude());
			pst.setString(4, estacao.getLatitude());
			pst.setString(5, estacao.getLongitude());
			pst.setBoolean(6, estacao.getEstado());
			pst.setInt(7, estacao.getId());
			pst.executeUpdate();
		} catch (Exception e) {
			System.out.println("Erro ao atualizar: " + e.getMessage());
		} finally {
			fechar(pst);
		}
	}

	public void desativar(Estacao estacao) {
		try {
			pst = abreConexao().prepareStatement(
					"UPDATE " + TABELA + " SET estado = ? WHERE id = ?");
					
			pst.setBoolean(1, estacao.getEstado());
			pst.setInt(2, estacao.getId());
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
				System.out.println("Estação excluída!");
			else
				System.out.println("Não encontrado.");
		} catch (Exception e) {
			System.out.println("Erro ao excluir: " + e.getMessage());
		} finally {
			fechar(stm);
		}
	}
}