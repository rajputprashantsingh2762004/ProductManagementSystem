<%@ page language="java"
contentType="text/html;charset=UTF-8"%>

<%@ taglib prefix="c"
uri="http://java.sun.com/jsp/jstl/core"%>

<html>

<head>

<title>User Dashboard</title>

<style>

body{
    margin:0;
    font-family:Arial;
    background:#f4f4f4;
}

/* NAVBAR */

.navbar{
    background:#2196F3;
    padding:18px;
    display:flex;
    gap:35px;
    align-items:center;
}

.navbar a{
    color:white;
    text-decoration:none;
    font-weight:bold;
    font-size:18px;
}

/* MAIN CONTAINER */

.container{
    width:95%;
    margin:auto;
    padding:25px 0;
}

/* CATEGORY BUTTONS */

.category-bar{
    display:flex;
    gap:12px;
    flex-wrap:wrap;
    margin-bottom:30px;
}

.category-btn{
    background:#333;
    color:white;
    padding:10px 18px;
    text-decoration:none;
    border-radius:6px;
    transition:0.3s;
}

.category-btn:hover{
    background:#2196F3;
}

/* PRODUCT GRID */

.products-grid{

    display:grid;

    grid-template-columns:
    repeat(auto-fit, minmax(320px, 360px));

    justify-content:center;

    gap:30px;
}

/* PRODUCT CARD */

.card{

    background:white;

    border-radius:12px;

    overflow:hidden;

    box-shadow:0 0 12px rgba(0,0,0,0.15);

    transition:0.3s;

    display:flex;

    flex-direction:column;
}

.card:hover{
    transform:translateY(-5px);
}

/* IMAGE */

.product-img{

    width:100%;

    height:260px;

    object-fit:contain;

    background:white;

    padding:15px;

    box-sizing:border-box;

    border-bottom:1px solid #eee;
}

/* CONTENT */

.card-content{

    padding:20px;

    text-align:center;

    flex:1;

    display:flex;

    flex-direction:column;

    justify-content:space-between;
}

.card-content h3{

    margin-top:0;

    margin-bottom:15px;

    font-size:24px;
}

.category{

    font-size:17px;

    color:#555;
}

.price{

    color:#2196F3;

    font-size:28px;

    font-weight:bold;

    margin:15px 0;
}

.inventory{

    font-size:18px;

    margin-bottom:10px;
}

.available{

    color:green;

    font-weight:bold;

    font-size:18px;
}

.not-available{

    color:red;

    font-weight:bold;

    font-size:18px;
}

/* BUTTON */

.cart-btn{

    width:100%;

    padding:14px;

    border:none;

    background:#2196F3;

    color:white;

    border-radius:6px;

    font-size:16px;

    cursor:pointer;

    margin-top:15px;
}

.cart-btn:hover{
    background:#0b7dda;
}

.no-products{

    text-align:center;

    font-size:22px;

    margin-top:40px;

    color:#666;
}

</style>

</head>

<body>

<!-- NAVBAR -->

<div class="navbar">

<a href="/user/dashboard">

Products

</a>

<a href="/cart">

Cart

</a>

<a href="/address">
Address
</a>
<a href="/checkout">
Checkout
</a>
<a href="/order/my-orders">
Orders
</a>
</div>

<div class="container">

<!-- CATEGORY FILTER -->

<h2>Categories</h2>

<div class="category-bar">

<a href="/user/dashboard"
class="category-btn">

All

</a>

<c:forEach items="${categories}"
var="cat">

<a href="/user/dashboard?categoryId=${cat.id}"
class="category-btn">

${cat.name}

</a>

</c:forEach>

</div>

<!-- PRODUCTS -->

<h2>Available Products</h2>

<div class="products-grid">

<c:choose>

<c:when test="${not empty products}">

<c:forEach items="${products}"
var="p">

<div class="card">

<!-- IMAGE -->

<img src="/product-images/${p.image}"
class="product-img">

<!-- CONTENT -->

<div class="card-content">

<div>

<h3>

${p.name}

</h3>

<p class="category">

Category :
${p.category.name}

</p>

<p class="price">

₹ ${p.price}

</p>

</div>

<div>

<c:choose>

<c:when test="${p.inventory != null}">

<p class="inventory">

Inventory :
${p.inventory.quantity}

</p>

<c:choose>

<c:when test="${p.inventory.quantity > 0}">

<p class="available">

Available : YES

</p>

<form action="/cart/add"
method="post">

<input type="hidden"
name="productId"
value="${p.id}">

<button type="submit"
class="cart-btn">

Add To Cart

</button>

</form>

</c:when>

<c:otherwise>

<p class="not-available">

Available : NO

</p>

</c:otherwise>

</c:choose>

</c:when>

<c:otherwise>

<p class="not-available">

Inventory Not Found

</p>

</c:otherwise>

</c:choose>

</div>

</div>

</div>

</c:forEach>

</c:when>

<c:otherwise>

<div class="no-products">

No Products Found

</div>

</c:otherwise>

</c:choose>

</div>

</div>

</body>

</html>