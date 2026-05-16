package modelo;

public class UsuarioEstacao {
	private int idUsuario;
	private int idEstacao;
	
	public UsuarioEstacao(){}
	
	public UsuarioEstacao(int idUsuario, int idEstacao){
		this.idUsuario = idUsuario;
		this.idEstacao = idEstacao;
	}

	public int getIdUsuario() {
		return idUsuario;
	}

	public int getIdEstacao() {
		return idEstacao;
	}

	public void setIdUsuario(int idUsuario) {
		this.idUsuario = idUsuario;
	}

	public void setIdEstacao(int idEstacao) {
		this.idEstacao = idEstacao;
	}
	
	
}