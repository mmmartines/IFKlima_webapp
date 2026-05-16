package controler;

import java.util.List;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
//import javax.servlet.http.HttpSession;

import org.apache.commons.mail.EmailException;
import org.apache.commons.mail.HtmlEmail;

import dao.DaoEstacao;
import dao.DaoLeitura;
import dao.DaoLeitura.TipoLeitura;
import dao.DaoUsuario;
import dao.DaoUsuarioEstacao;
import modelo.Estacao;
import modelo.Leitura;
import modelo.Usuario;
import modelo.UsuarioEstacao;

@WebServlet("/Email")
public class ServletEmail extends HttpServlet {
	private static final long serialVersionUID = 1L;
     
    public ServletEmail() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) {
		doPost(request, response);
	}
	
	private HttpServletRequest request;
//	private HttpServletResponse response;
//	private HttpSession session;
//	private PrintWriter out;
	private DaoEstacao daoE = new DaoEstacao();
	private DaoUsuario daoU = new DaoUsuario();
	private DaoLeitura daoL = new DaoLeitura(TipoLeitura.LeituraBruta);
	private DaoUsuarioEstacao daoUE = new DaoUsuarioEstacao();
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) {
		try{
			this.request = request;
//			this.response = response;
//			this.session = request.getSession();
//			this.out = response.getWriter();
			
			String acao = request.getParameter("acao");
			if(acao != null){
				if(acao.equals("verifica")){
					this.verifica();
				}
			}
		}catch(Exception ioe){}
	}

	public void verifica() {
		try{
			String localEstacao = request.getParameter("estacao");
			Estacao e = daoE.selecionar(localEstacao);
			Leitura l = daoL.selecionarUltimo();
			List<UsuarioEstacao> ue = daoUE.listarUsuarios(e.getId());
			if(e.getId() == l.getEstacao().getId()){
				l.getData();
				//fazer comparação da data atual com a ultima leitura para verificar quanto tempo de demora
				// se for muito roda a função (IFELSE)
				enviarEmail(ue);
			}
		}catch(Exception e){
			System.out.println(e.getMessage());
		}		
	}

	@SuppressWarnings("deprecation")
	private void enviarEmail(List<UsuarioEstacao> lue) throws EmailException {
		for(UsuarioEstacao ue : lue){
			Usuario user = daoU.selecionar(ue.getIdUsuario());
			Estacao e = daoE.selecionar(ue.getIdEstacao());
			HtmlEmail email = new HtmlEmail();
			email.setHostName("smtp.gmail.com"); // o servidor SMTP para envio do e-mail
			email.addTo(user.getEmail(), user.getNome()); //destinatário
			email.setFrom("estacaoiffoz@gmail.com", "IFKlima"); // remetente
			email.setSubject("Alerta de provlemas na estação   " + e.getNomeLocal()); // assunto do e-mail
			email.setMsg("A estacação " + e.getNomeLocal() + " se encontra com problemas de leitura, por favor verifique"
					+ " ou peça para alguém verificar qual é o problema!!!"); //conteudo do e-mail
			email.setAuthentication("estacaoiffoz@gmail.com", "sokkojou");
			email.setSmtpPort(465);
			email.setSSL(true);
			email.setTLS(true);
			email.send(); 
		}
	}
}
