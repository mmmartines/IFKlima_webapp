<div class="row">
	<div class="col-sm-12">
		<img class="center-block icone" src="images/user-adm.png">
	</div>
</div>
<hr>
<div class="row">
	<div class="col-sm-12">
		<form class="form-signin" role="form"
			action="Usuario" method="POST">
			<fieldset>
				<h4 class="text-center">Login</h4>
            	<input name="login" type="text" placeholder="Digite seu login"
							class="form-control" value="${usuario.login}" required autofocus>
				<br>
           		<input id="senha" name="senha" type="password"
							placeholder="Digite sua senha" class="form-control"
							value="${usuario.senha}" required>
	            <br>
	            <input type="hidden" name="acao" value="logar" />
				<input
					type="submit" class="btn btn-primary btn-block btn-signin" id="cadPessoa"
					value="Logar" />
        	</fieldset>
        </form><!-- /form -->
	</div>
	<script>
	//quando aparece a modal
	$('#myModal').on('shown.bs.modal', function () {
		$("input[name='login']").focus();
	});
	</script>
</div>