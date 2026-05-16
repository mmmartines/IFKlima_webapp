<%@ page import="modelo.Usuario" %>

<!-- Modal -->
<div class="modal fade bd-example-modal-lg" id="modalDetalhe" tabindex="-1" data-backdrop="static" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
	<div class="modal-dialog modal-lg" role="document">
		<div class="modal-content">
			<div class="modal-header">
				<button type="button" class="close" data-dismiss="modal" aria-label="Close">
					<span aria-hidden="true">&times;</span>
				</button>
				<h3 class="modal-title text-center" id="localEstacao">Detalhamento da estação</h3>
			</div>
			<div class="modal-body">
				<div id="descLocal"><p>Não tem descrição</p></div>
				<hr>
				<h4 class="text-center">Coordenadas:</h4>
				<div class="text-center">Latitude: <span class="latitude"></span> | Longitude: <span class="longitude"></span> | Altitude: <span class="altitude"></span></div>
				<div id="map"></div>
				<hr>
			<%
				Usuario usuario = (Usuario) session.getAttribute("usuario");
				
				if(usuario.getTipo() == Usuario.Tipo.ADM){
			%>
					
				<div id="botoes"></div>
			
			<%
				}
			%>
			
			</div>
			<div class="modal-footer">
				<button type="button" class="btn btn-secondary" data-dismiss="modal">Fechar</button>
			</div>
		</div>
	</div>
</div>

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
									<h2 class="text-center">Listagem de Estações</h2>
									<hr>							
									<div class="row" id="results">
									
									</div>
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
  	
<script src="js/estacao.js" charset="UTF-8"></script>
</div>
<!-- /page content -->