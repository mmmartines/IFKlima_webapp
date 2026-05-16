<%@ page import="modelo.Usuario" %>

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
									<img class="center-block icone" src="images/user-adm.png">
								</div>
							</div>
							<hr>
							<div class="row">
								<div class="col-sm-12">
									<form class="form-horizontal" role="form"
										action="<%=request.getContextPath()%>/Usuario" method="POST">
										<fieldset>
											<!-- Form Name -->
											<legend class="text-center">Dados do Usuário</legend>

											<!-- Text input-->
											<div class="form-group">
												<label class="col-md-4 control-label" for="nome">Nome:</label>
												<div class="col-md-6">
													<input name="nome" type="text"
														placeholder="Digite seu nome"
														class="form-control input-md nomeUser" value="${editado.nome}"
														required>
												</div>
											</div>

											<!-- Text input-->
											<div class="form-group">
												<label class="col-md-4 control-label" for="login">Login:</label>
												<div class="col-md-6">
													<input name="login" type="text"
														placeholder="Digite seu login"
														class="form-control input-md" value="${editado.login}"
														required>
												</div>
											</div>
											
										<%
										/*
											Atenção: o "usuario" é quem está logado no sistema, fazendo as alterações
												o "editado" é o objeto dado ao usuário que está tendo seus dados alterados.
											Perceba que os dois podem coincidir, ou não.
										*/
											Usuario usuario = (Usuario) session.getAttribute("usuario");
											Usuario editado = (Usuario) session.getAttribute("editado");

											String selected = "";
											
											try{
												if(
													editado.getTipo() == Usuario.Tipo.ADM
												){
													selected = "selected";
												}
											
											
											if(usuario.getTipo() == Usuario.Tipo.ADM){
										%>

											<!-- Select Basic -->
											<div class="form-group">
												<label class="col-md-4 control-label" for="tipo">Tipo:</label>
												<div class="col-md-6">
													<select name="tipo" class="form-control">
														<option value="Comum">
															Comum
														</option>
														<option value="ADM" <%=selected%>>
															ADM
														</option>
													</select>
												</div>
											</div>
										<%
												}
											}catch(Exception e){}
										%>
											
											<!-- Prepended text-->
											<div class="form-group">
												<label class="col-md-4 control-label" for="email">E-mail:</label>
												<div class="col-md-6">
													<div class="input-group">
														<span class="input-group-addon">@</span> <input
															name="email" class="form-control"
															placeholder="Digite seu e-mail" type="text"
															value="${editado.email}" required>
													</div>
												</div>
											</div>

											<!-- Password input-->
											<div class="form-group">
												<label class="col-md-4 control-label" for="senha">Senha:</label>
												<div class="col-md-6">
													<input id="senha" name="senha" type="password"
														placeholder="Digite sua nova senha"
														class="form-control input-md"
														required>
												</div>
											</div>

											<!-- Password input-->
											<div class="form-group">
												<label class="col-md-4 control-label" for="senhac">Confirmação</label>
												<div class="col-md-6">
													<input id="senhac" name="senhac" type="password"
														placeholder="Redigite sua nova senha"
														class="form-control input-md" required>
														<p id="senhaErrada">As senhas não coincidem</p>
												</div>
											</div>
										<%
											if(editado != null && editado.getNome() != null){
										%>
											<div class="form-group btn-user">
												<div class="col-md-7">
													<input type="hidden" name="acao" value="atualizar" />
													<input type="hidden" name="id" value="${editado.id}"/>
													<input type="submit" name="botaum" class="btn btn-warning center-block" id="cadPessoa"
														value="Atualizar" />
												</div>
											</div>
										<%
											}else{
										%>
											<!-- Button (Double) -->
											<div class="form-group btn-user">
												<div class="col-md-7">
													<input type="hidden" name="acao" value="cadastrar" />
													<input type="submit" name="botaum" class="btn btn-primary center-block" id="cadPessoa"
														value="Cadastrar" />
												</div>
											</div>
										<%
											}
										%>
										</fieldset>
										
										<script>
										$(document).ready(function(){
											
											confirma();
											
											$(document).on("change", "#senhac", function(){
												confirma();
											});
											
											$(document).on("click", "#cadPessoa", function(){
												confirma();
											});
											
											function confirma(){
												var senha = $("input[name='senha']").val();
												var senhac = $("input[name='senhac']").val();
												
												if(senha != senhac){
													$("#senhaErrada").show();
													$("input[name='botaum']").attr('disabled', 'disabled');
												}else{
													$("#senhaErrada").hide();
													$("input[name='botaum']").removeAttr('disabled');
												}
											}
										});
										</script>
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
<!-- /page content -->