package modelo;

import java.util.Calendar;
import java.util.GregorianCalendar;

public class Leitura {
	private int id;
	private float DHT11temp;
	private float BMP180temp;
	private float velocidadeVento;
	private String direcaoVento;
	private float pressaoAbsoluta;
	private float pressaoRelativa;
	private float altitude;
	private float volumeChuva;
	private float umidade;
	private float pontoOrvalho;
	private GregorianCalendar data;
	private Estacao estacao;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}
	
	public float getTemperatura(){
		return (DHT11temp + BMP180temp)/2.0f;
	}

	public float getDHT11temp() {
		return DHT11temp;
	}

	public void setDHT11temp(float dHT11temp) {
		DHT11temp = dHT11temp;
	}

	public float getBMP180temp() {
		return BMP180temp;
	}

	public void setBMP180temp(float bMP180temp) {
		BMP180temp = bMP180temp;
	}

	public float getVelocidadeVento() {
		return velocidadeVento;
	}

	public void setVelocidadeVento(float velocidadeVento) {
		this.velocidadeVento = velocidadeVento;
	}

	public String getDirecaoVento() {
		return direcaoVento;
	}

	public void setDirecaoVento(String direcaoVento) {
		this.direcaoVento = direcaoVento;
	}

	public float getPressaoAbsoluta() {
		return pressaoAbsoluta;
	}

	public void setPressaoAbsoluta(float pressaoAbsoluta) {
		this.pressaoAbsoluta = pressaoAbsoluta;
	}

	public float getPressaoRelativa() {
		return pressaoRelativa;
	}

	public void setPressaoRelativa(float pressaoRelativa) {
		this.pressaoRelativa = pressaoRelativa;
	}

	public float getAltitude() {
		return altitude;
	}

	public void setAltitude(float altitude) {
		this.altitude = altitude;
	}

	public float getVolumeChuva() {
		return volumeChuva;
	}

	public void setVolumeChuva(float volumeChuva) {
		this.volumeChuva = volumeChuva;
	}

	public float getUmidade() {
		return umidade;
	}

	public void setUmidade(float umidade) {
		this.umidade = umidade;
	}

	public float getPontoOrvalho() {
		return pontoOrvalho;
	}

	public void setPontoOrvalho(float pontoOrvalho) {
		this.pontoOrvalho = pontoOrvalho;
	}

	public GregorianCalendar getData() {
		return data;
	}
	
	private String cvt(String hue){
		if(hue.length() == 1) hue = "0" + hue;
		return hue;
	}

	public String getDataString() {
		String dia = String.valueOf(data.get(Calendar.DAY_OF_MONTH));
		String mes = String.valueOf(data.get(Calendar.MONTH) + 1);
		String ano = String.valueOf(data.get(Calendar.YEAR));
		return cvt(dia) + "/" + cvt(mes) + "/" + ano;
	}
	
	public String getHora(){
		String hora = String.valueOf(data.get(Calendar.HOUR_OF_DAY));
		String minuto = String.valueOf(data.get(Calendar.MINUTE));
		String segundo = String.valueOf(data.get(Calendar.SECOND));
		return (cvt(hora) + ":" + cvt(minuto) + ":" + cvt(segundo));
	}

	public void setData(GregorianCalendar data) {
		this.data = data;
	}

	public Estacao getEstacao() {
		return estacao;
	}

	public void setEstacao(Estacao estacao) {
		this.estacao = estacao;
	}
}