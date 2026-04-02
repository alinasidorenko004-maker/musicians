<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="domain.Musician"%>
<%@ page import="dao.MusicianDbDAO"%>

<%
MusicianDbDAO dao = new MusicianDbDAO();
List<Musician> musicians = dao.findAll();
Musician edit = (Musician) request.getAttribute("editMusician");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Музыканты</title>
<link rel="stylesheet" href="css/bootstrap.min.css">
</head>

<body>
<div class="container-fluid">

<jsp:include page="/views/header.jsp" />

<div class="container-fluid">
<div class="row">

<div class="col-8 border bg-light px-4">
<h3>Список музыкантов</h3>

<table class="table">
<thead>
<th>ID</th>
<th>ФИО</th>
<th>Псевдоним</th>
<th>Дата рождения</th>
<th>Страна</th>
<th>Редактировать</th>
<th>Удалить</th>
</thead>

<tbody>
<%
for (Musician m : musicians) {
%>
<tr>
<td><%= m.getId() %></td>
<td><%= m.getFullName() %></td>
<td><%= m.getStageName() %></td>
<td><%= m.getBirthDate() %></td>
<td><%= m.getCountry() %></td>

<td>
<a href="musician?editId=<%= m.getId() %>" class="btn btn-warning">Редактировать</a>
</td>

<td>
<a href="musician?deleteId=<%= m.getId() %>" class="btn btn-danger">Удалить</a>
</td>
</tr>
<%
}
%>
</tbody>
</table>

</div>

<div class="col-4 border px-4">
<h3><%= edit != null ? "Редактировать" : "Новый музыкант" %></h3>

<form method="POST">

<input type="hidden" name="id" value="<%= edit != null ? edit.getId() : "" %>">

<input type="text" name="fullName" class="form-control"
value="<%= edit != null ? edit.getFullName() : "" %>" placeholder="ФИО"><br>

<input type="text" name="stageName" class="form-control"
value="<%= edit != null ? edit.getStageName() : "" %>" placeholder="Псевдоним"><br>

<input type="text" name="birthDate" class="form-control"
value="<%= edit != null ? edit.getBirthDate() : "" %>" placeholder="Дата рождения"><br>

<input type="text" name="country" class="form-control"
value="<%= edit != null ? edit.getCountry() : "" %>" placeholder="Страна"><br>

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