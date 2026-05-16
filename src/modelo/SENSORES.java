package modelo;

public enum SENSORES {
	//Valores registrados pelos sensores
	DHT11temp("DHT11temp"),
	BMP180temp("BMP180temp"),
	BIRUTA("direcaoVento"),
	ANEMOMETRO("velocidadeVento"),
	BMP180pres("pressaoAbsoluta"),
	LDR("luminosidade"),
	LM35("temperatura"), //Temperatura da Estação
	PLUVIOMETRO("volumeChuva"),
	DHT11umid("umidade"),
	ESTABILIDADE("estabilidade"),
	UMIDADESOLO("umidadeSolo"),
	UVM30A("ultravioleta"),
	
	//Valores calculados no Arduíno
	PRESSAORELATIVA("pressaoRelativa"),
	ALTITUDE("altitude"),
	PONTOORVALHO("pontoOrvalho");
	
	public String tipo;
	
	SENSORES(String tipo){
		this.tipo = tipo;
	}
}