<%@ page language="java" contentType="text/html;charset=UTF-8"%>

<%@ taglib prefix="form"
uri="http://www.springframework.org/tags/form"%>

<html>

<head>

<title>Edit User</title>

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

h2{
    text-align:center;
    margin-bottom:20px;
}

input, select{
    width:100%;
    padding:12px;
    margin-top:15px;
    border:1px solid #ccc;
    border-radius:5px;
    box-sizing:border-box;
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

.note{
    font-size:13px;
    color:gray;
    margin-top:5px;
}

</style>

</head>

<body>

<div class="container">

<h2>Edit User</h2>

<form:form action="/superadmin/update"
method="post"
modelAttribute="user">

    <!-- USER ID -->
    <form:hidden path="id"/>

    <!-- USERNAME -->
    <form:input
            path="username"
            placeholder="Enter Username"/>

    <!-- EMAIL -->
    <form:input
            path="email"
            placeholder="Enter Email"/>

    <!-- PASSWORD -->
    <form:password
            path="password"
            placeholder="Enter new password if changing"/>

    <div class="note">
        Leave password empty if you do not want to change it.
    </div>

    <!-- ROLE -->
    <form:select path="role">

        <form:option value="USER">
            USER
        </form:option>

        <form:option value="ADMIN">
            ADMIN
        </form:option>

        <form:option value="SUPERADMIN">
            SUPERADMIN
        </form:option>

    </form:select>

    <!-- BUTTON -->
    <button type="submit">
        Update User
    </button>

</form:form>

</div>

</body>

</html>