<%@page import="entity.Movie"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<div align="center">
<h1>Movies</h1>
<h3>${message}</h3>
<table border="1px">
<tr>
<th>Name</th>
<th>Image</th>
<th>Ratings</th>
<th>Genre</th>
<th>Action</th>
</tr>

<%
List<Movie> movies = (List) request.getAttribute("movies");
for(Movie movie : movies) {
%>

<tr>
<td> <%=movie.getName() %>  </td>
<td> <img height="100px" width="100px" alt="" src="<%=movie.getMovieLink() %>"> </td>
<td> <%=movie.getRatings() %> </td>
<td> <%=movie.getGenre() %> </td>

<td> <a href="edit?id=<%=movie.getId()  %>"><button>Edit  </button></a>
		<a href="delete?id=<%=movie.getId() %>"> <button> Delete  </button> </a>
 </td>
</tr>

<%
} %>




</table>
</div>

</body>
</html>