<%@ page language="java"
contentType="text/html;charset=UTF-8"%>

<%@ taglib prefix="form"
uri="http://www.springframework.org/tags/form"%>

<html>

<head>

<title>Edit Category</title>

<style>

body{
    background:#f2f2f2;
    font-family:Arial;
}

.container{
    width:400px;
    margin:auto;
    margin-top:60px;
    background:white;
    padding:30px;
    border-radius:10px;
    box-shadow:0px 0px 10px gray;
}

input, textarea{
    width:100%;
    padding:12px;
    margin-top:15px;
}

button{
    width:100%;
    padding:12px;
    margin-top:20px;
    background:#4CAF50;
    color:white;
    border:none;
}

</style>

</head>

<body>

<div class="container">

<h2>Edit Category</h2>

<form:form action="/superadmin/update-category"
method="post"
modelAttribute="category">

<form:hidden path="id"/>

<form:input path="name"/>

<form:textarea path="description"/>

<button type="submit">

Update Category

</button>

</form:form>

</div>

</body>

</html>