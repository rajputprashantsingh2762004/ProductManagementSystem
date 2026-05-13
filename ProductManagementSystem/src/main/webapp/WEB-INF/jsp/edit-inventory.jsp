<%@ page language="java"
contentType="text/html;charset=UTF-8"%>

<%@ taglib prefix="form"
uri="http://www.springframework.org/tags/form"%>

<html>

<head>

<title>Edit Inventory</title>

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

input{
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

<h2>Edit Inventory</h2>

<form:form
action="/admin/update-inventory"
method="post"
modelAttribute="inventory">

<form:hidden path="id"/>

<form:hidden path="productId"/>

<form:input path="quantity"
placeholder="Enter Quantity"/>

<button type="submit">

Update Inventory

</button>

</form:form>

</div>

</div>

</body>

</html>