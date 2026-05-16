<%@ page import="modelo.Usuario" %>
<%
	String texto = "Acesso";
	
	Usuario usuario = (Usuario) session.getAttribute("usuario");
	if(usuario != null) texto = usuario.getNome();
%>
<!-- top navigation -->
<div class="top_nav">
	<div class="nav_menu">
		<nav>
			<div class="nav toggle">
				<a id="menu_toggle"><i class="fa fa-bars"></i></a>
			</div>

			<% 
				if(!texto.equals("Acesso")){
			%>
			<ul class="nav navbar-nav navbar-right">
				<li class="">
					<a href="javascript:;" class="dropdown-toggle" data-toggle="dropdown" aria-expanded="false"><%=texto%> 
						<span class="caret"></span>
					</a>
	          		<ul class="dropdown-menu">
	            		<li class="text-center" id="meuPerfil"><a href="#">Configurações</a></li>
	            		<li class="text-center" ><a data-toggle="modal" data-target="#myModal" href="#">Sair</a></li>
			        </ul>
				</li>
			</ul>
			<% }else{ %>
			<ul class="nav navbar-nav navbar-right">
				<li class="">
					<a href="javascript:;" class="user-profile dropdown-toggle" data-toggle="modal" data-target="#myModal"
						aria-expanded="false"> <img src="images/user.png" alt=""><%=texto%>
					</a>
				</li>
			</ul>
			<% }%>
		</nav>
	</div>
</div>
<!-- /top navigation -->


<!-- Modal -->
<div class="modal fade" id="myModal" tabindex="-1" data-backdrop="static" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
	<div class="modal-dialog modal-sm" role="document">
		<div class="modal-content">
			<div class="modal-header">
				<button type="button" class="close" data-dismiss="modal" aria-label="Close">
					<span aria-hidden="true">&times;</span>
				</button>
			</div>
			<div class="modal-body">
			<%
				if(usuario != null){
			%>
				<form class="form-horizontal" role="form"
					action="Usuario" method="POST">
					<h4 class="text-center" >Deseja realmente sair?</h4>
					<!-- Button (Double) -->
					<div class="form-group">
						<div class="col-md-8">
							<input type="hidden" name="acao" value="deslogar" />
							<input type="submit" class="btn btn-danger center-block"
								id="cadPessoa" value="Sair" />
						</div>
					</div>
					
				</form>
			<%}else{ %>
				<jsp:include page="login.jsp" />
				
				<div class="text-center">
					<a class="cadLink" data-dismiss="modal" href="#">Não tem cadastro?</a>
				</div>
				
				<script>
				$(document).ready(function(){
					$(".cadLink").click(function(){
						$("#mahou").load("includes/formUsuario.jsp");
					});
				});
				</script>
			<%}%>
			</div>
			<div class="modal-footer">
				<button type="button" class="btn btn-secondary" data-dismiss="modal">Fechar</button>
			</div>
		</div>
	</div>
</div>