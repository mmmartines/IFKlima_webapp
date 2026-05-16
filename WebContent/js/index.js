$(document).ready(function(){
	google.charts.load('current', {'packages':['corechart'], 'language': 'pt-BR'});
	
	carrega("clima");
	
	/* ----------------------- */
	$(".link").click(function(){
		carrega($(this).attr("data-ref"));
	});
	
	function carrega(pagina){
		$("#mahou").load("includes/" + pagina + ".jsp");
	}
	
	$(document).on('change', '#tipo', function(){
		var tipo = $(this).val();
		if(tipo == 1){
			$("#ttipo").show();
			$("#arquivos").hide();
		}else if(tipo == 2){
			$("#ttipo").hide();
			$("#arquivos").show();
		}
	});
	
	$(document).on("click", "#meuPerfil", function(){
		var dados = {acao: "editar", tipo: "perfil"};
		
		editarUsuario(dados);
	});

	$(document).on("click", "#novoUsuario", function(){
		var dados = {acao: "editar", tipo: "novo"};
		
		editarUsuario(dados);
	});
	
	function editarUsuario(dados){
		$.ajax({
			url: "/estacao/Usuario",
			data: dados,
			type: "POST",
			success: function(data){

				carrega(data);
			}
			
		});
	}
	//rever	
//	if($("#mensagem").html() != null || $("#mensagem").html() != ""){
//		//$("#mensagem").show().fadeOut(3000);
//		setTimeout(some, 2900);
//	}else{
//		some();
//	}
//	
//	function some(){
//		$("#mensagem").html("");
//		$("#mensagem").css("display", "none");
//	}
});