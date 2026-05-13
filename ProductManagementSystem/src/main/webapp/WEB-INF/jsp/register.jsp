<%@ page language="java" contentType="text/html;charset=UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<html>

<head>

<title>Register</title>

<style>

body{
    background:#f2f2f2;
    font-family:Arial;
}

.container{
    width:380px;
    margin:auto;
    margin-top:60px;
    background:white;
    padding:30px;
    border-radius:10px;
    box-shadow:0px 0px 10px gray;
}

h2{
    text-align:center;
    margin-bottom:20px;
}

input{
    width:100%;
    padding:12px;
    margin-top:15px;
    border:1px solid #ccc;
    border-radius:5px;
}

button{
    width:100%;
    padding:12px;
    margin-top:20px;
    background:#4CAF50;
    color:white;
    border:none;
    border-radius:5px;
    cursor:pointer;
    font-size:16px;
}

button:hover{
    background:#45a049;
}

.error{
    color:red;
    font-size:14px;
    margin-top:5px;
}

.global-error{
    color:red;
    text-align:center;
    margin-top:15px;
}

.success{
    color:green;
    text-align:center;
    margin-top:15px;
}

.link{
    text-align:center;
    margin-top:20px;
}

a{
    text-decoration:none;
}

</style>

</head>

<body>

<div class="container">

<h2>Register</h2>

<form:form action="/register"
method="post"
modelAttribute="user">

<form:input
path="username"
placeholder="Enter Username"/>

<form:errors
path="username"
cssClass="error"/>

<form:input
path="email"
placeholder="Enter Email"/>

<form:errors
path="email"
cssClass="error"/>

<form:password
path="password"
placeholder="Enter Password"/>

<form:errors
path="password"
cssClass="error"/>

<button type="submit">

Register

</button>

</form:form>

<c:if test="${not empty error}">

<p class="global-error">

${error}

</p>

</c:if>

<c:if test="${not empty success}">

<p class="success">

${success}

</p>

</c:if>

<div class="link">

<a href="/">

Already have an account? Login

</a>

</div>

</div>

</body>

</html>