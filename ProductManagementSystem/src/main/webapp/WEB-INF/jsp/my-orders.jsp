<%@ page language="java"
contentType="text/html;charset=UTF-8"%>

<%@ taglib prefix="c"
uri="http://java.sun.com/jsp/jstl/core"%>

<html>

<head>

<title>My Orders</title>

<style>

body{
    background:#f2f2f2;
    font-family:Arial;
    margin:0;
}

/* NAVBAR */

.navbar{
    background:#2196F3;
    padding:15px;
}

.back-btn{
    color:white;
    text-decoration:none;
    font-weight:bold;
    font-size:18px;
}

/* CONTAINER */

.container{
    width:90%;
    margin:auto;
    padding:30px;
}

/* CARD */

.card{
    background:white;
    padding:25px;
    margin-bottom:25px;
    border-radius:10px;
    box-shadow:0 0 10px gray;
}

/* TABLE */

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

/* IMAGE */

.product-img{
    width:70px;
    height:70px;
    object-fit:cover;
}

/* STATUS */

.status{
    color:green;
    font-weight:bold;
}

/* EMPTY */

.empty{
    background:white;
    padding:30px;
    text-align:center;
    border-radius:10px;
    box-shadow:0 0 10px gray;
}

</style>

</head>

<body>

<!-- NAVBAR -->

<div class="navbar">

<a href="/user/dashboard"
class="back-btn">

← Back To Dashboard

</a>

</div>

<div class="container">

<h1>My Orders</h1>

<!-- EMPTY ORDERS -->

<c:if test="${empty orders}">

<div class="empty">

<h2>No Orders Found</h2>

<p>

You have not placed any orders yet.

</p>

</div>

</c:if>

<!-- ORDERS -->

<c:forEach items="${orders}"
var="o">

<div class="card">

<h3>

Order ID :
${o.id}

</h3>

<p>

Status :
<span class="status">

${o.orderStatus}

</span>

</p>

<p>

Total Amount :
₹ ${o.totalAmount}

</p>

<p>

Order Date :
${o.orderDate}

</p>

<h3>Products</h3>

<table>

<tr>

<th>Image</th>
<th>Product</th>
<th>Price</th>
<th>Quantity</th>

</tr>

<c:forEach items="${o.orderItems}"
var="item">

<tr>

<td>

<img src="/product-images/${item.product.image}"
class="product-img">

</td>

<td>

${item.product.name}

</td>

<td>

₹ ${item.price}

</td>

<td>

${item.quantity}

</td>

</tr>

</c:forEach>

</table>

</div>

</c:forEach>

</div>

</body>

</html>