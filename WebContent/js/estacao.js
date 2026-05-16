$(document).ready(function(){
	var lat, long, local;
	ajaxListarEstacoes();
	
	function ajaxListarEstacoes(){
		$.ajax({
			url: "/estacao/Estacao",
			data: {acao: "listar"},
			type: "POST",
			success: function(dados){
				var hue = JSON.parse(dados);
				$("#results").html("");
				for(c = 0; c < hue.length; c++){
					$("#results").append("<div class='col-sm-5 col-md-3'>" +
										 "<div class='thumbnail'>" +
										 "<img class='miniatura' src='images/estacao.png'>" +
										 "<hr>"+
										 "<h3 class='text-center'>" + hue[c].local + "</h3>" +
										 "<p><a href='#' class='btn btn-primary center-block modalDetalhe'" +
										 "data-toggle='modal' data-target='#modalDetalhe' data-id='"+hue[c].id+"' role='button'>Detalhes</a></p>" +
										 "</div></div>");
				}
			}
		});
	}
	
	$(document).on("click", ".modalDetalhe" , function(){
		var id = $(this).data("id");
		$.ajax({
			url: "/estacao/Estacao",
			data: {acao: "consultar", id:id},
			type: "POST",
			success: function(dados){
				var hue = JSON.parse(dados);
				$("#localEstacao").html("<h2>"+hue.local+"</h2>");
				if(hue.descricao != null && hue.descricao != "" && hue.descricao != "null"){
					$("#descLocal").html("<p>"+hue.descricao+"</p>");
				}
				$(".latitude").html(hue.latitude);
				$(".longitude").html(hue.longitude);
				$(".altitude").html(hue.altitude);
				$("#botoes").html("<button type='button' class='btn btn-warning editar' data-dismiss='modal' data-codigo='"+hue.id+"'>Editar</button>" +
								  "<button type='button' class='btn btn-danger remover' data-dismiss='modal' data-codigo='"+hue.id+"'>Remover</button>");
				
				lat = parseFloat(hue.latitude);
				long = parseFloat(hue.longitude);
				local = hue.local;
				initMap();
			}
		});
		
	});
	
	function initMap() {
        var myLatLng = {lat: lat, lng: long};
        // Create a map object and specify the DOM element for display.
        var map = new google.maps.Map(document.getElementById('map'), {
          center: myLatLng,
          scrollwheel: false,
          zoom: 15
        });

        // Create a marker and set its position.
        var marker = new google.maps.Marker({
          map: map,
          position: myLatLng,
          title: local
        });
      }
	
	$(document).on("click", ".remover" , function(){
		var id = $(this).data("codigo");
		$.ajax({
			url: "/estacao/Estacao",
			data: {acao: "desativar", id:id},
			type: "POST",
			success: function(dados){
				ajaxListarEstacoes();
			}
		});
	});

	$(document).on("click", ".editar", function(){
		$("#mahou").load("includes/formEstacao.jsp");
		$("div").removeClass("modal-backdrop fade in");
		var id = $(this).data("codigo");
		$.ajax({
			url: "/estacao/Estacao",
			data: {acao: "consultar", id:id},
			type: "POST",
			success: function(dados){
				var json = JSON.parse(dados);
				$(".nomeEstacao").val(json.local);
				if(json.descricao != null && json.descricao != "" && json.descricao != "null"){
					$("#txtArea").val(json.descricao);
				}
				$(".altitudeEstacao").val(json.altitude);
				$(".latitudeEstacao").val(json.latitude);
				$(".longitudeEstacao").val(json.longitude);
				$("#mudar").html("<div class='col-md-7'>"+
								 "<input type='hidden' name='acao' value='atualizar'/>"+
								 "<input type='hidden' name='id' value='"+json.id+"'/>"+
								 "<input type='submit' class='btn btn-primary center-block' value='Atualizar' /></div>");
			}
		});
	});
	
});