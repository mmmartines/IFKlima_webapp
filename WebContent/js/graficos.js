$(document).ready(function(){
	/* ------------------------ */
	var atrGrafico;
	var coluna;
	var titulo;
	
//	preparaGrafico();
//	miniaturas();
	
	//quando clica na miniatura
	$(".thumbnail").click(function(){
		atrGrafico = $(this).attr("data-val");
	});
	
	//quando aparece a modal
	$('#modalGraf').on('shown.bs.modal', function () {
		//$('#myInput').focus();
		
		google.charts.setOnLoadCallback(drawChart);
		intervalo = setInterval(selecGraf, 5000);
	});
	
	var dataObj;
	var intervalo;
	var data1 = "";
	var sobreGraf = "";
	$("button.tmpReal").click(function(){
		intervalo = setInterval(selecGraf, 5000);
		dataObj = {acao: "grafico", tipo: atrGrafico};
		data1 = "";
		
		sobreGraf = "Últimas 50 leituras (atualização a cada 5 segundos)";
		selecGraf();
		$("#sobreGraf").text(sobreGraf);
	});
	
	$("button.ultDia").click(function(){
		clearInterval(intervalo);
		data1 = "dia";
		dataObj = {acao: "grafico", tipo: atrGrafico, data1: data1, data2: ""};
		
		selecGraf();
	});
	
	$("button.ultSem").click(function(){
		clearInterval(intervalo);
		data1 = "sem";
		dataObj = {acao: "grafico", tipo: atrGrafico, data1: data1, data2: ""};
		
		selecGraf();
	});
	
	$("button.ultMes").click(function(){
		clearInterval(intervalo);
		data1 = "mes";
		dataObj = {acao: "grafico", tipo: atrGrafico, data1: data1, data2: ""};
		
		selecGraf();
	});
	
	function selecGraf(){
		if(atrGrafico == "direcaoVento")
			pieChart(dataObj, "");
		else
			areaChart(dataObj, "");
		
		if(data1 != ""){
			//getDados
			$.ajax({
				url: "/estacao/Leitura",
				data: {acao: "dadosGraf", data: data1},
				type: "POST",
				success: function(dadosGraf){
					var hue = JSON.parse(dadosGraf);
					
					sobreGraf = hue.dataMin + " até " + hue.dataMax;

					$("#sobreGraf").text(sobreGraf);
				}
			});
		}
	}
	
	/* ------------------------ */
	
	// Callback that creates and populates a data table,
	// instantiates the chart, passes in the data and
	// draws it.
	function drawChart() {
		
		//Definindo as variáveis do gráfico
		if(atrGrafico == "temperatura"){
			coluna = "Temperatura (ºC)";
			titulo = "Temperaturas Registradas";
		}else if(atrGrafico == "umidade"){
			coluna = "Umidade (%)";
			titulo = "Umidade do Ar";
		}else if(atrGrafico == "velocidadeVento"){
			coluna = "Velocidade (km/h)";
			titulo = "Velocidade do Vento";
		}else if(atrGrafico == "direcaoVento"){
			coluna = "Direção";
			titulo = "Direção do Vento";
		}else if(atrGrafico == "pressaoAbsoluta"){
			coluna = "Pressão (hPa)";
			titulo = "Pressão Absoluta";
		}else if(atrGrafico == "pressaoRelativa"){
			coluna = "Pressão (hPa)";
			titulo = "Pressão Relativa";
		}else if(atrGrafico == "volumeChuva"){
			coluna = "Volume (ml)";
			titulo = "Volume de Chuva";
		}else if(atrGrafico == "pontoOrvalho"){
			coluna = "Ponto (ºC)";
			titulo = "Ponto de Orvalho";
		}
		
		dataObj = {acao: "grafico", tipo: atrGrafico};
		
		selecGraf();
	}

	var chart;
	function areaChart(dataObj, hue){
		if(hue == ""){
			ajax(dataObj, "areaChart");
		}else{
			var dataTable = new google.visualization.DataTable();
			var dadosGraf = [];

			var menor = hue[0].principal;
			for(c = 0; c < hue.length; c++){
				dadosGraf[c] = [];
				dadosGraf[c][0] = new Date(
						hue[c].ano,
						(hue[c].mes - 1),
						hue[c].dia,
						hue[c].hora,
						hue[c].minuto,
						hue[c].segundo
					);
				
				if(eval(hue[c].principal) < menor)
					menor = eval(hue[c].principal);
				dadosGraf[c][1] = eval(hue[c].principal);
			}
//			console.log(dadosGraf);
			dataTable.addColumn("datetime", "Data");
			dataTable.addColumn("number", coluna);
			dataTable.addRows(dadosGraf);
			
			/*
				height: 450,
				width: 900,
			*/
			var options = {
				title: titulo,
				legend: {position: "top", maxLines: 3},
				hAxis: {title: "Data", titleTextStyle: {color: "#333"}},
				vAxis: {minValue: (menor)}
			};
			
			var divChart = document.getElementById("chartPrinc");
			chart = new google.visualization.AreaChart(divChart);
			
//			google.visualization.events.addListener(chart, 'ready', function () {
//				divChart.innerHTML = '<img src="' + chart.getImageURI() + '">';
//			});
			
			chart.draw(dataTable, options);
		}
	}
	
	function pieChart(dataObj, hue){
		if(hue == ""){
			ajax(dataObj, "pieChart");
		}else{
			var dataTable = new google.visualization.DataTable();
			var dadosGraf = [];
			
			for(c = 0; c < hue.length; c++){
				dadosGraf[c] = [];
				dadosGraf[c][0] = hue[c].direcao;
				dadosGraf[c][1] = eval(hue[c].quantidade);
			}
			
			dataTable.addColumn("string", coluna);
			dataTable.addColumn("number", "Quantidade");
			dataTable.addRows(dadosGraf);
			
			var options = {
				title: titulo,
				sliceVisibilityThreshold: .05,
				legend: {position: "top", maxLines: 3},
				pieSliceTextStyle: {
		            color: 'white', //transparent
		          },
				pieHole: 0.4
			};
			
			var divChart = document.getElementById("chartPrinc");
			chart = new google.visualization.PieChart(divChart);
			
//			google.visualization.events.addListener(chart, 'ready', function () {
//				divChart.innerHTML = '<img src="' + chart.getImageURI() + '">';
//			});
			
			chart.draw(dataTable, options);
		}
	}
	
	function ajax(dataObj, funcao){
		$.ajax({
			url: "/estacao/Leitura",
			data: dataObj,
			type: "POST",
			success: function(ajaxGraf){
				var hue = JSON.parse(ajaxGraf);
//				var hue = JSON.stringify(ajaxGraf);
//				var hue = JSON.parse(JSON.stringify(ajaxGraf));
				
				if(funcao == "areaChart")
					areaChart("", hue);
				else if(funcao == "pieChart")
					pieChart("", hue);
		
				$('a.salvar').attr({
					target: '_blank',
			        href  : chart.getImageURI()
			    });
			}
		});
	}
	
	
});

/*

function preparaGrafico(){
	// Load the Visualization API and the corechart package.
//	google.charts.load('current', {'packages':['corechart'], 'language': 'pt-BR'});
	
	// Set a callback to run when the Google Visualization API is loaded.
//	google.charts.setOnLoadCallback(drawChart);
}

$("#atrGrafico").children().click(function(){
	alert($(this).attr("data-val"));
	atrGrafico = $(this).attr("data-val");
	console.log(atrGrafico);
	

	drawChart();
});

//Criando as miniaturas dos gráficos
function miniaturas(){
	//Vetor contendo todos os data-vals de todas as .thumbnail
	var chartsMini = $(".thumbnail").map(function(){return $(this).attr("data-val");}).get();
	
	for(c = 0; c < chartsMini.length; c++){
		if(pronto){
			pronto = false;
			chartMini = chartsMini[c];
			google.charts.setOnLoadCallback(drawChart);
		}else{
			c--;
		}
	}
}

*/