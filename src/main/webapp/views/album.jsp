<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="domain.Album"%>
<%@ page import="dao.AlbumDbDAO"%>

<%
AlbumDbDAO dao = new AlbumDbDAO();
List<Album> albums = dao.findAll();
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Альбомы</title>
<link rel="stylesheet" href="css/bootstrap.min.css">
</head>

<body>
<div class="container-fluid">

<jsp:include page="/views/header.jsp" />

<div class="container-fluid">
<div class="row">

<div class="col-8 border bg-light px-4">
<h3>Список альбомов</h3>

<table class="table">
<thead>
<th>ID</th>
<th>Название</th>
<th>Год</th>
<th>Количество треков</th>
</thead>

<tbody>
<%
for (Album a : albums) {
%>
<tr>
<td><%= a.getId() %></td>
<td><%= a.getTitle() %></td>
<td><%= a.getReleaseYear() %></td>
<td><%= a.getTrackCount() %></td>
</tr>
<%
}
%>
</tbody>
</table>

</div>

<div class="col-4 border px-4">
<h3>Новый альбом</h3>

<form method="POST">
<input type="text" name="title" placeholder="Название" class="form-control"><br>
<input type="text" name="year" placeholder="Год" class="form-control"><br>
<input type="text" name="tracks" placeholder="Количество треков" class="form-control"><br>

<button type="submit" class="btn btn-primary">Добавить</button>
</form>

</div>

</div>
</div>

<jsp:include page="/views/footer.jsp" />

</div>
</body>
</html>