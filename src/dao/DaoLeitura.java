package dao;

import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.GregorianCalendar;
import java.util.List;

import modelo.DirecaoVento;
import modelo.Estacao;
import modelo.Leitura;
import modelo.VARIAVEIS;

public class DaoLeitura extends Dao {
	public enum TipoLeitura{
		LeituraMedia,
		LeituraBruta;
	}
	
	private final String TABELA;
	private final String PARAMETROS = "DHT11temp, BMP180temp, "
			+ "velocidadeVento, direcaoVento, pressaoAbsoluta, pressaoRelativa, "
			+ "volumeChuva, umidade, pontoOrvalho, dataHora, idEstacao";
	private final String ASTERISCO = "id, " + PARAMETROS;
	
	public DaoLeitura(TipoLeitura tabela){
		TABELA = String.valueOf(tabela);
	}
	
	private void preparar(Leitura leitura){
		try {
			pst.setFloat(1, leitura.getDHT11temp());
			pst.setFloat(2, leitura.getBMP180temp());
			pst.setFloat(3, leitura.getVelocidadeVento());
			pst.setString(4, leitura.getDirecaoVento());
			pst.setFloat(5, leitura.getPressaoAbsoluta());
			pst.setFloat(6, leitura.getPressaoRelativa());
			pst.setFloat(7, leitura.getVolumeChuva());
			pst.setFloat(8, leitura.getUmidade());
			pst.setFloat(9, leitura.getPontoOrvalho());
			pst.setTimestamp(10, new Timestamp(leitura.getData().getTimeInMillis()));
			pst.setInt(11, leitura.getEstacao().getId());
		} catch (Exception e) {
			System.out.println("Erro ao inserir: " + e.getMessage());
		}
	}
	
	public void inserir(Leitura leitura){
		try {
			pst = abreConexao().prepareStatement(
					"INSERT INTO " + TABELA + " (" + PARAMETROS + ") VALUES (" + values(PARAMETROS) + ")",
					Statement.RETURN_GENERATED_KEYS);
			
			preparar(leitura);
			
			pst.executeUpdate();
		} catch (Exception e) {
			System.out.println("Erro ao inserir: " + e.getMessage());
		} finally {
			fechar(pst);
		}
	}
	
	private void carregar(Leitura leitura, ResultSet rs){
		try {
			leitura.setId(rs.getInt("id"));
			leitura.setDHT11temp(rs.getFloat("DHT11temp"));
			leitura.setBMP180temp(rs.getFloat("BMP180temp"));
			leitura.setVelocidadeVento(rs.getFloat("velocidadeVento"));
			leitura.setDirecaoVento(rs.getString("direcaoVento"));
			leitura.setPressaoAbsoluta(rs.getFloat("pressaoAbsoluta"));
			leitura.setPressaoRelativa(rs.getFloat("pressaoRelativa"));
			leitura.setVolumeChuva(rs.getFloat("volumeChuva"));
			leitura.setUmidade(rs.getFloat("umidade"));
			leitura.setPontoOrvalho(rs.getFloat("pontoOrvalho"));
			
			GregorianCalendar cal = new GregorianCalendar();
			cal.setTime(rs.getTimestamp("dataHora"));
			leitura.setData(cal);

			DaoEstacao daoE = new DaoEstacao();
			leitura.setEstacao(daoE.selecionar(rs.getInt("idEstacao")));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public Leitura selecionar(int id){
		Leitura leitura = new Leitura();
		
		try {
			stm = abreConexao().createStatement();
			rs = stm.executeQuery("SELECT " + ASTERISCO + " FROM " + TABELA + " WHERE id = " + id);
			
			while (rs.next()) {
				carregar(leitura, rs);
			}
		} catch (Exception e) {
			System.out.println("Erro ao consultar: " + e.getMessage());
		} finally {
			fechar(stm);
		}
		
		return leitura;
	}
	
	public List<Leitura> listar(){
		List<Leitura> lista = new ArrayList<Leitura>();
		
		try {
			stm = abreConexao().createStatement();
			rs = stm.executeQuery("SELECT " + ASTERISCO + " FROM " + TABELA + " ORDER BY id");
			
			while (rs.next()) {
				Leitura leitura = new Leitura();
				carregar(leitura, rs);
				lista.add(leitura);
			}
		} catch (Exception e) {
			System.out.println("Erro ao consultar: " + e.getMessage());
		} finally {
			fechar(stm);
		}
		
		return lista;
	}
	
	public List<Leitura> listar(String i, String f){
		List<Leitura> lista = new ArrayList<Leitura>();
		
		try {
			stm = abreConexao().createStatement();
			rs = stm.executeQuery("SELECT " + ASTERISCO + " FROM " + TABELA + " ORDER BY id DESC LIMIT 100");
			
			while (rs.next()) {
				Leitura leitura = new Leitura();
				carregar(leitura, rs);
				lista.add(leitura);
			}
		} catch (Exception e) {
			System.out.println("Erro ao consultar: " + e.getMessage());
		} finally {
			fechar(stm);
		}
		
		return lista;
	}
	
	public void alterar(Leitura leitura) {
		try {
			pst = abreConexao().prepareStatement(
					"UPDATE " + TABELA + " SET " + sets(PARAMETROS) + " WHERE id = ?");
			
			preparar(leitura);
			pst.setInt(12, leitura.getId());
			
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
				System.out.println("LeituraBruta excluída!");
			else
				System.out.println("Não encontrado.");
		} catch (Exception e) {
			System.out.println("Erro ao excluir: " + e.getMessage());
		} finally {
			fechar(stm);
		}
	}
	
	/* NOVOS MÉTODOS  */
	public Leitura selecionarUltimo(){
		Leitura leitura = new Leitura();
		
		try {
			stm = abreConexao().createStatement();
			rs = stm.executeQuery("SELECT " + ASTERISCO + " FROM " + TABELA + " WHERE id = (SELECT MAX(id) FROM " + TABELA +");");
			//Seleciona aleatoriamente
			//rs = stm.executeQuery("SELECT " + ASTERISCO + " FROM " + TABELA + " OFFSET RANDOM()*(SELECT COUNT(*) FROM " + TABELA +") LIMIT 1;");
			
			while (rs.next()) {
				carregar(leitura, rs);
			}
		} catch (Exception e) {
			System.out.println("Erro ao consultar: " + e.getMessage());
		} finally {
			fechar(stm);
		}
		
		return leitura;
	}
	
	public List<Leitura> selecionarUltimos6(){
		List<Leitura> lista = new ArrayList<Leitura>();
		
		try {
			stm = abreConexao().createStatement();
			rs = stm.executeQuery("SELECT " + ASTERISCO + " FROM " + TABELA + " ORDER BY id DESC LIMIT 6;");
			//Seleciona aleatoriamente
//			rs = stm.executeQuery("SELECT " + ASTERISCO + " FROM " + TABELA + " OFFSET RANDOM()*(SELECT COUNT(* FROM " + TABELA +") LIMIT 6;");
			
			while (rs.next()) {
				Leitura leitura = new Leitura();
				carregar(leitura, rs);
				lista.add(leitura);
			}
		} catch (Exception e) {
			System.out.println("Erro ao consultar: " + e.getMessage());
		} finally {
			fechar(stm);
		}
		
		return lista;
	}
	
	private void carregaLeitura(Leitura leitura, VARIAVEIS var, ResultSet rs){
		try{
			GregorianCalendar cal = new GregorianCalendar();
			cal.setTime(rs.getTimestamp("dataHora"));
			leitura.setData(cal);
			
			if(var == VARIAVEIS.TEMPERATURA){
				leitura.setDHT11temp(rs.getFloat(var.sensor));
				leitura.setBMP180temp(rs.getFloat(var.sensorAux));
			}else if(var == VARIAVEIS.VELOCIDADEVENTO)
				leitura.setVelocidadeVento(rs.getFloat(var.sensor));
			else if(var == VARIAVEIS.DIRECAOVENTO)
				leitura.setDirecaoVento(rs.getString(var.sensor));
			else if(var == VARIAVEIS.PRESSAOABSOLUTA)
				leitura.setPressaoAbsoluta(rs.getFloat(var.sensor));
			else if(var == VARIAVEIS.PRESSAORELATIVA)
				leitura.setPressaoRelativa(rs.getFloat(var.sensor));
			else if(var == VARIAVEIS.VOLUMECHUVA)
				leitura.setVolumeChuva(rs.getFloat(var.sensor));
			else if(var == VARIAVEIS.UMIDADE)
				leitura.setUmidade(rs.getFloat(var.sensor));
			else if(var == VARIAVEIS.PONTOORVALHO)
				leitura.setPontoOrvalho(rs.getFloat(var.sensor));
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
	public List<Leitura> grafico(VARIAVEIS var){
		return (grafico(var, "", ""));
	}
	
	public List<Leitura> grafico(VARIAVEIS var, String data1, String data2){
		List<Leitura> lista = new ArrayList<>();
		
		try{
			stm = abreConexao().createStatement();
			
			String tipo = var.sensor;
			if(var == VARIAVEIS.TEMPERATURA)
				tipo += ", " + var.sensorAux;
			
			if(data1.equals("")){
				rs = stm.executeQuery("SELECT dataHora, " + tipo + " FROM " + TABELA + " ORDER BY dataHora DESC LIMIT 50;");
				//Seleciona aleatoriamente
//				rs = stm.executeQuery("SELECT data, " + tipo + " FROM " + TABELA + " OFFSET RANDOM()*(SELECT COUNT(*) FROM " + TABELA +") LIMIT 50;");
			}else{
				rs = stm.executeQuery("SELECT dataHora, " + tipo + " FROM " + TABELA + ""
						+ " WHERE dataHora BETWEEN '" + data1 + "' AND '" + data2 + "'"
						+ " ORDER BY dataHora DESC");
				
			}
					
			while (rs.next()) {
				Leitura leitura = new Leitura();

				carregaLeitura(leitura, var, rs);
				
				lista.add(leitura);
			}
		}catch(Exception e){
			System.out.println("Erro ao consultar: " + e.getMessage());
			e.printStackTrace();
		}finally{
			fechar(stm);
		}
		
		return lista;
	}
	
	public List<Leitura> mediaDiaria(){
		return (mediaDiaria("", "", null));
	}
	
	public List<Leitura> mediaDiaria(String data1, String data2, Estacao e){
		List<Leitura> lista = new ArrayList<Leitura>();
		
		try {
			stm = abreConexao().createStatement();
			
			String query = "SELECT AVG(DHT11temp) AS DHT11temp ,"
					 + " AVG(BMP180temp) AS BMP180temp,"
					 + " AVG(velocidadeVento) AS velocidadeVento,"
					 + " AVG(pressaoAbsoluta) AS pressaoAbsoluta,"
					 + " AVG(pressaoRelativa) AS pressaoRelativa,"
					 + " AVG(volumeChuva) AS volumeChuva,"
					 + " AVG(umidade) AS umidade,"
					 + " AVG(pontoOrvalho) AS pontoOrvalho,"
					 + " to_char(dataHora, 'yyyy-MM-DD') AS dataHora"
					 + " FROM LeituraBruta lb";
			
			if(!data1.equals("")){
				query += " WHERE lb.dataHora BETWEEN '" + data1 + "' AND '" + data2 + "' AND idEstacao = " + e.getId();
			}
			
			query += " GROUP BY to_char(dataHora, 'yyyy-MM-DD')";
			
			if(data1.equals("")) query += " LIMIT 30";

			rs = stm.executeQuery(query);
			
			while (rs.next()) {
				Leitura leitura = new Leitura();
				
				carregar(leitura, rs);
				
				lista.add(leitura);
			}
		} catch (Exception ex) {
			System.out.println("Erro ao consultar: " + ex.getMessage());
		} finally {
			fechar(stm);
		}
		
		return lista;
	}

	public List<DirecaoVento> mediaDirecao() {
		return (mediaDirecao("", ""));
	}
	
	public List<DirecaoVento> mediaDirecao(String data1, String data2){
		List<DirecaoVento> lista = new ArrayList<DirecaoVento>();
		
		try {
			stm = abreConexao().createStatement();
			String query = "SELECT direcaoVento, COUNT(direcaoVento) AS quantidade"
					+ " FROM LeituraBruta";
			
			if(!data1.equals(""))
				query += " WHERE dataHora BETWEEN '" +  data1 + "' AND '" + data2 + "'";

			query += " GROUP BY direcaoVento";
			
			if(data1.equals(""))
				query += " LIMIT 50";
			
			rs = stm.executeQuery(query);
			
			while (rs.next()) {
				DirecaoVento relatorio = new DirecaoVento();
				
				relatorio.setDirecao(rs.getString("direcaoVento"));
				relatorio.setQuantidade(rs.getInt("quantidade"));
				
				lista.add(relatorio);
			}
		}catch(Exception e){}
			
		return lista;
	}
	
//------------------------------------------------------------------------------	
//	MÁXIMA, MÍNIMA, ETC
//------------------------------------------------------------------------------	
	public Leitura leituraGet(int minutos, String SENSOR, boolean getmax){
//		Para usar esta função, SENSOR deve ser exatamente igual ao nome do campo da tabela referente ao sensor,
//		e o valor do sensor deve ser compatível com o tipo Double.
//		O retorno desta função é:
//			getmax = true: 	a leitura mais alta obtida nos últimos X minutos.
//			getmax = false: a leitura mais baixa obtida nos últimos X minutos.		
//		Alterar getmax alterará a string ASCDESC.
		//double sensorMax = 0D;
		String ASCDESC = getmax ? "DESC" : "ASC";
		Leitura leitura = new Leitura();
		
		//editar para alterar o nome do campo de timestamp, no momento utilizando "datahora"
		String DATAHORA = "datahora";
		
		try {
//		A seguinte SELECT
//			SELECT datahora FROM leiturabruta ORDER BY datahora DESC LIMIT 1
//		Tem por fim determinar a última leitura feita, para fins de comparação.
//		Neste caso, determinar as leituras que fazem parte do intervalo (Última leitura)-(Minutos de intervalo)
			
			stm = abreConexao().createStatement();
			rs = stm.executeQuery("SELECT " + ASTERISCO + " FROM " + TABELA + " WHERE " + DATAHORA + 
					" >= (SELECT "+ DATAHORA + " FROM " + TABELA + " ORDER BY " + DATAHORA + 
					" DESC LIMIT 1) - \'"+ minutos +" minute\'::INTERVAL ORDER BY " + SENSOR + " " + ASCDESC + " LIMIT 1");
// Baseado na seguinte query:
//			SELECT bmp180temp FROM leiturabruta WHERE datahora >= 
//			(SELECT datahora FROM leiturabruta ORDER BY datahora DESC LIMIT 1) - 
//			'1 day'::INTERVAL ORDER BY bmp180temp ASC LIMIT 1
			while (rs.next()) {
				//sensorMax = rs.getFloat(SENSOR);
				carregar(leitura, rs);
			}
		} catch (Exception e) {
			System.out.println("Erro ao consultar: " + e.getMessage());
		} finally {
			fechar(stm);
		}
		//arrendondar número pra 1 casa após a vírgula
		//sensorMax = (Math.floor(sensorMax * 10))/10;
		return leitura;
	}
//	função sensorGet refeita baseada no leituraGet, anteriormente chamado de sensorGet
	public double sensorGet(int minutos, String SENSOR, boolean getmax){
		Leitura leitura = leituraGet(minutos,SENSOR,getmax);
		double retorno = 0d;
		switch(SENSOR){
		case "bmp180temp":
			retorno = leitura.getBMP180temp();
			break;
		case "temperatura":
			retorno = leitura.getTemperatura();
			break;
		case "umidade":
			retorno = leitura.getUmidade();
			break;
		case "velocidadevento":
			retorno = leitura.getVelocidadeVento();
			break;
		default:
			System.err.println("ERRO: sensorGet - String inválida repassada como argumento!");
			retorno = -273d;
			break;
		}
		
//		a função roundhouse() arredonda o float para que tenha apenas uma casa após a vírgula.
		return roundhouse(retorno);
	}
//	Com a função principal acima, podemos reduzir as posteriores.	
//  as funções leituraMax e leituraMin são similares as sensorMax e sensorMin, respectivamente,
//	com a diferença que as primeiras retornam um objeto do tipo Leitura e as posteriores retornam
//	apenas o valor float correspondente.
//	Isto foi feito com o objetivo de ser possível obter as datas.
	
	public Leitura leituraMax(int minutos, String sensor){
		return leituraGet(minutos, sensor, true);
	}
	
	public Leitura leituraMin(int minutos, String sensor){
		return leituraGet(minutos, sensor, false);
	}
	
	public double sensorMax(int minutos, String sensor){
		return sensorGet(minutos, sensor, true);
	}
	
	public double sensorMin(int minutos, String sensor){
		return sensorGet(minutos, sensor, false);
	}
	
	public double tempMinima(){
		return sensorMin(1440,"bmp180temp"); //1440m = 1d
	}
	
	public double tempMaxima(){
		return sensorMax(1440,"bmp180temp"); //1440m = 1d
	}
//	retorna a leitura completa do momento contendo a temperatura mínima
	public Leitura leituraTempMinima(){
		return leituraMin(1440,"bmp180temp");
	}
//	retorna a leitura completa do momento contendo a temperatura máxima	
	public Leitura leituraTempMaxima(){
		return leituraMax(1440,"bmp180temp");
	}
	
	public double ventoMax(int minutos){
		return sensorMax(minutos,"velocidadevento");
	}
	
	//função que retorna um float arredondado com uma casa da vírgula.
	//quanto ao nome da função e não se utilizar funções de formatação, me processe.
	public double roundhouse(double x){
		return (Math.floor(x * 10))/10;
	}
	
	
/*	
 	/*
 	 *  Abaixo código original de tempMinima e tempMaxima antes da epifania que criou a função sensorGet e derivadas
 	 *
  
	public double tempMinima(){
		double tempMin = 0D;
		//editar para alterar o sensor pra esta leitura
		String SENSOR = "bmp180temp";
		String DATAHORA = "datahora";
		
		try {
			stm = abreConexao().createStatement();
			rs = stm.executeQuery("SELECT " + SENSOR + " FROM " + TABELA + " WHERE " + DATAHORA + 
					" >= (SELECT "+ DATAHORA + " FROM " + TABELA + " ORDER BY " + DATAHORA + 
					" DESC LIMIT 1) - \'1 day\'::INTERVAL ORDER BY " + SENSOR + " ASC LIMIT 1");
		
//			  	SELECT bmp180temp FROM leiturabruta WHERE datahora >= 
//			 	(SELECT datahora FROM leiturabruta ORDER BY datahora ASC LIMIT 1) - 
//			 	'1 day'::INTERVAL ORDER BY bmp180temp ASC LIMIT 1
			
			while (rs.next()) {
				tempMin = rs.getFloat("bmp180temp");
			}
		} catch (Exception e) {
			System.out.println("Erro ao consultar: " + e.getMessage());
		} finally {
			fechar(stm);
		}
		
		//arrendondar número pra 1 casa após a vírgula
		
		tempMin = (Math.floor(tempMin * 10))/10;
		
		return tempMin;
	}
	
	public double tempMaxima(){
		double tempMax = 0D;
		//editar para alterar o sensor pra esta leitura
		String SENSOR = "bmp180temp";
		String DATAHORA = "datahora";
		
		try {
			stm = abreConexao().createStatement();
			rs = stm.executeQuery("SELECT " + SENSOR + " FROM " + TABELA + " WHERE " + DATAHORA + 
					" >= (SELECT "+ DATAHORA + " FROM " + TABELA + " ORDER BY " + DATAHORA + 
					" DESC LIMIT 1) - \'1 day\'::INTERVAL ORDER BY " + SENSOR + " DESC LIMIT 1");
//			SELECT bmp180temp FROM leiturabruta WHERE datahora >= 
//			(SELECT datahora FROM leiturabruta ORDER BY datahora DESC LIMIT 1) - 
//			'1 day'::INTERVAL ORDER BY bmp180temp ASC LIMIT 1
			while (rs.next()) {
				tempMax = rs.getFloat("bmp180temp");
			}
		} catch (Exception e) {
			System.out.println("Erro ao consultar: " + e.getMessage());
		} finally {
			fechar(stm);
		}
		
		//arrendondar número pra 1 casa após a vírgula
		
		tempMax = (Math.floor(tempMax * 10))/10;
		
		return tempMax;
	}
	
*/	
}