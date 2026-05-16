$(document).ready(function(){
	ajaxListarUsuarios();

	/* --------------------------------- */
	
	$(document).on("click", ".removerU" , function(){
		var id = $(this).data("usuario");
		$.ajax({
			url: "/estacao/Usuario",
			data: {acao: "excluir", id: id},
			type: "POST",
			success: function(dados){
				ajaxListarUsuarios();
			}
		});
	});
	
	$(document).on("click", ".editarU" , function(){
		var id = $(this).data("usuario");
		$.ajax({
			url: "/estacao/Usuario",
			data: {acao: "editar", id: id},
			type: "POST",
			success: function(dados){
				$("#mahou").load("includes/" + dados + ".jsp");
			}
		});
	});
	
	function ajaxListarUsuarios(){
		$.ajax({
			url: "/estacao/Usuario",
			data: {acao: "checar"},
			type: "POST",
			success: function(permissao){
				
				$.ajax({
					url: "/estacao/Usuario",
					data: {acao: "listar"},
					type: "POST",
					success: function(dados){
						var hue = JSON.parse(dados);
						$("#tbresults").html("");
						var linha = "";
						for(c = 0; c < hue.length; c++){
							linha += "<tr>" +
									"	<td>" + hue[c].id + "</td>" +
									"	<td>" + hue[c].nome + "</td>" +
									"	<td>" + hue[c].tipo + "</td>" +
									"	<td>" + hue[c].email + "</td>" +
									"	<td>" + hue[c].login + "</td>";
						
							if(permissao == "ADM"){
								linha += "<td>" +
											"		<button type='button' class='btn btn-warning editarU' data-usuario='" + hue[c].id + "'>Editar</button>" +
											"		<button type='button' class='btn btn-danger removerU' data-usuario='" + hue[c].id + "'>Remover</button>" +
											"	</td>";
							}
							linha += "</tr>";
						}
						$("#tbresults").append(linha);
					}
				});
			}
		});
	}
});