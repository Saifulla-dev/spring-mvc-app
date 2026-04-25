<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<br>
<br>
<h2>Edit Movie</h2>
<br><br>

<form action="update" method="post" >

<input type="hidden" name="id" value="${movie.id }" >

<h3>movie Name : </h3> <br>
<input type="text" name="name" value="${movie.name }" >
<br><br>
<h3>Image Link : </h3> <br>
<input type="text" name="movieLink" value="${movie.movieLink}" >
<br><br>
<h3>Rating : </h3> <br>
<input type="text" name="ratings" value="${movie.ratings }"  >
<br><br>
<h3> Genre : </h3> <br>
<input type="text" name="genre" value="${movie.genre}" >
<br><br>
<button>Add</button></form>
</body>
</html>