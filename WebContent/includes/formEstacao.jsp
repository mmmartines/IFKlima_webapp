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
                   					<img class="center-block icone" src="images/estacao.png">
                 				</div>
                			</div>
                			<hr>
                			<div class="row">
                				<div class="col-sm-12">
                 				<form class="form-horizontal" role="form"
										action="<%=request.getContextPath()%>/Estacao" method="POST">
								<fieldset>
									<!-- Form Name -->
									<legend class="text-center">Dados do Estacao</legend>

									<!-- Text input-->
									<div class="form-group">
									  <label class="col-md-4 control-label" for="nome">Nome:</label>  
									  <div class="col-md-6">
									  <input name="nome" type="text" placeholder="nome do local onde está a estação" class="form-control input-md nomeEstacao" required >
									  </div>
									</div>
									
									<!-- Text Area-->
									<div class="form-group">
									  <label class="col-md-4 control-label" for="descricao">Descrição:</label>  
									  <div class="col-md-6">
								  		<textarea class="form-control" id="txtArea" placeholder="digite a localização da estacao"  name="descricao"></textarea>
									  </div>
									</div>
									
									<hr/>
									<legend class="text-center">Coordenadas Geográficas</legend>
									
									<!-- Text input-->
									<div class="form-group">
									  <label class="col-md-4 control-label" for="altitude">Altitude:</label>  
									  <div class="col-md-6">
									  <input name="altitude" type="text" placeholder="digite a altitude" class="form-control input-md altitudeEstacao" required >
									  </div>
									</div>
									
									<!-- Text input-->
									<div class="form-group">
									  <label class="col-md-4 control-label" for="latitude">Latitude:</label>  
									  <div class="col-md-6">
									  <input name="latitude" type="text" placeholder="digite a latitude" class="form-control input-md latitudeEstacao" required >
									  </div>
									</div>

									<!-- Text input-->
									<div class="form-group">
									  <label class="col-md-4 control-label" for="longitude">Longitude:</label>  
									  <div class="col-md-6">
									  <input name="longitude" type="text" placeholder="digite a longitude" class="form-control input-md longitudeEstacao" required >
									  </div>
									</div>

									<!-- Button (Double) -->
									<div id="mudar" class="form-group">
										<div class="col-md-7">
											<input type="hidden" name="acao" value="cadastrar" /> 
											<input type="submit" class="btn btn-primary center-block" id="cadEstacao" value="Cadastrar" />
										</div>
									</div>

								</fieldset>
								</form>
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
</div>
<!-- /page content -->