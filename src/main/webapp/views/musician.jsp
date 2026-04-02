<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="domain.Musician"%>
<%@ page import="dao.MusicianDbDAO"%>

<%
MusicianDbDAO dao = new MusicianDbDAO();
List<Musician> musicians = dao.findAll();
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
</tr>
<%
}
%>
</tbody>
</table>

</div>

<div class="col-4 border px-4">
<h3>Новый музыкант</h3>

<form method="POST">
<input type="text" name="fullName" placeholder="ФИО" class="form-control"><br>
<input type="text" name="stageName" placeholder="Псевдоним" class="form-control"><br>
<input type="text" name="birthDate" placeholder="Дата рождения" class="form-control"><br>
<input type="text" name="country" placeholder="Страна" class="form-control"><br>

<button type="submit" class="btn btn-primary">Добавить</button>
</form>

</div>

</div>
</div>

<jsp:include page="/views/footer.jsp" />

</div>
</body>
</html>