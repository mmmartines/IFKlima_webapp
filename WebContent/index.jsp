<!-- 
	### classes modificadas ###
-> usuario.js
-> formUsuario.jsp
-> head.jsp
-> clima.js
-> DaoEstacao.java
-> DaoUsuarioEstacao.java
-> UsuarioEstacao.java

### classes criadas ###
-> servletEmail.java

/* FORAM ADICIONADAS BIBLIOTECAS DE CONTROLE DE EMAIL NA PASTA WEB-INF/lib */
 -->

<%@ page language="java"
	import="modelo.Usuario"
%>
<!DOCTYPE html>
<html lang="pt-br">
<head>
	<jsp:include page="includes/head.jsp" />
	<!-- jQuery -->
	<script src="vendors/jquery/dist/jquery.min.js"></script>
</head>
<body class="nav-md">
	<div class="container body">
		<div class="main_container">
		
			<jsp:include page="includes/menu.jsp" />

			<jsp:include page="includes/topo.jsp" />

			<div id="mahou"></div>
		
			<jsp:include page="includes/footer.jsp" />

		</div>
	</div>
</body>
<jsp:include page="includes/script.jsp" />
<script type="text/javascript" src="https://www.gstatic.com/charts/loader.js"></script>
</html>