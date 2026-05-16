package controler;

import java.io.IOException;
import java.io.PrintWriter;
//import java.io.PrintWriter;
import java.util.List;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.DaoUsuario;
import modelo.Usuario;

@WebServlet("/Usuario")
public class ServletUsuario extends HttpServlet {
	private static final long serialVersionUID = 1L;
    
	protected void doGet(HttpServletRequest request, HttpServletResponse response) {
		doPost(request, response);
	}
	
	private HttpServletRequest request;
	private HttpServletResponse response;
	private HttpSession session;
	private PrintWriter out;
	private DaoUsuario dao = new DaoUsuario();

	protected void doPost(HttpServletRequest request, HttpServletResponse response) {
		try{
			this.request = request;
			this.response = response;
			this.session = request.getSession();
			this.out = response.getWriter();
			
			String acao = request.getParameter("acao");
			if(acao != null){
				if(acao.equals("cadastrar")){
					this.cadastrar();
				}else if(acao.equals("logar")){
					this.logar();
				}else if(acao.equals("deslogar")){
					this.deslogar();
				}else if(acao.equals("checar")){
					this.checar();
				}else if(acao.equals("listar")){
					this.listar();
				}else if(acao.equals("excluir")){
					this.excluir();
				}else if(acao.equals("editar")){
					String tipo = request.getParameter("tipo");

					if(tipo == null){
						int id = Integer.parseInt(request.getParameter("id"));
						this.editar(id);
					}else{
						this.editar(tipo);
					}
				}else if(acao.equals("atualizar")){
					this.atualizar();
				}
			}
//		}catch(ServletException se){
		}catch(IOException ioe){}
	}
	
	private void logar(){
		try{
			String login = request.getParameter("login");
			String senha = request.getParameter("senha");
			
			Usuario logado = dao.selecionar(login);

			if(logado.getSenha().equals(logado.cript(senha))){
				session.setAttribute("usuario", logado);
				session.setAttribute("mensagem", "Bem Vindo " + logado.getNome());
			}else{
				session.setAttribute("mensagem", "Erro no Login");
			}
			
		}catch(Exception e){
			session.setAttribute("mensagem", "Erro no Login");
			e.printStackTrace();
		}finally{
			try {
				response.sendRedirect("index.jsp");
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}
	
	private void deslogar(){
		try{
			session.setAttribute("usuario", null);
			response.sendRedirect("index.jsp");
		}catch(Exception e){
			e.printStackTrace();
		}
	}

	private void cadastrar() {
		try {
			Usuario logado = (Usuario) session.getAttribute("usuario");
			
			Usuario u = new Usuario();
			
			u.setNome(request.getParameter("nome"));
			
			String tipo = request.getParameter("tipo");
			if(logado != null && logado.getTipo() == Usuario.Tipo.ADM && tipo.equals("ADM")){
				u.setTipo(tipo);
			}else{
				u.setTipo("COMUM");
			}
			
			u.setEmail(request.getParameter("email"));
			u.setLogin(request.getParameter("login"));
			u.setSenha(request.getParameter("senha"));
			
			dao.inserir(u);
			
//			session.setAttribute("listUsuarios", dao.listar());
			
			response.sendRedirect(request.getContextPath() + "/index.jsp");
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	private void checar(){
		try{
			Usuario logado = (Usuario) session.getAttribute("usuario");
			
			if(logado.getTipo() == Usuario.Tipo.ADM)
				out.print("ADM");
			else
				out.print("COMUM");
		}catch(Exception e){
			e.printStackTrace();
		}
	}

	private void listar() {
		out.print("[");
		int k = 0;
		List<Usuario> usuarios = dao.listar();
		for(Usuario obj: usuarios){			
			out.print(
			"{" +
				"\"id\": " + obj.getId() + ", " +
				"\"nome\": \"" + obj.getNome() + "\"," +
				"\"email\": \"" + obj.getEmail() + "\"," +
				"\"login\": \"" + obj.getLogin() + "\"," +
				"\"tipo\": \"" + obj.getTipo() + "\"" +
			"}");
			k++;
			if(k < usuarios.size()) out.print(", ");
		}
		out.print("]");
	}
	
	private void editar(String tipo){
		try{
			session.removeAttribute("editado");
			Usuario editado = new Usuario();
			
			if(tipo.equals("perfil")){
				editado = (Usuario) session.getAttribute("usuario");
			}
			
			session.setAttribute("editado", editado);
			out.print ("formUsuario");
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
	private void editar(int id){
		try{
			session.removeAttribute("editado");
			Usuario editado = dao.selecionar(id);
			
			session.setAttribute("editado", editado);
			out.print ("formUsuario");
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
	private void atualizar(){
		try{
			session.removeAttribute("editado");
			
			Usuario logado = (Usuario) session.getAttribute("usuario");
			
			int id = Integer.parseInt(request.getParameter("id"));
			Usuario editado = dao.selecionar(id);
			
			editado.setNome(request.getParameter("nome"));
			
			String tipo = request.getParameter("tipo");
			if(logado != null && logado.getTipo() == Usuario.Tipo.ADM && tipo.equals("ADM")){
				editado.setTipo(tipo);
			}else{
				editado.setTipo("COMUM");
			}
			
			editado.setEmail(request.getParameter("email"));
			editado.setLogin(request.getParameter("login"));
			editado.setSenha(request.getParameter("senha"));
			
			dao.alterar(editado);
			
			response.sendRedirect(request.getContextPath() + "/index.jsp");
		}catch(Exception e){
			e.printStackTrace();
		}
	}

	private void excluir() {
		Usuario u = dao.selecionar(Integer.parseInt(request.getParameter("id")));
		dao.deletar(u.getId());
	}
}