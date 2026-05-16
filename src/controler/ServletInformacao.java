package controler;

import java.io.PrintWriter;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.DaoLeitura;
import modelo.Leitura;

@WebServlet("/Informacao")
public class ServletInformacao extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public ServletInformacao() {
		super();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response) {

		doPost(request, response);
	}

	private PrintWriter out;

	protected synchronized void doPost(HttpServletRequest request, HttpServletResponse response) {
		try {
			this.out = response.getWriter();
			String acao = request.getParameter("acao");

			if (acao.equals("ultima")) {
				ultima();
			}
		} catch (Exception e) {
			e.printStackTrace();

		}

	}

	private void ultima() {
		try {
			DaoLeitura daol = new DaoLeitura(DaoLeitura.TipoLeitura.LeituraBruta);
			Leitura obj = daol.selecionarUltimo();
			//obter número de beaufort do vento
			int escalaBeaufort = getEscalaBeaufort(obj);
			//obter String descritiva de Beaufort
			String stringBeaufort = getStringBeaufort(obj);
			
			String alertaUmidade = getAlertaUmidade(obj);
			
			String sensacaoUmidade = getSensacaoUmidade(obj);
			//sensação térmica, mas não é uma tradução correta
			double indiceCalor = getIndiceCalor(obj);
			
//			Temperaturas mínimas e máximas
//			double tempMinima = daol.tempMinima();
//			double tempMaxima = daol.tempMaxima();
			Leitura leituraTempMinima = daol.leituraTempMinima();
			Leitura leituraTempMaxima = daol.leituraTempMaxima();
//			Alteração solicitada: Mostrar data junto da temperatura.
//			TODO: Considerar se isto causa impacto negativo no banco de dados, além do já visível
//			impacto na legibilidade do código, vide o uso do arrendondamento (daol.roundhouse())
			double tempMinima = daol.roundhouse(leituraTempMinima.getBMP180temp());
			double tempMaxima = daol.roundhouse(leituraTempMaxima.getBMP180temp());
			
			out.print("{" +
					"\"id\": \"" + obj.getId() + 
					"\", " + "\"pressao\": \"" + obj.getPressaoRelativa() + "\", "
					+ "\"direcaoVento\": \"" + obj.getDirecaoVento() + 
					"\", " + "\"temperatura\": \"" + obj.getTemperatura() +
					"\", " + "\"volumeChuva\": \"" + obj.getVolumeChuva() + "\", "
					+ "\"altitude\": \"" + obj.getAltitude() +
					"\", " + "\"pontoOrvalho\": \"" + obj.getPontoOrvalho()	+ 
					"\", " + "\"umidade\": \"" + obj.getUmidade() + "\", " + 
					"\"velocidadeVento\": \"" + obj.getVelocidadeVento() + "\", " + 
					"\"data\": \"" + obj.getDataString() + " " + obj.getHora() + "\", " + 
					"\"estacao\": \"" + obj.getEstacao().getNomeLocal() + "\"," +
					"\"escalaBeaufort\": \"" + escalaBeaufort + "\"," +
					"\"stringBeaufort\": \"" + stringBeaufort + "\"," +
					"\"alertaUmidade\": \"" + alertaUmidade + "\"," +
					"\"sensacaoUmidade\": \"" + sensacaoUmidade + "\"," +
					"\"indiceCalor\": \"" + indiceCalor + "\"," + 
					"\"tempMinima\": \"" + tempMinima + " - " + leituraTempMinima.getDataString() + leituraTempMinima.getHora() + "\"," +
					"\"tempMaxima\": \"" + tempMaxima + " - " + leituraTempMaxima.getDataString() +  leituraTempMaxima.getHora() + "\"" + 
					"}");
			

		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Erro em leitura no ServletInformacao");
		}
	}

	private double getIndiceCalor(Leitura obj) {
		//para esta fórmula, a temperatura tem que ser convertida de Celsius para Fahrenheit

		double T = ((obj.getTemperatura() * 9) / 5) + 32;
		double RH = obj.getUmidade();
		//Fonte da fórmula: http://www.wpc.ncep.noaa.gov/html/heatindex_equation.shtml
		//TODO: há ajustes a serem feitos para certas temperaturas, mas não serão feitos no momento. Ler a página completa.
		double HI = -42.379 + 2.04901523*T + 10.14333127*RH - .22475541*T*RH - .00683783*T*T - .05481717*RH*RH + .00122874*T*T*RH + .00085282*T*RH*RH - .00000199*T*T*RH*RH;
		//o resultado desta fórmula é em Fahrenheit, converter para Celsius
		double C = ((HI - 32)*5)/9;
		//arrendondamento para 1 casa após a vírgula
		return (Math.floor(C*10))/10;
	}

	private String getSensacaoUmidade(Leitura obj) {
		//http://www.celin-web.com/wdisplay/Dew-Point.jpg
		String retorno = "";
		if(obj.getPontoOrvalho() < 10){
			retorno = "Sensação de tempo seco";
		}else if ((obj.getPontoOrvalho() >= 10)&&(obj.getPontoOrvalho() < 13)){
			retorno = "Muito confortável";
		}else if ((obj.getPontoOrvalho() >= 13)&&(obj.getPontoOrvalho() < 16)){
			retorno = "Confortável";
		}else if ((obj.getPontoOrvalho() >= 16)&&(obj.getPontoOrvalho() < 18)){
			retorno = "Tolerável, alta umidade perceptível";
		}else if ((obj.getPontoOrvalho() >= 18)&&(obj.getPontoOrvalho() < 21)){
			retorno = "Ligeiramente desconfortável";
		}else if ((obj.getPontoOrvalho() >= 21)&&(obj.getPontoOrvalho() < 24)){
			retorno = "Desconfortável, alta umidade";
		}else if ((obj.getPontoOrvalho() >= 24)&&(obj.getPontoOrvalho() < 26)){
			retorno = "Muito desconfortável, sensação opressiva";
		}else if (obj.getPontoOrvalho() >= 26){
			retorno = "Extremamente desconfortável. Risco a saúde para pessoas com problemas respiratórios";
		}
		
		if(obj.getPontoOrvalho() <= 0){
			if(obj.getTemperatura() <= 0){
				retorno += " (Alerta: Risco de formação de geada!)";
			}else{
				retorno += " (Alerta: Clima propício a geadas)";
			}
		}
		
		return retorno;
	}

	private String getAlertaUmidade(Leitura obj) {
//		T A B E L A  D E  A L E R T A S  D E  U M I D A D E ( H R )
//		0  >= HR < 12		Emergência	- Umidade extremamente baixa - Problemas respiratórios frequentes
//		12 >= HR < 20		Alerta		- Umidade muito baixa		 - Problemas respiratórios
//		20 >= HR < 30		Atenção		- Umidade baixa				 - Poucos problemas respiratórios
//		30 >= HR < 40					- Umidade aceitável
//		40 >= HR < 70					- Umidade ideal
//		70 >= HR < 100		Atenção		- Umidade muito alta		 - Problemas respiratórios

		if(obj.getUmidade() < 12){
			return "Umidade relativa do ar: " + obj.getUmidade() + "% - Extremamete baixo: Estado de Emergência";
		}else if((obj.getUmidade() >= 12)&&(obj.getUmidade() < 20)){
			return "Umidade relativa do ar: " + obj.getUmidade() + "% - Muito baixo - Estado de Alerta!";
		}else if((obj.getUmidade() >= 20)&&(obj.getUmidade() < 30)){
			return "Umidade relativa do ar: " + obj.getUmidade() + "% - Baixo: Estado de Atenção";
		}else if((obj.getUmidade() >= 30)&&(obj.getUmidade() < 40)){
			return "Umidade relativa do ar: " + obj.getUmidade() + "% - Aceitável";
		}else if((obj.getUmidade() >= 40)&&(obj.getUmidade() < 70)){
			return "Umidade relativa do ar:" + obj.getUmidade() + "% - Nível ideal";
		}else{
			return "Umidade relativa do ar: " + obj.getUmidade() + "% - Muito alto: Estado de Atenção";
		}
		
		
	}

	private int getEscalaBeaufort(Leitura obj) {
		// Obtém a medida da velocidade do vento e converte para a escala de Beaufort
		if (obj.getVelocidadeVento() < 1) {
			return 0;
		} else if ((obj.getVelocidadeVento() > 1) && (obj.getVelocidadeVento() <= 6)) {
			return 1;
		} else if ((obj.getVelocidadeVento() > 6) && (obj.getVelocidadeVento() <= 11)) {
			return 2;
		} else if ((obj.getVelocidadeVento() > 12) && (obj.getVelocidadeVento() <= 19)) {
			return 3;
		} else if ((obj.getVelocidadeVento() > 20) && (obj.getVelocidadeVento() <= 28)) {
			return 4;
		} else if ((obj.getVelocidadeVento() > 29) && (obj.getVelocidadeVento() <= 38)) {
			return 5;
		} else if ((obj.getVelocidadeVento() > 39) && (obj.getVelocidadeVento() <= 49)) {
			return 6;
		} else if ((obj.getVelocidadeVento() > 50) && (obj.getVelocidadeVento() <= 61)) {
			return 7;
		} else if ((obj.getVelocidadeVento() > 62) && (obj.getVelocidadeVento() <= 74)) {
			return 8;
		} else if ((obj.getVelocidadeVento() > 75) && (obj.getVelocidadeVento() <= 88)) {
			return 9;
		} else if ((obj.getVelocidadeVento() > 89) && (obj.getVelocidadeVento() <= 102)) {
			return 10;
		} else if ((obj.getVelocidadeVento() > 103) && (obj.getVelocidadeVento() <= 117)) {
			return 11;
		} else {
			return 12;
		}

	}

	private String getStringBeaufort(Leitura obj) {
		//obtém a string descrevendo o nível atual na escala Beaufort
		
		int beau = getEscalaBeaufort(obj);
		
		String vento = obj.getVelocidadeVento() + "";
		
		switch (beau) {
		case 0:
			return "Vento Calmo: " + vento;
		case 1:
			return "Aragem: " + vento;
		case 2:
			return "Brisa Leve: " + vento;
		case 3:
			return "Brisa Fraca: " + vento;
		case 4:
			return "Brisa Moderada: " + vento;
		case 5:
			return "Brisa Forte: " + vento;
		case 6:
			return "Vento Fresco: " + vento;
		case 7:
			return "Vento Forte: " + vento;
		case 8:
			return "Ventania: " + vento;
		case 9:
			return "Ventania Forte" + vento;
		case 10:
			return "Tempestade: " + vento;
		case 11:
			return "Tempestade Violenta: " + vento;
		case 12:
			return "Furacão: " + vento;
		default:
			return "ERRO: ServletLeitura.getStringBeaufort(" + beau + ")" + vento;
		}
	}
	
//	private double getTempMinima(){
//		
//		return 0d;
//	}
		
}