package modelo;

import java.util.GregorianCalendar;
import java.util.List;

public class DirecaoVento {
	private String direcao;
	private int quantidade;
	private GregorianCalendar dataHora;

	public String getDirecao() {
		return direcao;
	}

	public void setDirecao(String direcao) {
		this.direcao = direcao;
	}

	public int getQuantidade() {
		return quantidade;
	}

	public void setQuantidade(int quantidade) {
		this.quantidade = quantidade;
	}

	public GregorianCalendar getDataHora() {
		return dataHora;
	}

	public void setDataHora(GregorianCalendar dataHora) {
		this.dataHora = dataHora;
	}

	public int getTotal(List<DirecaoVento> direcoes) {
		int total = 0;
		for (DirecaoVento rdv : direcoes) {
			System.out.println("V: " + "direcao - " + rdv.getDirecao() + " / qtd - " + rdv.getQuantidade());
			total += rdv.getQuantidade();
		}
		System.out.println(total);
		return total;
	}

}
