package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

abstract class Dao {
	protected PreparedStatement pst;
	protected Statement stm;
	protected ResultSet rs;
	
	protected String values(String parametros){
		int x = parametros.split(", ").length;
		
		String resultado = "";
		for(int c = 0; c < x-1; c++){
			resultado += "?, ";
		}
		resultado += "?";
		
		return resultado;
	}
	
	protected String sets(String parametros){
		String[] params = parametros.split(", ");
		int x = params.length - 1;
		
		String resultado = "";
		for(int c = 0; c < x; c++){
			resultado += params[c] + " = ?, ";
		}
		resultado += params[params.length] + " = ?";
				
		return resultado;
	}
	
	protected void fechar(PreparedStatement pst){
		try{
			pst.close();
			fechaConexao();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	protected void fechar(Statement stm){
		try{
			rs.close();
			stm.close();
			fechaConexao();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private Connection conexao;
	private String driver = "org.postgresql.Driver";
//	private String url = "jdbc:postgresql://127.0.0.1:5432/";
//	private String url = "jdbc:postgresql://192.168.10.176:5432/";
	private String url = "jdbc:postgresql://localhost:5432/";
	private String database = "estacao2"; //estacao
	private String usuario = "postgres"; //estacao
	private String senha = "bancodedados";
	
	protected Connection abreConexao() {
		try {
			Class.forName(driver); //.newInstance() ?
			conexao = DriverManager.getConnection(url + database, usuario, senha);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return conexao;
	}
	
	private void fechaConexao() {
		try {
			if(conexao != null) conexao.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}