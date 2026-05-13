<%@ page language="java"
contentType="text/html;charset=UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core"
prefix="c"%>

<%@ taglib prefix="form"
uri="http://www.springframework.org/tags/form"%>

<html>

<head>

<title>Super Admin Dashboard</title>

<style>

body{
    margin:0;
    background:#f2f2f2;
    font-family:Arial;
}

.navbar{
    background:#2196F3;
    padding:15px;
    display:flex;
    gap:30px;
}

.navbar a{
    color:white;
    text-decoration:none;
    font-weight:bold;
}

.container{
    width:95%;
    margin:auto;
    padding:20px;
}

.card{
    background:white;
    padding:20px;
    border-radius:10px;
    box-shadow:0px 0px 10px gray;
    margin-bottom:30px;
}

h2{
    margin-bottom:20px;
}

input, textarea, select{
    width:100%;
    padding:12px;
    margin-top:10px;
    border:1px solid #ccc;
    border-radius:5px;
    box-sizing:border-box;
}

button{
    width:100%;
    padding:12px;
    margin-top:15px;
    background:#2196F3;
    color:white;
    border:none;
    border-radius:5px;
    cursor:pointer;
}

button:hover{
    background:#1976D2;
}

table{
    width:100%;
    border-collapse:collapse;
}

table th{
    background:#2196F3;
    color:white;
    padding:12px;
}

table td{
    border:1px solid #ddd;
    padding:12px;
}

.action-btn{
    padding:8px 14px;
    color:white;
    text-decoration:none;
    border-radius:5px;
    margin-right:5px;
}

.edit{
    background:orange;
}

.delete{
    background:red;
}

.error{
    color:red;
    margin-top:10px;
    font-size:14px;
    font-weight:bold;
}

.success{
    color:green;
    margin-top:10px;
    font-size:14px;
    font-weight:bold;
}

.section{
    margin-top:40px;
}

</style>

</head>

<body>

<div class="navbar">

<a href="#users">
Manage Users
</a>

<a href="#categories">
Manage Categories
</a>

<a href="#orders">
Manage Orders
</a>

</div>

<div class="container">

<!-- ================= USERS SECTION ================= -->

<div id="users"
class="section">

<div class="card">

<h2>Manage Users</h2>

<form:form action="/superadmin/save-user"
method="post"
modelAttribute="user">

<form:input path="username"
placeholder="Enter Username"/>

<form:errors path="username"
cssClass="error"/>

<form:input path="email"
placeholder="Enter Email"/>

<form:errors path="email"
cssClass="error"/>

<form:password path="password"
placeholder="Enter Password"/>

<form:errors path="password"
cssClass="error"/>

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

<button type="submit">
Save User
</button>

</form:form>

<!-- USER ERROR -->

<c:if test="${not empty userError}">

<p class="error">

${userError}

</p>

</c:if>

<!-- USER SUCCESS -->

<c:if test="${not empty userSuccess}">

<p class="success">

${userSuccess}

</p>

</c:if>

</div>

<!-- USERS TABLE -->

<div class="card">

<h2>All Users</h2>

<table>

<tr>

<th>ID</th>
<th>Username</th>
<th>Email</th>
<th>Role</th>
<th>Action</th>

</tr>

<c:forEach items="${users}"
var="u">

<tr>

<td>${u.id}</td>

<td>${u.username}</td>

<td>${u.email}</td>

<td>${u.role}</td>

<td>

<a href="/superadmin/edit/${u.id}"
class="action-btn edit">

Edit

</a>

<a href="/superadmin/delete/${u.id}"
class="action-btn delete"
onclick="return confirm('Delete this user?')">

Delete

</a>

</td>

</tr>

</c:forEach>

</table>

</div>

</div>

<!-- ================= CATEGORY SECTION ================= -->

<div id="categories"
class="section">

<div class="card">

<h2>Manage Categories</h2>

<form:form action="/superadmin/save-category"
method="post"
modelAttribute="category">

<form:input path="name"
placeholder="Enter Category Name"/>

<form:errors path="name"
cssClass="error"/>

<form:textarea path="description"
placeholder="Enter Description"/>

<form:errors path="description"
cssClass="error"/>

<button type="submit">

Save Category

</button>

</form:form>

<!-- CATEGORY ERROR -->

<c:if test="${not empty categoryError}">

<p class="error">

${categoryError}

</p>

</c:if>

<!-- CATEGORY SUCCESS -->

<c:if test="${not empty categorySuccess}">

<p class="success">

${categorySuccess}

</p>

</c:if>

</div>

<!-- CATEGORY TABLE -->

<div class="card">

<h2>All Categories</h2>

<table>

<tr>

<th>ID</th>
<th>Name</th>
<th>Description</th>
<th>Action</th>

</tr>

<c:forEach items="${categories}"
var="c">

<tr>

<td>${c.id}</td>

<td>${c.name}</td>

<td>${c.description}</td>

<td>

<a href="/superadmin/edit-category/${c.id}"
class="action-btn edit">

Edit

</a>

<a href="/superadmin/delete-category/${c.id}"
class="action-btn delete"
onclick="return confirm('Delete this category?')">

Delete

</a>

</td>

</tr>

</c:forEach>

</table>

</div>

</div>

<!-- ================= ORDER SECTION ================= -->

<div id="orders"
class="section">

<div class="card">

<h2>Manage Orders</h2>

<table>

<tr>

<th>Order ID</th>
<th>User</th>
<th>Products</th>
<th>Total</th>
<th>Status</th>
<th>Date</th>
<th>Action</th>

</tr>

<c:forEach items="${orders}"
var="o">

<tr>

<td>${o.id}</td>

<td>

${o.user.username}

</td>

<td>

<c:forEach items="${o.orderItems}"
var="item">

${item.product.name}

(Qty:
${item.quantity})

<br><br>

</c:forEach>

</td>

<td>

₹ ${o.totalAmount}

</td>

<td>

${o.orderStatus}

</td>

<td>

${o.orderDate}

</td>

<td>

<a href="/superadmin/delete-order/${o.id}"
class="action-btn delete"
onclick="return confirm('Delete this order?')">

Done

</a>

</td>

</tr>

</c:forEach>

</table>

</div>

</div>

</div>

</body>

</html>