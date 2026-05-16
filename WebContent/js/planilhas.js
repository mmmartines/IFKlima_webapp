$(document).ready(function(){
		
	$.ajax({
		url: "/estacao/Estacao",
		data: {acao: "listar"},
		type: "POST",
		success: function(dados){
			var hue = JSON.parse(dados);
			$("#selectPlanilha").html("");
			$("#selectPlanilha").html("<select name='estacao' required class='form-control'>");
			for(c = 0; c < hue.length; c++){
				$("#selectPlanilha select").append("<option value='" + hue[c].id + "'>" + hue[c].local + "</option>");
			}
			$("#selectPlanilha").append("</select>");
		}
	});
	
		$(document).on("change", "input[name='tipoGraph']", function(){
			var tipo = $("input[name='tipoGraph']:checked").val();
			if(tipo == 5){
				$("#tbSensores").html("");
				$("#tbSensores").html("<tr><td><td>"+
					"<td><input type='checkbox' name='sensores[]' value='direcaoVento'/> Direção do Vento</td>"+
					"<td></td></tr>");
			}else{
				$("#tbSensores").html("");
				$("#tbSensores").html("<tr>"+
						"<td><input type='checkbox' name='sensores[]' value='BMP180temp'/> Temperatura</td>"+
						"<td><input type='checkbox' name='sensores[]' value='umidade'/> Umidade</td>"+
						"<td><input type='checkbox' name='sensores[]' value='pressaoAbsoluta'/> Pressão Absoluta</td>"+
						"</tr><tr>"+
						"<td><input type='checkbox' name='sensores[]' value='pressaoRelativa'/> Pressão Relativa</td>"+
						"<td><input type='checkbox' name='sensores[]' value='volumeChuva'/> Volume de Chuva</td>"+
						"<td><input type='checkbox' name='sensores[]' value='velocidadeVento'/> Velocidade do Vento</td>"+
						"</tr><tr>"+	
						"<td></td>"+
						"<td><input type='checkbox' name='sensores[]' value='pontoOrvalho'/> Ponto de Orvalho</td>"+
						"<td></td></tr>");
			}
		});
});