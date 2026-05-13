<%@ page language="java"
contentType="text/html;charset=UTF-8"%>

<%@ taglib prefix="c"
uri="http://java.sun.com/jsp/jstl/core"%>

<html>

<head>

<title>Cart</title>

<style>

body{
    font-family:Arial;
    margin:0;
    background:#f2f2f2;
}

.navbar{
    background:#2196F3;
    padding:15px;
    display:flex;
    gap:30px;
}
.checkout-btn{
    width:100%;
    padding:15px;
    background:green;
    color:white;
    border:none;
    font-size:18px;
    margin-top:20px;
    cursor:pointer;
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

table{
    width:100%;
    border-collapse:collapse;
    background:white;
}

table th{
    background:#2196F3;
    color:white;
    padding:15px;
}

table td{
    padding:15px;
    border:1px solid #ddd;
    text-align:center;
}

.product-img{
    width:80px;
    height:80px;
    object-fit:cover;
}

.btn{
    padding:8px 12px;
    text-decoration:none;
    color:white;
    border-radius:5px;
}

.add-btn{
    background:green;
}

.remove-btn{
    background:orange;
}

.delete-btn{
    background:red;
}

.order-btn{
    background:#2196F3;
    padding:15px 20px;
    display:inline-block;
    margin-top:20px;
    color:white;
    text-decoration:none;
    border-radius:5px;
}

</style>

</head>

<body>

<div class="navbar">

<a href="/user/dashboard">

Products

</a>

<a href="/cart">

Cart

</a>

<a href="/user/dashboard"
class="back-btn">

← Back To Dashboard

</a>

</div>

<div class="container">

<h2>Your Cart</h2>

<table>

<tr>

<th>Image</th>
<th>Product</th>
<th>Price</th>
<th>Quantity</th>
<th>Add</th>
<th>Remove</th>
<th>Delete</th>

</tr>

<c:forEach items="${cart.cartItems}"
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

₹ ${item.product.price}

</td>

<td>

${item.quantity}

</td>

<td>

<a href="/cart/increase/${item.id}"
class="btn add-btn">

+

</a>

</td>

<td>

<a href="/cart/decrease/${item.id}"
class="btn remove-btn">

-

</a>

</td>

<td>

<a href="/cart/delete/${item.id}"
class="btn delete-btn">

Delete

</a>

</td>

</tr>

</c:forEach>

</table>

<a href="/checkout">

<button class="checkout-btn">

Proceed To Checkout

</button>

</a>

</div>

</body>

</html>