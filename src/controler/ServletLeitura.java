package controler;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Timestamp;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.DaoLeitura;
import dao.DaoLeitura.TipoLeitura;
import modelo.Leitura;
import modelo.DirecaoVento;
import modelo.VARIAVEIS;

@WebServlet("/Leitura")
public class ServletLeitura extends HttpServlet {
	private static final long serialVersionUID = 1L;
     
    public ServletLeitura() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) {
		doPost(request, response);
	}
	
//	private HttpServletRequest request;
//	private HttpServletResponse response;
//	private HttpSession session;
	private PrintWriter out;
	private DaoLeitura dao = new DaoLeitura(TipoLeitura.LeituraBruta);

	protected synchronized void doPost(HttpServletRequest request, HttpServletResponse response) {
		try{
//			this.request = request;
//			this.response = response;
//			this.session = request.getSession();
			this.out = response.getWriter();
			
			String acao = request.getParameter("acao");
			if(acao != null){
				if(acao.equals("atualizar")){
					atualizar();
				}else if(acao.equals("ultimos")){
					ultimos();
				}else if(acao.equals("grafico")){
					String tipo = request.getParameter("tipo");
					String data1 = request.getParameter("data1");
					String data2 = request.getParameter("data2");
					
					if(data1 == null)
						//para a busca dos últimos dados do banco (leitura em tempo real)
						grafico(tipo);
					else if(data2.equals(""))
						//se ele clicar nos botões de "Últimos dias/semanas/mês"
						grafico(tipo, data1);
					else
						//se for uma busca com data de início e de fim definida
						grafico(tipo, data1, data2);
				}else if(acao.equals("dadosGraf")){
					getDataHora(request.getParameter("data"));
				}
			}
//		}catch(ServletException se){
		}catch(IOException ioe){}
	}
	
	private void atualizar(){
		try{			
			Leitura obj = dao.selecionarUltimo();

//			[ {"id": "", "valor": "", "tipo": "", "data": "", "estacao": ""} ]
			out.print(
			"{" +
				"\"id\": \"" + obj.getId() + "\", " +
				"\"pressao\": \"" + obj.getPressaoRelativa() + "\", " +
				"\"direcaoVento\": \"" + obj.getDirecaoVento() + "\", " +
				"\"temperatura\": \"" + obj.getTemperatura() + "\", " +
				"\"volumeChuva\": \"" + obj.getVolumeChuva() + "\", " +
				"\"altitude\": \"" + obj.getAltitude() + "\", " +
				"\"pontoOrvalho\": \""+ obj.getPontoOrvalho() + "\", " + 
				"\"umidade\": \"" + obj.getUmidade() + "\", " +
				"\"velocidadeVento\": \"" + obj.getVelocidadeVento() + "\", " +
				"\"data\": \"" + obj.getDataString() + " " + obj.getHora() + "\", " +
				"\"estacao\": \"" + obj.getEstacao().getNomeLocal() + "\"" +
			"}");
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
	private void ultimos(){
		try{
			List<Leitura> lista = dao.selecionarUltimos6();

//			[ {"id": "", "valor": "", "tipo": "", "data": "", "estacao": ""} ]
			out.print("[");
			int k = 0;
			for(Leitura obj: lista){
				out.print("{" +
					"\"id\": \"" + obj.getId() + "\", " +
					"\"pressao\": \"" + obj.getPressaoRelativa() + "\", " +
					"\"direcaoVento\": \"" + obj.getDirecaoVento() + "\", " +
					"\"temperatura\": \"" + obj.getTemperatura() + "\", " +
					"\"volumeChuva\": \"" + obj.getVolumeChuva() + "\", " +
					"\"altitude\": \"" + obj.getAltitude() + "\", " +
					"\"pontoOrvalho\": \""+ obj.getPontoOrvalho() + "\", " + 
					"\"umidade\": \"" + obj.getUmidade() + "\", " +
					"\"velocidadeVento\": \"" + obj.getVelocidadeVento() + "\", " +
					"\"data\": \"" + obj.getDataString() + " " + obj.getHora() + "\", " +
					"\"estacao\": \"" + obj.getEstacao().getNomeLocal() + "\"" +
				"}");
				k++;
				if(k < lista.size()) out.print(", ");
			}
			out.print("]");
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
	private VARIAVEIS retornaVAR(String tipo){
		VARIAVEIS var = null;
		
		if(tipo.equals("temperatura"))
			var = VARIAVEIS.TEMPERATURA;
		else if(tipo.equals("velocidadeVento"))
			var = VARIAVEIS.VELOCIDADEVENTO;
		else if(tipo.equals("direcaoVento"))
			var = VARIAVEIS.DIRECAOVENTO;
		else if(tipo.equals("pressaoAbsoluta"))
			var = VARIAVEIS.PRESSAOABSOLUTA;
		else if(tipo.equals("pressaoRelativa"))
			var = VARIAVEIS.PRESSAORELATIVA;
		else if(tipo.equals("altitude"))
			var = VARIAVEIS.ALTITUDE;
		else if(tipo.equals("volumeChuva"))
			var = VARIAVEIS.VOLUMECHUVA;
		else if(tipo.equals("umidade"))
			var = VARIAVEIS.UMIDADE;
		else if(tipo.equals("pontoOrvalho"))
			var = VARIAVEIS.PONTOORVALHO;
		
		return var;
	}
	
	private String retornaPrincipal(VARIAVEIS var, Leitura obj){
		String principal = "";
		
		if(var == VARIAVEIS.TEMPERATURA)
			principal = String.valueOf(obj.getTemperatura());
		else if(var == VARIAVEIS.VELOCIDADEVENTO)
			principal = String.valueOf(obj.getVelocidadeVento());
		else if(var == VARIAVEIS.DIRECAOVENTO)
			principal = obj.getDirecaoVento();
		else if(var == VARIAVEIS.PRESSAOABSOLUTA)
			principal = String.valueOf(obj.getPressaoAbsoluta());
		else if(var == VARIAVEIS.PRESSAORELATIVA)
			principal = String.valueOf(obj.getPressaoRelativa());
		else if(var == VARIAVEIS.ALTITUDE)
			principal = String.valueOf(obj.getAltitude());
		else if(var == VARIAVEIS.VOLUMECHUVA)
			principal = String.valueOf(obj.getVolumeChuva());
		else if(var == VARIAVEIS.UMIDADE)
			principal = String.valueOf(obj.getUmidade());
		else if(var == VARIAVEIS.PONTOORVALHO)
			principal = String.valueOf(obj.getPontoOrvalho());
		
		return principal;
	}
	
	private void grafico(String tipo){
		try{
			VARIAVEIS var = retornaVAR(tipo);
			
			if(var == VARIAVEIS.DIRECAOVENTO){
				List<DirecaoVento> lista = dao.mediaDirecao();
				
				out.print("[");
				int k = 0;
				for(DirecaoVento obj: lista){
						
					out.print(
					"{" +
						"\"direcao\": \"" + obj.getDirecao() + "\", " +
						"\"quantidade\": \"" + obj.getQuantidade() + "\" " +
					"}");
					k++;
					if(k < lista.size()) out.print(", ");
				}
				out.print("]");
			}else{
				List<Leitura> lista = dao.grafico(var);
				
				out.print("[");
				int k = 0;
				for(Leitura obj: lista){
					String principal = retornaPrincipal(var, obj);
					
					String[] data = obj.getDataString().split("/");
					String[] hora = obj.getHora().split(":");
				
					out.print(
					"{" +
						"\"ano\": \"" + data[2] + "\", " +
						"\"mes\": \"" + data[1] + "\", " +
						"\"dia\": \"" + data[0] + "\", " +
						"\"hora\": \"" + hora[0] + "\", " +
						"\"minuto\": \"" + hora[1] + "\", " +
						"\"segundo\": \"" + hora[2] + "\", " +
						"\"principal\": \"" + principal + "\"" +
					"}");
					k++;
					if(k < lista.size()) out.print(", ");
				}
				out.print("]");
			}
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
	private void grafico(String tipo, String data2){
		try{
			GregorianCalendar cal = new GregorianCalendar();
			
			String data1 = "";
			if(data2.equals("dia")){
				cal.add(Calendar.DATE, -1);
				data1 = String.valueOf(new Timestamp(cal.getTimeInMillis()));
			}else if(data2.equals("sem")){
				cal.add(Calendar.WEEK_OF_YEAR, -1);
				data1 = String.valueOf(new Timestamp(cal.getTimeInMillis()));
			}else if(data2.equals("mes")){
				cal.add(Calendar.MONTH, -1);
				data1 = String.valueOf(new Timestamp(cal.getTimeInMillis()));
			}
			
			cal = new GregorianCalendar();
			data2 = String.valueOf(new Timestamp(cal.getTimeInMillis()));

			grafico(tipo, data1, data2);
			
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
	private void grafico(String tipo, String data1, String data2){
		try{
			VARIAVEIS var = retornaVAR(tipo);
			
			if(var == VARIAVEIS.DIRECAOVENTO){
				List<DirecaoVento> lista = dao.mediaDirecao(data1, data2);
				
				out.print("[");
				int k = 0;
				for(DirecaoVento obj: lista){
						
					out.print(
					"{" +
						"\"direcao\": \"" + obj.getDirecao() + "\", " +
						"\"quantidade\": \"" + obj.getQuantidade() + "\" " +
					"}");
					k++;
					if(k < lista.size()) out.print(", ");
				}
				out.print("]");
			}else{
				List<Leitura> lista = dao.grafico(var, data1, data2);
	
				if(lista.size() == 0)
					lista = dao.grafico(var);
				
				out.print("[");
				int k = 0;
				for(Leitura obj: lista){
					String principal = retornaPrincipal(var, obj);
					
					String[] data = obj.getDataString().split("/");
					String[] hora = obj.getHora().split(":");
				
					out.print(
					"{" +
						"\"ano\": \"" + data[2] + "\", " +
						"\"mes\": \"" + data[1] + "\", " +
						"\"dia\": \"" + data[0] + "\", " +
						"\"hora\": \"" + hora[0] + "\", " +
						"\"minuto\": \"" + hora[1] + "\", " +
						"\"segundo\": \"" + hora[2] + "\", " +
						"\"principal\": \"" + principal + "\"" +
					"}");
					k++;
					if(k < lista.size()) out.print(", ");
				}
				out.print("]");
			}
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
	private void getDataHora(String data1){
		try{
			GregorianCalendar cal = new GregorianCalendar();
			
			Leitura leitura = new Leitura();
			Leitura leitura2 = new Leitura();
			
			leitura2.setData(cal);
			
			cal = new GregorianCalendar();
			if(data1.equals("dia")){
				cal.add(Calendar.DATE, -1);
			}else if(data1.equals("sem")){
				cal.add(Calendar.WEEK_OF_YEAR, -1);
			}else if(data1.equals("mes")){
				cal.add(Calendar.MONTH, -1);
			}

			leitura.setData(cal);

//			out.print("[");
			out.print(
			"{" +
				"\"dataMin\": \"" + leitura.getDataString() + " " + leitura.getHora() + "\", " +
				"\"dataMax\": \"" + leitura2.getDataString() + " " + leitura2.getHora() + "\" " +
			"}");
//			out.print("]");
		}catch(Exception e){
			e.printStackTrace();
		}
	}
}
