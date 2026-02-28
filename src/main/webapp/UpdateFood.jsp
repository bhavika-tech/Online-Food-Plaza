<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.6/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-4Q6Gf2aSP4eDXB8Miphtr37CMZZQ5oXLH2yaXMJ2w8e2ZtHTl7GptT4jmndRuHDT" crossorigin="anonymous">
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.6/dist/js/bootstrap.bundle.min.js" integrity="sha384-j1CDi7MgGQ12Z7Qab0qlWQ/Qqz24Gc6BM0thvEMVjHnfYGF0rmFCozFSxQBxwHKO" crossorigin="anonymous"></script>
</head>
<body>
<jsp:include page="Header.jsp"></jsp:include>
<h1>I am on Update Food page</h1>

<form action="FoodServlet" method="post">
<input type="hidden" name="process" value="editFood">
<table class="table table-success">

<tr>
<th>Id</th>
<td><input type="text" class="form-control" name="foodId" value="${foodObj.foodId}"readonly="readonly">
</tr>

<tr>
<th>Name</th>
<td><input type="text" class="form-control" name="foodName" value="${foodObj.foodName}"></td>
</tr>

<tr>
<th>Type</th>
<td><input type="text" class="form-control" name="foodType" value="${foodObj.foodName}"></td>
</tr>

<tr>
<th>Category</th>
<td><input type="text" class="form-control" name="foodCategory" value="${foodObj.foodCategory}"></td>
</tr>

<tr>
<th>Description</th>
<td><input type="text" class="form-control" name="foodDesc" value="${foodObj.foodDesc}"></td>
</tr>

<tr>
<th>Price</th>
<td><input type="text" class="form-control" name="foodPrice" value="${foodObj.foodPrice}"></td>
</tr>

<tr>
<th>image</th>
<td><input type="text" class="form-control" name="image" value="${foodObj.image}"></td>
</tr>


<tr>
<td><input class="btn btn-outline-danger" type="reset" value="Clear"></td>
<td><input class="btn btn-outline-warning" type="submit" value="Update"></td>
</tr>


</table>

</form>
<jsp:include page="Footer.jsp"></jsp:include>
</body>
</html>