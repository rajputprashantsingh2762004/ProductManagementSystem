<%@ page language="java" contentType="text/html;charset=UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<html>

<head>

<title>Login</title>

<style>

body{
    background:#f2f2f2;
    font-family:Arial;
}

.container{
    width:350px;
    margin:auto;
    margin-top:100px;
    background:white;
    padding:30px;
    border-radius:10px;
    box-shadow:0px 0px 10px gray;
}

h2{
    text-align:center;
}

input{
    width:100%;
    padding:12px;
    margin-top:15px;
}

button{
    width:100%;
    padding:12px;
    margin-top:20px;
    background:#2196F3;
    color:white;
    border:none;
    cursor:pointer;
}

.error{
    color:red;
    margin-top:5px;
    font-size:14px;
}

.global-error{
    color:red;
    text-align:center;
    margin-top:15px;
}

.link{
    text-align:center;
    margin-top:15px;
}

</style>

</head>

<body>

<div class="container">

<h2>Login</h2>

<form:form action="/login"
method="post"
modelAttribute="userDTO">

<form:input path="email"
placeholder="Enter Email"/>

<form:errors path="email"
cssClass="error"/>

<form:password path="password"
placeholder="Enter Password"/>

<form:errors path="password"
cssClass="error"/>

<button type="submit">

Login

</button>

</form:form>

<c:if test="${not empty error}">

<p class="global-error">

${error}

</p>

</c:if>

<div class="link">

<a href="/register">

Create Account

</a>

</div>

</div>

</body>

</html>