<%@ page import="modelo.Usuario" %>
<div id="clima">
<!-- page content -->
<div class="right_col" role="main">
	<div class="row">
    	<div>
      		<div class="row">
       		<!-- start of weather widget -->
         		<div>
           			<div class="x_panel">
             			<div class="x_content">
                			<div class="row">
                				<div class="col-sm-12">
									<!-- Form Name -->
									<h2 class="text-center">Listagem de Usuários</h2>
									<hr>							
									<table class="table lista table-hover" >
									<thead>
									<tr>
										<th>ID</th>
										<th>Nome</th>
										<th>Tipo</th>
										<th>Email</th>
										<th>Login</th>
									<%
										Usuario usuario = (Usuario) session.getAttribute("usuario");
									
										if(usuario.getTipo() == Usuario.Tipo.ADM){
									%>
										<th>Ações</th>
									<%
										}
									%>
									</tr>
									</thead>
									<tbody id="tbresults">
										
									</tbody>
									</table>
								</div>
							</div>
               			</div>
             		</div>
           		</div>  
         	</div>
         	<!-- end of weather widget -->
      	</div>
    	</div>
  	</div>
  	
<script src="js/usuario.js" charset="UTF-8"></script>
</div>
<!-- /page content -->