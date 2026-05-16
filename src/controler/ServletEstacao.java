package controler;

import java.io.IOException;
//import java.io.PrintWriter;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
//import javax.servlet.http.HttpSession;

import dao.DaoEstacao;
import modelo.Estacao;

@WebServlet("/Estacao")
public class ServletEstacao extends HttpServlet {
	private static final long serialVersionUID = 1L;
     
    public ServletEstacao() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) {
		doPost(request, response);
	}
	
	private HttpServletRequest request;
	private HttpServletResponse response;
//	private HttpSession session;
	private PrintWriter out;
	private DaoEstacao dao = new DaoEstacao();

	protected void doPost(HttpServletRequest request, HttpServletResponse response) {
		try{
			this.request = request;
			this.response = response;
//			this.session = request.getSession();
			this.out = response.getWriter();
			
			String acao = request.getParameter("acao");
			if(acao != null){
				if(acao.equals("cadastrar")){
					this.cadastrar();
				}else if(acao.equals("listar")){
					this.listar();
				}else if(acao.equals("consultar")){
					this.consultar(request.getParameter("id"));
				}else if(acao.equals("desativar")){
					this.desativar(request.getParameter("id"));
				}else if(acao.equals("atualizar")){
					this.atualizar();
				}
			}
		}catch(Exception ioe){}
	}

	private void atualizar() {
		try {
			Estacao e = dao.selecionar(Integer.parseInt(request.getParameter("id")));
			e.setNomeLocal(request.getParameter("nome"));
			e.setDescLocal(request.getParameter("descricao"));
			e.setAltitude(Float.parseFloat(request.getParameter("altitude")));
			e.setLatitude(request.getParameter("latitude"));
			e.setLongitude(request.getParameter("longitude"));
			dao.alterar(e);
			response.sendRedirect(request.getContextPath() + "/index.jsp");
		} catch (IOException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}

	}

	private void desativar(String id) {
		try {
			Estacao e = dao.selecionar(Integer.parseInt(id));
			e.setEstado(false);
			dao.desativar(e);
			response.sendRedirect(request.getContextPath() + "/index.jsp");
		} catch (IOException e1) {
			e1.printStackTrace();
		}

	}

	private void consultar(String id) {
		Estacao e = dao.selecionar(Integer.parseInt(id));
		out.print("{" +
					"\"id\": " + e.getId() + ", " +
					"\"local\": \"" + e.getNomeLocal() + "\"," +
					"\"descricao\": \"" + e.getDescLocal() + "\", " +
					"\"altitude\": " + e.getAltitude() + ", " +
					"\"latitude\": \"" + e.getLatitude() + "\", " +
					"\"longitude\": \"" + e.getLongitude() + "\"" +
				"}");
	}

	private void listar() {
		out.print("[");
		int k = 0;
		List<Estacao> estacoes = dao.listar();
		for(Estacao obj: estacoes){			
			out.print(
			"{" +
				"\"id\": " + obj.getId() + ", " +
				"\"local\": \"" + obj.getNomeLocal() + "\"" +
				
			"}");
			k++;
			if(k < estacoes.size()) out.print(", ");
		}
		out.print("]");
	}

	private void cadastrar() {
		try {
			Estacao e = new Estacao();
			e.setNomeLocal(request.getParameter("nome"));
			if(request.getParameter("descricao") != null && !request.getParameter("descricao").equals("")){
				e.setDescLocal(request.getParameter("descricao"));
			}else{
				e.setDescLocal("Não há");
			}
			e.setAltitude(Float.parseFloat(request.getParameter("altitude")));
			e.setLatitude(request.getParameter("latitude"));
			e.setLongitude(request.getParameter("longitude"));
			dao.inserir(e);
//			session.setAttribute("listUsuarios", dao.listar());
			response.sendRedirect(request.getContextPath() + "/index.jsp");
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	

}
