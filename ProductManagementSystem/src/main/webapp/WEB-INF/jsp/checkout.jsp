<%@ page language="java"
contentType="text/html;charset=UTF-8"%>

<%@ taglib prefix="c"
uri="http://java.sun.com/jsp/jstl/core"%>

<html>

<head>

<title>Checkout</title>

<style>

body{
    background:#f2f2f2;
    font-family:Arial;
    margin:0;
}

.container{
    width:90%;
    margin:auto;
    padding:30px;
}

.card{
    background:white;
    padding:25px;
    border-radius:10px;
    margin-bottom:25px;
    box-shadow:0 0 10px gray;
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
    text-align:center;
}

.product-img{
    width:70px;
    height:70px;
    object-fit:cover;
}

.total{
    font-size:28px;
    color:green;
    font-weight:bold;
}

.address-box{
    border:1px solid #ddd;
    padding:15px;
    margin-top:15px;
    border-radius:8px;
}

button{
    width:100%;
    padding:15px;
    border:none;
    background:green;
    color:white;
    font-size:18px;
    margin-top:20px;
    cursor:pointer;
}

.back-btn{
    background:#333;
}

</style>

</head>

<body>

<div class="container">

<!-- ORDER SUMMARY -->

<div class="card">

<h2>Order Summary</h2>

<table>

<tr>

<th>Image</th>
<th>Product</th>
<th>Price</th>
<th>Quantity</th>
<th>Total</th>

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

₹ ${item.quantity * item.product.price}

</td>

</tr>

</c:forEach>

</table>

<br>

<p class="total">

Grand Total :
₹ ${total}

</p>

</div>

<!-- ADDRESS SECTION -->

<div class="card">

<h2>Select Address</h2>

<form action="/order/place"
method="post">

<c:forEach items="${addresses}"
var="a">

<div class="address-box">

<input type="radio"
name="addressId"
value="${a.id}"
required>

<b>${a.fullName}</b>

<br><br>

${a.addressLine}

<br>

${a.city},
${a.state}

-

${a.pincode}

<br><br>

Mobile:
${a.mobile}

</div>

</c:forEach>

<c:if test="${empty addresses}">

<div class="address-box">

<h3>No Address Found</h3>

<p>

Please add address first.

</p>

<a href="/address">

<button type="button"
class="back-btn">

Add Address

</button>

</a>

</div>

</c:if>

<button href="" type="submit">

Place Order

</button>

</form>

<br>

<a href="/cart">

<button class="back-btn">

Back To Cart

</button>

</a>

</div>

</div>

</body>

</html>