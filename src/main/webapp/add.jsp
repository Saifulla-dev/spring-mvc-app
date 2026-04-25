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
<h2>Add Movie</h2>
<br><br>

<form action="add" method="post">
<h3>movie Name : </h3> <br>
<input type="text" placeholder="enter the movie" name="name">
<br><br>
<h3>Image Link : </h3> <br>
<input type="text" placeholder="enter the link"  name="movieLink">
<br><br>
<h3>Rating : </h3> <br>
<input type="text" placeholder="enter the rating" name="ratings" >
<br><br>
<h3> Genre : </h3> <br>
<input type="text" placeholder="enter the genre" name="genre" >
<br><br>

<button>Add</button>

</form>
</body>
</html>