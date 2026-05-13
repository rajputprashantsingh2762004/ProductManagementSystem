<%@ page language="java"
contentType="text/html;charset=UTF-8"%>

<%@ taglib prefix="form"
uri="http://www.springframework.org/tags/form"%>

<%@ taglib prefix="c"
uri="http://java.sun.com/jsp/jstl/core"%>

<html>

<head>

<title>Edit Product</title>

<style>

body{
    background:#f2f2f2;
    font-family:Arial;
}

.container{
    width:50%;
    margin:auto;
    margin-top:40px;
}

.card{
    background:white;
    padding:30px;
    border-radius:10px;
    box-shadow:0px 0px 10px gray;
}

input, select{
    width:100%;
    padding:12px;
    margin-top:10px;
}

button{
    width:100%;
    padding:12px;
    margin-top:20px;
    background:#2196F3;
    color:white;
    border:none;
}

</style>

</head>

<body>

<div class="container">

<div class="card">

<h2>Edit Product</h2>

<form:form
action="/admin/update-product"
method="post"
modelAttribute="product"
enctype="multipart/form-data">

<form:hidden path="id"/>

<form:input path="name"
placeholder="Enter Product Name"/>

<form:input path="price"
placeholder="Enter Price"/>

<form:select path="categoryId">

<c:forEach items="${categories}"
var="cat">

<form:option value="${cat.id}">
${cat.name}
</form:option>

</c:forEach>

</form:select>

<form:input path="imageFile"
type="file"/>

<button type="submit">

Update Product

</button>

</form:form>

</div>

</div>

</body>

</html>