$(document).ready(function(){
	/* --------------- */
	atualizar();
	setInterval(atualizar, 5000);
	
	/* --------------- */
	function atualizar(){
//		$.when(parte1())
//			.then(parte2());
		parte1();
	}
	
	function formNum(num){
		return (eval(num).toFixed(1).replace(".", ","));
	}
	
	function parte1(){
		$.ajax({
			url: "/estacao/Informacao",
			data: {acao: "ultima"},
			type: "POST",
			success: function(dataPt1){
//				console.log(dataPt1);
				
				var dadosPt1 = JSON.parse(dataPt1);
				
				$("#VolumeChuva").html(formNum(dadosPt1.volumeChuva));
				$("#PontoOrvalho").html(formNum(dadosPt1.pontoOrvalho));
				$("#VelocidadeVento").html(formNum(dadosPt1.velocidadeVento));
				$("#Umidade").html(formNum(dadosPt1.umidade));
				$("#DirecaoVento").html(dadosPt1.direcaoVento);
				$("#Pressao").html(formNum(dadosPt1.pressao));
				$("#Temperatura").html(formNum(dadosPt1.temperatura));
				$("#Data").html(dadosPt1.data);
				$("#EscalaBeaufort").html(dadosPt1.escalaBeaufort);
				$("#StringBeaufort").html(dadosPt1.stringBeaufort);
				$("#AlertaUmidade").html(dadosPt1.alertaUmidade);
				$("#SensacaoUmidade").html(dadosPt1.sensacaoUmidade);
				$("#IndiceCalor").html(dadosPt1.indiceCalor);
				$("#TempMinima").html(dadosPt1.tempMinima);
				$("#TempMaxima").html(dadosPt1.tempMaxima);
				//$(tabela[c]).html(dados.valor);
			}
		});	
	}
	

});