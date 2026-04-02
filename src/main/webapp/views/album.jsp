<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="domain.Album"%>
<%@ page import="dao.AlbumDbDAO"%>

<%
AlbumDbDAO dao = new AlbumDbDAO();
List<Album> albums = dao.findAll();
Album edit = (Album) request.getAttribute("editAlbum");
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
<th>Редактировать</th>
<th>Удалить</th>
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

<td>
<a href="album?editId=<%= a.getId() %>" class="btn btn-warning">Редактировать</a>
</td>

<td>
<a href="album?deleteId=<%= a.getId() %>" class="btn btn-danger">Удалить</a>
</td>
</tr>
<%
}
%>
</tbody>
</table>

</div>

<div class="col-4 border px-4">
<h3><%= edit != null ? "Редактировать" : "Новый альбом" %></h3>

<form method="POST">

<input type="hidden" name="id" value="<%= edit != null ? edit.getId() : "" %>">

<input type="text" name="title" class="form-control"
value="<%= edit != null ? edit.getTitle() : "" %>" placeholder="Название"><br>

<input type="text" name="year" class="form-control"
value="<%= edit != null ? edit.getReleaseYear() : "" %>" placeholder="Год"><br>

<input type="text" name="tracks" class="form-control"
value="<%= edit != null ? edit.getTrackCount() : "" %>" placeholder="Количество треков"><br>

<button type="submit" class="btn btn-primary">
<%= edit != null ? "Обновить" : "Добавить" %>
</button>

</form>

</div>

</div>
</div>

<jsp:include page="/views/footer.jsp" />

</div>
</body>
</html>