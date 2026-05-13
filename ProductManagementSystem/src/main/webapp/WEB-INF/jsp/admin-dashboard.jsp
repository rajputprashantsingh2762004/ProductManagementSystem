<%@ page language="java"
contentType="text/html;charset=UTF-8"%>

<%@ taglib prefix="c"
uri="http://java.sun.com/jsp/jstl/core"%>

<%@ taglib prefix="form"
uri="http://www.springframework.org/tags/form"%>

<html>

<head>

<title>Admin Dashboard</title>

<style>

body{
    background:#f2f2f2;
    font-family:Arial;
    margin:0;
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
    font-size:18px;
}

.container{
    width:95%;
    margin:auto;
    padding:20px;
}

.card{
    background:white;
    padding:20px;
    margin-bottom:30px;
    border-radius:10px;
    box-shadow:0px 0px 10px gray;
}

.section-title{
    margin-top:40px;
    color:#2196F3;
}

input, select{
    width:100%;
    padding:12px;
    margin-top:10px;
    border:1px solid #ccc;
    border-radius:5px;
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
    background:#0b7dda;
}

table{
    width:100%;
    border-collapse:collapse;
    margin-top:20px;
}

table th{
    background:#2196F3;
    color:white;
    padding:12px;
}

table td{
    border:1px solid #ddd;
    padding:12px;
    text-align:center;
}

.product-img{
    width:80px;
    height:80px;
    object-fit:cover;
    border-radius:5px;
}

.available{
    color:green;
    font-weight:bold;
}

.not-available{
    color:red;
    font-weight:bold;
}

.edit-btn{
    background:orange;
    padding:8px 14px;
    color:white;
    text-decoration:none;
    border-radius:5px;
    margin-right:5px;
}

.delete-btn{
    background:red;
    padding:8px 14px;
    color:white;
    text-decoration:none;
    border-radius:5px;
}

.inventory-btn{
    background:#4CAF50;
    padding:8px 14px;
    color:white;
    text-decoration:none;
    border-radius:5px;
}

</style>

</head>

<body>

<!-- NAVBAR -->

<div class="navbar">

<a href="#product-section">
Manage Products
</a>

<a href="#inventory-section">
Manage Inventory
</a>

</div>

<div class="container">

<!-- ================= PRODUCT SECTION ================= -->

<h1 id="product-section"
class="section-title">

Manage Products

</h1>

<!-- ADD PRODUCT -->

<div class="card">

<h2>Add Product</h2>

<form:form
action="/admin/save-product"
method="post"
modelAttribute="product"
enctype="multipart/form-data">

<form:input path="name"
placeholder="Enter Product Name"/>

<form:input path="price"
placeholder="Enter Product Price"/>

<form:select path="categoryId">

<form:option value="">
Select Category
</form:option>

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

Save Product

</button>

</form:form>

</div>

<!-- PRODUCT TABLE -->

<div class="card">

<h2>All Products</h2>

<table>

<tr>

<th>ID</th>
<th>Image</th>
<th>Name</th>
<th>Category</th>
<th>Price</th>
<th>Available</th>
<th>Actions</th>

</tr>

<c:forEach items="${products}"
var="p">

<tr>

<td>${p.id}</td>

<td>

<img src="/product-images/${p.image}"
class="product-img">

</td>

<td>${p.name}</td>

<td>${p.category.name}</td>

<td>₹ ${p.price}</td>

<td>

<c:choose>

<c:when test="${p.inventory.available}">

<span class="available">

YES

</span>

</c:when>

<c:otherwise>

<span class="not-available">

NO

</span>

</c:otherwise>

</c:choose>

</td>

<td>

<a href="/admin/edit-product/${p.id}"
class="edit-btn">

Edit

</a>

<a href="/admin/delete-product/${p.id}"
class="delete-btn">

Delete

</a>

</td>

</tr>

</c:forEach>

</table>

</div>

<!-- ================= INVENTORY SECTION ================= -->

<h1 id="inventory-section"
class="section-title">

Manage Inventory

</h1>

<!-- ADD INVENTORY -->

<div class="card">

<h2>Add Inventory</h2>

<form action="/admin/add-inventory"
method="post">

<select name="productId">

<option value="">
Select Product
</option>

<c:forEach items="${products}"
var="p">

<option value="${p.id}">

${p.name}

</option>

</c:forEach>

</select>

<input type="number"
name="quantity"
placeholder="Enter Quantity"/>

<button type="submit">

Add Inventory

</button>

</form>

</div>

<!-- INVENTORY TABLE -->

<div class="card">

<h2>Inventory Details</h2>

<table>

<tr>

<th>Inventory ID</th>
<th>Product Name</th>
<th>Quantity</th>
<th>Available</th>
<th>Actions</th>

</tr>

<c:forEach items="${inventories}"
var="inventory">

<tr>

<td>${inventory.id}</td>

<td>${inventory.product.name}</td>

<td>${inventory.quantity}</td>

<td>

<c:choose>

<c:when test="${inventory.available}">

<span class="available">

YES

</span>

</c:when>

<c:otherwise>

<span class="not-available">

NO

</span>

</c:otherwise>

</c:choose>

</td>

<td>

<a href="/admin/edit-inventory/${inventory.id}"
class="inventory-btn">

Edit Inventory

</a>



</td>

</tr>

</c:forEach>

</table>

</div>

</div>

</body>

</html>