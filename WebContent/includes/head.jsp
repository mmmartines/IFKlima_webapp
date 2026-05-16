<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<!-- Meta, title, CSS, favicons, etc. -->
<meta charset="utf-8">
<meta http-equiv="X-UA-Compatible" content="IE=edge">
<meta name="viewport" content="width=device-width, initial-scale=1">

<title>Estação IF</title>

<!-- Bootstrap -->
<link href="vendors/bootstrap/dist/css/bootstrap.min.css"
	rel="stylesheet">
<!-- Font Awesome -->
<link href="vendors/font-awesome/css/font-awesome.min.css"
	rel="stylesheet">
<!-- Custom Theme Style -->
<link href="vendors/bootstrap/dist/css/custom.css" rel="stylesheet">
<style type="text/css">
html, body{
	position: relative;
	height: 100%;
}

#senhaErrada{
	display: none;
	color: red;
	font-size: 12px;
	font-weight: bold;
}

.imagenzinha{
	font-size:70px;
	color:white;
}

.tbnl{
	background-color: #2A3F54;
	padding-top: 45px !important;
}

.thumbnail font{
	color:white;
	font-size: 25px;
	font-weight: bold;				
}

.nav-md .menuzinho{
	width:230px;
}

select:required:invalid,input:required:invalid, input:focus:invalid, textarea:required:invalid, textarea:focus:invalid {
	  background-image: url('data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAABAAAAAQCAYAAAAf8/9hAAAAGXRFWHRTb2Z0d2FyZQBBZG9iZSBJbWFnZVJlYWR5ccllPAAAAeVJREFUeNqkU01oE1EQ/mazSTdRmqSxLVSJVKU9RYoHD8WfHr16kh5EFA8eSy6hXrwUPBSKZ6E9V1CU4tGf0DZWDEQrGkhprRDbCvlpavan3ezu+LLSUnADLZnHwHvzmJlvvpkhZkY7IqFNaTuAfPhhP/8Uo87SGSaDsP27hgYM/lUpy6lHdqsAtM+BPfvqKp3ufYKwcgmWCug6oKmrrG3PoaqngWjdd/922hOBs5C/jJA6x7AiUt8VYVUAVQXXShfIqCYRMZO8/N1N+B8H1sOUwivpSUSVCJ2MAjtVwBAIdv+AQkHQqbOgc+fBvorjyQENDcch16/BtkQdAlC4E6jrYHGgGU18Io3gmhzJuwub6/fQJYNi/YBpCifhbDaAPXFvCBVxXbvfbNGFeN8DkjogWAd8DljV3KRutcEAeHMN/HXZ4p9bhncJHCyhNx52R0Kv/XNuQvYBnM+CP7xddXL5KaJw0TMAF8qjnMvegeK/SLHubhpKDKIrJDlvXoMX3y9xcSMZyBQ+tpyk5hzsa2Ns7LGdfWdbL6fZvHn92d7dgROH/730YBLtiZmEdGPkFnhX4kxmjVe2xgPfCtrRd6GHRtEh9zsL8xVe+pwSzj+OtwvletZZ/wLeKD71L+ZeHHWZ/gowABkp7AwwnEjFAAAAAElFTkSuQmCC');
	  background-position: right top;
	  background-repeat: no-repeat;
	  border: 1px solid #FA8072;
	  box-shadow: 1px 1px 1px #FA8072;
}
select:required:valid, input:required:valid, input:focus:valid, textarea:required:valid, textarea:focus:valid {
  background-image: url('data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAABAAAAAQCAYAAAAf8/9hAAAAGXRFWHRTb2Z0d2FyZQBBZG9iZSBJbWFnZVJlYWR5ccllPAAAAepJREFUeNrEk79PFEEUx9/uDDd7v/AAQQnEQokmJCRGwc7/QeM/YGVxsZJQYI/EhCChICYmUJigNBSGzobQaI5SaYRw6imne0d2D/bYmZ3dGd+YQKEHYiyc5GUyb3Y+77vfeWNpreFfhvXfAWAAJtbKi7dff1rWK9vPHx3mThP2Iaipk5EzTg8Qmru38H7izmkFHAF4WH1R52654PR0Oamzj2dKxYt/Bbg1OPZuY3d9aU82VGem/5LtnJscLxWzfzRxaWNqWJP0XUadIbSzu5DuvUJpzq7sfYBKsP1GJeLB+PWpt8cCXm4+2+zLXx4guKiLXWA2Nc5ChOuacMEPv20FkT+dIawyenVi5VcAbcigWzXLeNiDRCdwId0LFm5IUMBIBgrp8wOEsFlfeCGm23/zoBZWn9a4C314A1nCoM1OAVccuGyCkPs/P+pIdVIOkG9pIh6YlyqCrwhRKD3GygK9PUBImIQQxRi4b2O+JcCLg8+e8NZiLVEygwCrWpYF0jQJziYU/ho2TUuCPTn8hHcQNuZy1/94sAMOzQHDeqaij7Cd8Dt8CatGhX3iWxgtFW/m29pnUjR7TSQcRCIAVW1FSr6KAVYdi+5Pj8yunviYHq7f72po3Y9dbi7CxzDO1+duzCXH9cEPAQYAhJELY/AqBtwAAAAASUVORK5CYII=');
  background-position: right top;
  background-repeat: no-repeat;
  border: 1px solid #4EEE94;
  box-shadow: 1px 1px 1px #4EEE94;
}

.modal-xlg{
	width: 90%;
	height: 90%;
	overflow: auto;
	position: relative;
}

.modal-xlg .modal-content{
	height: 100%;
}

.modal-xlg .modal-body{
	height: 78%;
}.icon-temp {
	width: 150px;
}

#map {
  height: 200px;
  position: relative;
  width: 100%;
}

#mensagem{
	display:none;
	width:50%;
	left: 0; 
  	right: 0; 
  	margin-left: auto; 
  	margin-right: auto; 
	text-align:center;
	font-weight:bold;
	position: absolute;
	z-index: 9999; /* número máximo é 9999 */
}

.maps-frame {
  height: 200px;
  width: 100%;
}

.miniatura{
	width:25%;
}

.p-temperature {
	font-weight: bold;
	font-size: 75px;
}

#txtArea{
	resize:none;
}

.icone {
	width: 90px;
}

#ttipo{
	display: none;
}

.calor, .umidade{
	padding-top:40px;
	height:150px;
	text-align:center;
}

.calor font, .umidade strong font{
	font-size: 35px;
	font-weight: bold;
}
</style>