package modelo;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class Usuario {
	private int id;
	private String nome;
	private Tipo tipo;
	private String email;
	private String login;
	private String senha;
	
	public enum Tipo{
		ADM, COMUM
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Tipo getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		if(tipo.toUpperCase().equals("ADM"))
			this.tipo = Tipo.ADM;
		else
			this.tipo = Tipo.COMUM;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getLogin() {
		return login;
	}

	public void setLogin(String login) {
		this.login = login;
	}

	public String getSenha() {
		return senha;
	}

	public void setSenha(String senha) {
		this.senha = cript(senha);
	}
	
	public void setHash(String senha){
		this.senha = senha;
	}
	
	public String cript(String senha) {
		MessageDigest md = null;
		try{
			md = MessageDigest.getInstance("SHA-1");
		
		}catch (NoSuchAlgorithmException e){
			e.printStackTrace();
		}

		md.update(senha.getBytes());
		byte[] hash = md.digest();

		StringBuilder hexString = new StringBuilder();

		for (int c = 0; c < hash.length; c++) {
			if ((0xff & hash[c]) < 0x10) {
				hexString.append("0").append(
						Integer.toHexString((0xFF & hash[c])));
			} else {
				hexString.append(Integer.toHexString(0xFF & hash[c]));
			}
		}

		String criptografado = hexString.toString();
		return criptografado;
	}
}