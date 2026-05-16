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
									<div class="row">
										<div class="col-xs-6 col-md-4">
											<a href="#" class="thumbnail tbnl text-center" data-val="temperatura" data-toggle="modal" data-target="#modalGraf" style="position: relative;">
												<font>Temperatura</font><br>
												<i class="fa fa-cloud imagenzinha"></i>
												<span style="position: absolute; width: 97%; height: 96%;" id="temperatura"></span>
											</a>
										</div>
										
										<div class="col-xs-6 col-md-4">
											<a href="#" class="thumbnail tbnl text-center" data-val="umidade" data-toggle="modal" data-target="#modalGraf" style="position: relative;">
												<font>Umidade</font>
												<br>
												<i class="fa fa-tint imagenzinha"></i>
												<span style="position: absolute; width: 97%; height: 96%;" id="umidade"></span>
											</a>
										</div>

										<div class="col-xs-6 col-md-4">
											<a href="#" class="thumbnail  tbnl text-center" data-val="pressaoAbsoluta" data-toggle="modal" data-target="#modalGraf" style="position: relative;">
												<font>Pressão Absoluta</font><br>
												<i class="fa fa-arrow-down imagenzinha"></i>
												<span style="position: absolute; width: 97%; height: 96%;" id="pressaoAbsoluta"></span>
											</a>
										</div>
									</div>
									
									<div class="row">
										<div class="col-xs-6 col-md-4">
											<a href="#" class="thumbnail tbnl text-center" data-val="pressaoRelativa" data-toggle="modal" data-target="#modalGraf" style="position: relative;">
												<font>Pressão Relativa</font><br>
												<i class="fa fa-arrow-down imagenzinha"></i>
												<span style="position: absolute; width: 97%; height: 96%;" id="pressaoRelativa"></span>
											</a>
										</div>

										<div class="col-xs-6 col-md-4">
											<a href="#" class="thumbnail tbnl text-center" data-val="velocidadeVento" data-toggle="modal" data-target="#modalGraf" style="position: relative;">
												<font>Velocidade do Vento</font><br>
												<i class="fa fa-envira imagenzinha"></i>
												<span style="position: absolute; width: 97%; height: 96%;" id="velocidadeVento"></span>
											</a>
										</div>

										<div class="col-xs-6 col-md-4">
											<a href="#" class="thumbnail tbnl text-center" data-val="direcaoVento" data-toggle="modal" data-target="#modalGraf" style="position: relative;">
												<font>Direção do Vento</font><br>
												<i class="fa fa-arrows imagenzinha"></i>
												<span style="position: absolute; width: 97%; height: 96%;" id="direcaoVento"></span>
											</a>
										</div>
									</div>
									
									<div class="row">
										<div class="col-xs-6 col-md-4">
											<a href="#" class="thumbnail  tbnl text-center" data-val="volumeChuva" data-toggle="modal" data-target="#modalGraf" style="position: relative;">
												<font>Volume de Chuva</font>
												<br>
												<i class="fa fa-umbrella imagenzinha"></i>
												<span style="position: absolute; width: 97%; height: 96%;" id="volumeChuva"></span>
											</a>
										</div>

										<div class="col-xs-6 col-md-4">
											<a href="#" class="thumbnail tbnl text-center" data-val="pontoOrvalho" data-toggle="modal" data-target="#modalGraf" style="position: relative;">
												<font>Ponto de Orvalho</font><br>
												<i class="fa fa- imagenzinha"></i>
												<span style="position: absolute; width: 97%; height: 96%;" id="pontoOrvalho"></span>
											</a>
										</div>
									</div>

									<!-- Modal -->
									<div class="modal fade" id="modalGraf" tabindex="-1" data-backdrop="static" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
										<div class="modal-dialog modal-xlg" role="document">
											<div class="modal-content">
												<div class="modal-header">
													<button type="button" class="close" data-dismiss="modal" aria-label="Close">
														<span aria-hidden="true">&times;</span>
													</button>
													<h4 class="modal-title" id="myModalLabel">Detalhamento de Gráfico</h4>
												</div>
												<div class="modal-body">
													<nav class="navbar navbar-default">
														<div class="container-fluid">
															<div class="collapse navbar-collapse">
																<ul class="nav navbar-nav">
																	<li><a href="#" class="tmpReal">Tempo real</a></li>
																	<li><a href="#" class="ultDia">Último dia</a></li>
																	<li><a href="#" class="ultSem">Última semana</a></li>
																	<li><a href="#" class="ultMes">Último mês</a></li>
																</ul>
																<ul class="nav navbar-nav navbar-right">
																	<li><a href="#" class="salvar">Salvar como imagem</a></li>
																</ul>
															</div>
														</div>
													</nav>
												
												
													<!-- div class="btn-group" role="group" aria-label="...">
														<button type="button" class="btn btn-default tmpReal">Tempo real</button>
														<button type="button" class="btn btn-default ultDia">Último dia</button>
														<button type="button" class="btn btn-default ultSem">Última semana</button>
														<button type="button" class="btn btn-default ultMes">Último mês</button>
													</div -->
													
													<div style="width: 75%; height: 80%; margin: auto;" id="chartPrinc"></div>
													
													<div>Intervalo visto no gráfico: <font id="sobreGraf">Últimas 50 leituras (atualização a cada 5 segundos)</font></div>
												</div>
												<div class="modal-footer">
													<button type="button" class="btn btn-secondary" data-dismiss="modal">Fechar</button>
												</div>
											</div>
										</div>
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
<!-- /page content -->
<!-- Gráficos -->
<script src="js/graficos.js" charset="UTF-8"></script>
</div>