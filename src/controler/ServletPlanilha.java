package controler;

import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.GregorianCalendar;
import java.util.List;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.axis.CategoryAxis;
import org.jfree.chart.labels.PieSectionLabelGenerator;
import org.jfree.chart.labels.StandardCategoryItemLabelGenerator;
import org.jfree.chart.labels.StandardPieSectionLabelGenerator;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.plot.PiePlot;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.plot.SpiderWebPlot;
import org.jfree.data.category.CategoryDataset;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.data.general.DefaultPieDataset;
//import org.jfree.data.statistics.HistogramDataset;
//import org.jfree.data.statistics.HistogramType;

import com.itextpdf.awt.DefaultFontMapper;
import com.itextpdf.text.Document;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.pdf.PdfContentByte;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfTemplate;
import com.itextpdf.text.pdf.PdfWriter;

import dao.DaoEstacao;
import dao.DaoLeitura;
import dao.DaoLeitura.TipoLeitura;
import modelo.DirecaoVento;
import modelo.Estacao;
import modelo.Leitura;

@WebServlet("/Planilha")
public class ServletPlanilha extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final int VARIABLES = 16;
    private static final String[] direcao = {
		"NORTE", "NORTE-NORDESTE", "NORDESTE", "LESTE-NORDESTE", "LESTE", "LESTE-SUDESTE", 
		"SUDESTE", "SUL-SUDESTE", "SUL", "SUL-SUDOESTE", "SUDOESTE", "OESTE-SUDOESTE", 
		"OESTE", "OESTE-NOROESTE", "NOROESTE", "NORTE-NOROESTE"};
	
    public ServletPlanilha() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) {
		doPost(request, response);
	}
	
//	private HttpSession session;
	private DaoEstacao daoE = new DaoEstacao();
    private DaoLeitura dao = new DaoLeitura(TipoLeitura.LeituraBruta);
	private HttpServletResponse response;
	
	protected synchronized void doPost(HttpServletRequest request, HttpServletResponse response) {
		try{
//			this.session = request.getSession();

			String acao = request.getParameter("acao");
			if(acao != null){
				if(acao.equals("gerarPlanilha")){
					this.planilha(request, response);					
				}
			}
		}catch(Exception e){}
	}

	private void planilha(HttpServletRequest request, HttpServletResponse response) throws IOException {
		String inicio = request.getParameter("inicio");
		Estacao e = daoE.selecionar(Integer.parseInt(request.getParameter("estacao")));
		String fim = request.getParameter("fim");
		String arquivo = request.getParameter("arquivo");
		String sensores[] = request.getParameterValues("sensores[]");
		Integer tipo = Integer.parseInt(request.getParameter("tipo"));
		this.response = response;
		//2016-11-20
		String[] data1 = inicio.split("-");
		String[] data2 = fim.split("-");
		
		GregorianCalendar cal = new GregorianCalendar(Integer.parseInt(data1[0]), (Integer.parseInt(data1[1]) - 1), Integer.parseInt(data1[2]));
		inicio = String.valueOf(new Timestamp(cal.getTimeInMillis()));
		
		cal = new GregorianCalendar(Integer.parseInt(data2[0]), (Integer.parseInt(data2[1]) -1), Integer.parseInt(data2[2]));
		fim = String.valueOf(new Timestamp(cal.getTimeInMillis()));
		
		List<Leitura> leitura = dao.mediaDiaria(inicio, fim, e);
		System.out.println(leitura);
//		List<Leitura> leitura = dao.mediaDiaria();

		if(tipo == 1){
			int tipoGrafico = Integer.parseInt(request.getParameter("tipoGraph"));
			List<JFreeChart> charts = gerar(tipoGrafico, leitura, sensores);
			grafico(charts, 850, 400, 
					"/usr/local/apache-tomcat-8.0.38/webapps/estacao/planilhas/graph.pdf");
//			grafico(charts, 850, 400, "/var/www/html/planilhas/graph.pdf");
			
			File f= new File("http://localhost:8080/estacao/planilhas/graph.pdf");
			this.download(f);
		}else{
			if(arquivo.equals("ods") || arquivo.equals("xlsx")){
				this.editavel(sensores, leitura, arquivo);
			}else if(arquivo.equals("pdf")){
				this.pdf(sensores, leitura);
			}
		}
	}

	private void pdf(String[] sensores, List<Leitura> leitura) {
		try{
			Document document = new Document(PageSize.A4.rotate());
	        PdfWriter.getInstance(document, new FileOutputStream("/usr/local/apache-tomcat-8.0.38/webapps/estacao/planilhas/planilha.pdf"));
//	        PdfWriter.getInstance(document, new FileOutputStream("/var/www/html/planilhas/planilha.pdf"));
			document.open();
	        
	        /* CRIAÇÃO DA TABELA */
	       PdfPTable table = new PdfPTable(sensores.length);
	        
	        for(int j=0; j<sensores.length; j++){
	        	table.addCell(sensores[j]);
	        }
	       
	        for(int j=0; j<leitura.size(); j++){
	            for(int k=0; k<sensores.length; k++){
	            	if(sensores[k].equals("BMP180temp")){
		            	table.addCell(leitura.get(k).getBMP180temp() + "");
					}else if(sensores[k].equals("umidade")){
						table.addCell(leitura.get(k).getUmidade() + "");
					}else if(sensores[k].equals("pressaoAbsoluta")){
						table.addCell(leitura.get(k).getPressaoAbsoluta() + "");
					}else if(sensores[k].equals("pressaoRelativa")){
						table.addCell(leitura.get(k).getPressaoRelativa() + "");
					}else if(sensores[k].equals("volumeChuva")){
						table.addCell(leitura.get(k).getVolumeChuva() + "");
					}else if(sensores[k].equals("velocidadeVento")){
						table.addCell(leitura.get(k).getVelocidadeVento() + "");
					}else if(sensores[k].equals("direcaoVento")){
						table.addCell(leitura.get(k).getDirecaoVento());
					}else if(sensores[k].equals("pontoOrvalho")){
						table.addCell(leitura.get(k).getPontoOrvalho() + "");
					}
	            }
	        }
	        
	        document.add(table);
	        document.close();
	        
	        File f= new File("http://localhost:8080/estacao/planilhas/planilha.pdf");
			this.download(f);
		}catch(Exception e){}
	}

	private void editavel(String[] sensores, List<Leitura> leitura, String arquivo) {
		HSSFWorkbook workbook = new HSSFWorkbook();
		HSSFSheet firstSheet = workbook.createSheet("Dados");
		FileOutputStream fos = null;
		try{
			fos = new FileOutputStream(new File("/usr/local/apache-tomcat-8.0.38/webapps/estacao/planilhas/dados."+arquivo));
//			fos = new FileOutputStream(new File("/var/www/html/planilhas/dados."+arquivo));
			int i = 0;
			for (Leitura l : leitura) {
				HSSFRow row = firstSheet.createRow(i);
		
				row.createCell(0).setCellValue(l.getId());
				row.createCell(1).setCellValue(l.getDataString());
				
				for(int j=0; j<sensores.length; j++){
					if(sensores[j].equals("BMP180temp")){
						row.createCell(2+j).setCellValue(l.getBMP180temp());
					}else if(sensores[j].equals("umidade")){
						row.createCell(2+j).setCellValue(l.getUmidade());
					}else if(sensores[j].equals("pressaoAbsoluta")){
						row.createCell(2+j).setCellValue(l.getPressaoAbsoluta());
					}else if(sensores[j].equals("pressaoRelativa")){
						row.createCell(2+j).setCellValue(l.getPressaoRelativa());
					}else if(sensores[j].equals("volumeChuva")){
						row.createCell(2+j).setCellValue(l.getVolumeChuva());
					}else if(sensores[j].equals("velocidadeVento")){
						row.createCell(2+j).setCellValue(l.getVelocidadeVento());
					}else if(sensores[j].equals("direcaoVento")){
						row.createCell(2+j).setCellValue(l.getDirecaoVento());
					}else if(sensores[j].equals("pontoOrvalho")){
						row.createCell(2+j).setCellValue(l.getPontoOrvalho());
					}
				}
				i++;
			} // fim do for
			workbook.write(fos);
			workbook.close();
			fos.flush();
			fos.close();
			File f= new File("http://localhost:8080/estacao/planilhas/dados."+arquivo);
			this.download(f);
		}catch(Exception e){
			
		}
	}
	
	private List<JFreeChart> gerar(int tipo, List<Leitura> leitura, String[] sensores){
		List<JFreeChart> charts = new ArrayList<JFreeChart>();
		JFreeChart chart = null;
		List<Float> valores = new ArrayList<Float>();
		for(int i=0; i<sensores.length;i++){
			valores = sensor(leitura, sensores[i]);
			if(tipo == 1){
				chart = barras(valores, sensores[i], leitura);
			}else if(tipo == 2){
				chart = pizza(valores, sensores[i], leitura);
			}else if(tipo == 3){
				//chart = histograma(valores, sensores[i], leitura);
			}else if(tipo == 4){
				chart = linha(valores, sensores[i], leitura);
			}else if(tipo == 5){
				chart = radar(valores, sensores[i], leitura);
			}
			charts.add(chart);
		}
		return charts;
	}
	
	@SuppressWarnings("rawtypes")
	private JFreeChart radar(List<Float> valores, String string, List<Leitura> leitura) {
		DirecaoVento r = new DirecaoVento();
    	List<DirecaoVento> direcoes = dao.mediaDirecao();
    	int total = r.getTotal(direcoes);
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        String rowKey = "Direção do Vento";
        boolean existe = false;
        for (int j = 1; j <= VARIABLES; j++) {
            Comparable colKey = direcao[j-1];
            for(DirecaoVento rdv : direcoes){
            	float media = ((rdv.getQuantidade() * 100) / total);
            	if(rdv.getDirecao().toUpperCase().equals(direcao[j-1])){
            		dataset.addValue(media, rowKey, colKey);
            		existe = true;
            	}
            }
            if(existe == false){
            	dataset.addValue(0, rowKey, colKey);
            }            
            existe = false;
        }
        SpiderWebPlot plot = new SpiderWebPlot(dataset);
        plot.setOutlineVisible(true);
        plot.setLabelGenerator(new StandardCategoryItemLabelGenerator() {
			private static final long serialVersionUID = 1L;
			@Override
            public String generateColumnLabel(CategoryDataset dataset, int col) {
				 DecimalFormat df = new DecimalFormat("#0.000");  
				 
                return dataset.getColumnKey(col) + " (" + df.format(dataset.getValue(0, col)) +")";
            }
        });
        JFreeChart chart = new JFreeChart("Gráfico de Direção do Vento", plot);
        return chart;
	}

	private List<Float> sensor(List<Leitura> leitura, String sensor){
		List<Float> valor = new ArrayList<Float>();
		for(Leitura l : leitura){
			if(sensor.equals("BMP180temp")){
				valor.add(l.getBMP180temp());
			}else if(sensor.equals("umidade")){
				valor.add(l.getUmidade());
			}else if(sensor.equals("pressaoAbsoluta")){
				valor.add(l.getPressaoAbsoluta());
			}else if(sensor.equals("pressaoRelativa")){
				valor.add(l.getPressaoRelativa());
			}else if(sensor.equals("volumeChuva")){
				valor.add(l.getVolumeChuva());
			}else if(sensor.equals("velocidadeVento")){
				valor.add(l.getVelocidadeVento());
			}else if(sensor.equals("pontoOrvalho")){
				valor.add(l.getPontoOrvalho());
			}
		}
		return valor;
	}
	
	private JFreeChart barras(List<Float> valores, String sensor, List<Leitura> leitura) {
		DefaultCategoryDataset dataSet = new DefaultCategoryDataset();
		for(int i=0; i<valores.size();i++){
			dataSet.setValue(valores.get(i), sensor , leitura.get(i).getDataString().substring(0, 5));
		}
		JFreeChart chart = ChartFactory.createBarChart(
				"Valores do sensor " + sensor, "Data", sensor,
				dataSet, PlotOrientation.VERTICAL, false, true, false);
		CategoryPlot p = chart.getCategoryPlot(); 
	    CategoryAxis axis = p.getDomainAxis();	        
	    Font font = new Font("Dialog", Font.PLAIN, 5);
	    axis.setTickLabelFont(font);
		return chart;
	}
	
	private JFreeChart pizza(List<Float> valores, String sensor, List<Leitura> leitura){
		DefaultPieDataset dataSet = new DefaultPieDataset();
		for(int i=0; i<valores.size();i++){
			dataSet.setValue(valores.get(i), valores.get(i));

		}
		JFreeChart chart = ChartFactory.createPieChart(
				"Valores do sensor " + sensor, dataSet, true, true, false);

		PiePlot plot = (PiePlot) chart.getPlot();
		for(int i=0; i<valores.size();i++){
			plot.setExplodePercent(valores.get(i), 0.10);
			plot.setSimpleLabels(true);
		}
		PieSectionLabelGenerator gen = new StandardPieSectionLabelGenerator(
	            "{1} ({2})", new DecimalFormat("0"), new DecimalFormat("0%"));
	        plot.setLabelGenerator(gen);
		return chart;
	}

//	private JFreeChart histograma(List<Float> valores, String sensor, List<Leitura> leitura) {
//		double[] val = new double[valores.size()];
//		for(int i=0; i<valores.size(); i++){
//			val[i] = valores.get(i);
//		}
//		
//		HistogramDataset dataset = new HistogramDataset();
//        dataset.setType(HistogramType.RELATIVE_FREQUENCY);
//        dataset.
//        for(int i=0; i<valores.size(); i++){
//        	dataset.addSeries(leitura.get(i).getDataString(),val, leitura.size());
//        }
//        String plotTitle = "Histograma do sensor " + sensor; 
//        String xaxis = "datas";
//        String yaxis = "valores"; 
//        PlotOrientation orientation = PlotOrientation.VERTICAL; 
//        boolean show = false; 
//        boolean toolTips = false;
//        boolean urls = false; 
//       
//        JFreeChart chart = ChartFactory.createHistogram( plotTitle, xaxis, yaxis, 
//                dataset, orientation, show, toolTips, urls);
//        return chart;	
//   }
//	
	private JFreeChart linha(List<Float> valores, String sensor, List<Leitura> leitura) {
		 DefaultCategoryDataset dataset = new DefaultCategoryDataset();
		 for(int i=0; i<valores.size();i++){
				dataset.addValue(valores.get(i), sensor , leitura.get(i).getDataString());
		 } 
		 JFreeChart chart = ChartFactory.createLineChart(
	 	         "Sensor " + sensor, "Data",sensor,
	 	         dataset, PlotOrientation.VERTICAL, true,true,false);
		 CategoryPlot p = chart.getCategoryPlot(); 
		    CategoryAxis axis = p.getDomainAxis();	        
		    Font font = new Font("Dialog", Font.PLAIN, 7);
		    axis.setTickLabelFont(font);
	      return chart;
	}
	
	@SuppressWarnings("deprecation")
	public static void grafico(List<JFreeChart> charts, int width, int height, String fileName) {
		PdfWriter writer = null;
		Document document = new Document(PageSize.A4.rotate());
		try {
			writer = PdfWriter.getInstance(document, new FileOutputStream(fileName));
			document.open();
			for(JFreeChart jfc : charts){
				PdfContentByte contentByte = writer.getDirectContent();
				PdfTemplate template = contentByte.createTemplate(width, height);
				Graphics2D graphics2d = template.createGraphics(width, height, new DefaultFontMapper());
				Rectangle2D rectangle2d = new Rectangle2D.Double(0, 0, width,height);
				jfc.draw(graphics2d, rectangle2d);
				graphics2d.dispose();
				contentByte.addTemplate(template, 0, 0);
				
				document.newPage();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		document.close();
	}
	
	public void download(File f) throws IOException{
		System.out.println(f.getName());
//		response.setContentType("application/pdf");
//		response.setContentLength((int)f.length());
//		        //response.setContentLength(-1);
//		response.setHeader("Content-Transfer-Encoding", "binary");
//		response.setHeader("Content-Disposition","attachment; filename=\""+f.getName() + "\"");//fileName);
		response.sendRedirect("/estacao/planilhas/" + f.getName());
	}
}