$(document).ready(function(){
	/* --------------- */
	verificaDados("IFPR0001");
	atualizar();
	setInterval(atualizar, 5*1000);
	
	/* --------------- */
	function atualizar(){
//		$.when(parte1())
//			.then(parte2());
		var ctrl = $("#dadosAnteriores").attr("class"); //melhorar isso (fazer pelo servidor)
		if(ctrl == "table"){
			parte1();
			parte2();
		}
	}
	
	function formNum(num){
		return (eval(num).toFixed(1).replace(".", ","));
	}
	
	function mudaIcone(c, u, t, d){
		var hora = parseInt(d.substring(11,13));
		var chuva = parseFloat(c);
		var umidade = parseFloat(u);
		var temperatura = parseFloat(t);
		//if(chuva >= 0 && chuva <= 0.5){
			if(umidade <= 40){
				if(temperatura > 20){
					if(hora >= 7 && hora <= 19){
						$(".icone").html("<img class='icon-temp' src='images/png/sun.png'>");
					}else{
						$(".icone").html("<img class='icon-temp' src='images/png/moon.png'>");
					}
				}else{
					$(".icone").html("<img class='icon-temp' src='images/png/snow-1.png'>");
				}
			}else if(umidade > 40 && umidade < 70){
				if(temperatura > 20){
					if(hora >= 7 && hora <= 19){
						$(".icone").html("<img class='icon-temp' src='images/png/cloud-2.png'>");
					}else{
						$(".icone").html("<img class='icon-temp' src='images/png/cloud.png'>");
					}
				}else{
					$(".icone").html("<img class='icon-temp' src='images/png/cloud-1.png'>");
				}
			}else{
				if(temperatura > 10){
					$(".icone").html("<img class='icon-temp' src='images/png/rain.png'>");
				}else{
					$(".icone").html("<img class='icon-temp' src='images/png/snow.png'>");
				}
			}
			
		//}
	}
	
	function parte1(){
		$.ajax({
			url: "/estacao/Leitura",
			data: {acao: "atualizar"},
			type: "POST",
			success: function(dataPt1){
//				console.log(dataPt1);
				
				var dadosPt1 = JSON.parse(dataPt1);
				
				$("#VolumeChuva").html(formNum(dadosPt1.volumeChuva));
				$("#VelocidadeVento").html(formNum(dadosPt1.velocidadeVento));
				$("#Umidade").html(formNum(dadosPt1.umidade));
				$("#DirecaoVento").html(dadosPt1.direcaoVento);
				$("#Pressao").html(formNum(dadosPt1.pressao));
				$("#Temperatura").html(formNum(dadosPt1.temperatura));
				$("#Data").html(dadosPt1.data);
				//$(tabela[c]).html(dados.valor);
				mudaIcone(formNum(dadosPt1.volumeChuva),formNum(dadosPt1.umidade),formNum(dadosPt1.temperatura), dadosPt1.data);
				verificaDados(dadosPt1.estacao);
			}
		});	
	}
	
	function parte2(){
		/*
			1- Horário
			2- Temperatura
			3- Velocidade do Vento
			4- Direção do Vento
			5- Umidade
		*/
		
		$.ajax({
			url: "/estacao/Leitura",
			data: {acao: "ultimos"},
			type: "POST",
			success: function(dataPt2){
//				console.log(dataPt2);
				
				var dadosPt2 = JSON.parse(dataPt2);
				
				//Abaixo o código do for reverso o.O mucho loco :P
				var trs = $("#dadosAnteriores").find("tr");
//				$($(trs[1]).children("td")[1]).html("hue");
				
				var d = dadosPt2.length - 1;
				var x = 0;
				while(d >= 0){
					
					var c = 0;
					while(c < trs.length){
						var tds = $(trs[c]).children("td");
						
						if(c == 0) $(tds[d]).html(dadosPt2[x].data);
						else if(c == 1) $(tds[d]).html(formNum(dadosPt2[x].temperatura));
						else if(c == 2) $(tds[d]).html(formNum(dadosPt2[x].velocidadeVento));
						else if(c == 3) $(tds[d]).html(dadosPt2[x].direcaoVento);
						else if(c == 4) $(tds[d]).html(formNum(dadosPt2[x].umidade));
						
						c++;
					}
					x++;
	
					d--;
				}
			}
		});
	}
	
	function verificaDados(estacao){
		$.ajax({
			url: "/estacao/Email",
			data: {acao: "verifica", estacao: estacao},
			type: "POST",
			success: function(dados){}
		});
	}
	
});