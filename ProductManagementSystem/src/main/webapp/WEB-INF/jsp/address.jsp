<%@ page language="java"
contentType="text/html;charset=UTF-8"%>

<%@ taglib prefix="form"
uri="http://www.springframework.org/tags/form"%>

<html>

<head>

<title>Add Address</title>

<style>

body{
    background:#f2f2f2;
    font-family:Arial;
}

.container{
    width:500px;
    margin:40px auto;
}

.card{
    background:white;
    padding:30px;
    border-radius:10px;
    box-shadow:0 0 10px gray;
}

input, textarea{
    width:100%;
    padding:12px;
    margin-top:12px;
}

button{
    width:100%;
    padding:12px;
    margin-top:15px;
    border:none;
    background:#2196F3;
    color:white;
    font-size:16px;
}

.back-btn{
    background:#333;
}

</style>

</head>

<body>

<div class="container">

<div class="card">

<h2>Add Address</h2>

<form:form
action="/address/save"
method="post"
modelAttribute="address">

<form:input path="fullName"
placeholder="Full Name"/>

<form:input path="mobile"
placeholder="Mobile Number"/>

<form:textarea path="addressLine"
placeholder="Full Address"/>

<form:input path="city"
placeholder="City"/>

<form:input path="state"
placeholder="State"/>

<form:input path="pincode"
placeholder="Pincode"/>

<button type="submit">

Save Address

</button>

</form:form>

<br>

<a href="/user/dashboard">

<button class="back-btn">

Back To Dashboard

</button>

</a>

</div>

</div>

</body>

</html>