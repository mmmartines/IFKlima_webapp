<%@ page import="modelo.Usuario" %>
<div class="col-md-3 left_col">
	<div class="left_col menuzinho">
		<div class="navbar nav_title" style="border: 0;">
			<a href="" class="site_title"><i class="fa fa-envira"></i> <span>IFKlima</span></a>
		</div>
		<div class="clearfix"></div>
		<br />
		<hr>
		<!-- sidebar menu -->
		<div id="sidebar-menu" class="main_menu_side hidden-print main_menu">
			<div class="menu_section">
				<ul class="nav side-menu">
					<li><a class="link" data-ref="clima"><i
							class="fa fa-cloud"></i> Clima </a></li>
					<li><a class="link" data-ref="saude"><i
							class="fa fa-heartbeat"></i> Informações </a></li>
					<li><a href="#"><i class="fa fa-search"></i> Pesquisas <span
							class="fa fa-chevron-down"></span></a>
						<ul class="nav child_menu">
							<li><a class="link" data-ref="graficos">Gráficos</a></li>
							<li><a class="link" data-ref="planilhas">Planilhas</a></li>
						</ul></li>
				<%
					Usuario usuario = (Usuario) session.getAttribute("usuario");
				
					if(usuario != null){
				%>
					
					<li><a><i class="fa fa-font-awesome"></i> Estações <span
							class="fa fa-chevron-down"></span></a>
						<ul class="nav child_menu">
						<%
							if(usuario.getTipo() == Usuario.Tipo.ADM){
						%>
							<li><a class="link" data-ref="formEstacao">Cadastrar</a></li>
						<%
							}
						%>
						
							<li><a class="link" id="estacoes" data-ref="listEstacao">Listar</a></li>
						</ul></li>
						
					<%
						if(usuario.getTipo() == Usuario.Tipo.ADM){
					%>
					<li><a><i class="fa fa-user"></i> Usuários <span
							class="fa fa-chevron-down"></span></a>
						<ul class="nav child_menu">
							<li><a class="link" data-ref="formUsuario" id="novoUsuario">Novo</a></li>
							<li><a class="link" id="usuarios" data-ref="listUsuario">Listar</a></li>
						</ul></li>
					<%
						}
					%>
				<%}%>
				</ul>
			</div>
		</div>
		<!-- /sidebar menu -->
	</div>
</div>