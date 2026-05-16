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
                 					<img class="center-block icone" src="images/graphic.png">
								</div>
             				</div>
							<hr>
                			<div class="row">
                				<form role="form" action="<%=request.getContextPath()%>/Planilha" method="POST">
								<div class="col-sm-12">
									<div class="form-inline col-sm-offset-4">
										<label class="input-group col-sm-4"> Informe o intervalo de datas: </label>
									</div>
									<div class="form-inline col-sm-offset-4">
										<div class="input-group input-daterange col-sm-5">
											<input type="date" id="inicio" name="inicio" class="form-control" value="" required>
											<span class="input-group-addon">até</span>
											<input type="date" id="fim" name="fim" class="form-control" value="" required>
										</div>
									</div>
								</div>
								
								<div class="col-sm-12">
									<div class="form-inline col-sm-offset-4">
										<label class="input-group col-sm-6"> Informe de qual estação deseja coletar os dados: </label>
									</div>
									<div class="form-inline col-sm-offset-4">
										<div class="input-group col-sm-7" id="selectPlanilha">
										</div>
									</div>
								</div>
							
								<div class="col-sm-12">
									<div class="form-inline col-sm-offset-4">
										<label class="input-group col-sm-5"> Informe a forma de apresentação dos dados: </label>
									</div>
									<div class="form-inline col-sm-offset-4">
										<div class="input-group col-sm-7">
											<select class="form-control" id="tipo" name="tipo">
												<option value="1">Gráficos</option>
												<option selected value="2">Texto</option>
											</select>
										</div>
									</div>
								</div>
								<div class="col-sm-12" id="ttipo">
									<div class="form-inline col-sm-offset-4">
										<label class="input-group col-sm-5"> Informe tipo de gráfico: </label>
									</div>
									<div class="form-inline col-sm-offset-4">
										<div class="input-group col-sm-7">
											<table class="table">
												<tr>
													<td class="text-center"><input type="radio" name="tipoGraph" value="1"> Barras</td>
													<td class="text-center"><input type="radio" name="tipoGraph" value="2"> Pizza</td>
												</tr>
												<tr>
													<td class="text-center"><input type="radio" name="tipoGraph" value="4"> Linhas</td>
													<td class="text-center"><input type="radio" name="tipoGraph" value="5"> Radar(<small>Só para direção do vento</small>)</td>
												</tr>
											</table>											
										</div>
									</div>
								</div>
								<div class="col-sm-12">
									<div class="form-inline col-sm-offset-4">
										<label class="input-group col-sm-6"> Selecione os dados que deseja colocar na planilha: </label>
									</div>
								</div>
								<div class="col-sm-12">
									<div class="input-group col-sm-offset-4 col-sm-5">
										<table class="table center-block" id="tbSensores">
											<tr>
												<td><input type="checkbox" name="sensores[]" value="BMP180temp"/> Temperatura</td>
												<td><input type="checkbox" name="sensores[]" value="umidade"/> Umidade</td>
												<td><input type="checkbox" name="sensores[]" value="pressaoAbsoluta"/> Pressão Absoluta</td>
											</tr>
											<tr>
												<td><input type="checkbox" name="sensores[]" value="pressaoRelativa"/> Pressão Relativa</td>
												<td><input type="checkbox" name="sensores[]" value="volumeChuva"/> Volume de Chuva</td>
												<td><input type="checkbox" name="sensores[]" value="velocidadeVento"/> Velocidade do Vento</td>
											</tr>
											<tr>	
												<td><input type="checkbox" name="sensores[]" value="direcaoVento"/> Direção do Vento</td>
												<td><input type="checkbox" name="sensores[]" value="pontoOrvalho"/> Ponto de Orvalho</td>
												<td></td>
											</tr>
										</table>
									</div>
								</div>
								<div id="arquivos">
									<div class="col-sm-12">
										<div class="form-inline col-sm-offset-4">
											<label class="input-group col-sm-6"> Informe o tipo do arquivo final: </label>
										</div>
									</div>
									<div class="col-sm-12"> 
										<div class="input-group col-sm-offset-4 col-sm-5">
											<table class="table center-block">
												<tr>
													<td><input type="radio" name="arquivo" value="pdf"/> PDF </td>
													<td><input type="radio" name="arquivo" value="ods"/> ODS (Libre Office)</td>
													<td><input type="radio" name="arquivo" value="xlsx"/> XLSX (Excel)</td>
												</tr>
											</table>										 
										</div>
									</div>
								</div>
								<div class="col-md-7 col-sm-offset-4">
								    <input type="hidden" name="acao" value="gerarPlanilha"/>
									<input type="submit" class="btn btn-primary" id="gerar" value="Gerar"/>
									<script>
									$(document).ready(function(){
										$("input[type='submit']").click(function(){
											$("#mahou").load("includes/clima.jsp");
										});
									});
									</script>
								</div>
								</form>
							</div>
               			</div>
             		</div>
           		</div>  
         	</div>
         	<!-- end of weather widget -->
      	</div>
    	</div>
  	</div>
  	
	<script src="js/planilhas.js" charset="UTF-8"></script>
</div>
<!-- /page content -->