<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Search Product</title>

<style>

*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family: 'Segoe UI', sans-serif;
}

body{
    height:100vh;
    display:flex;
    justify-content:center;
    align-items:center;
    background: linear-gradient(135deg, #1e3c72, #2a5298, #6dd5ed);
    overflow:hidden;
}

/* Background Blur Circles */
body::before,
body::after{
    content:"";
    position:absolute;
    width:300px;
    height:300px;
    border-radius:50%;
    background:rgba(255,255,255,0.15);
    filter:blur(40px);
}

body::before{
    top:-100px;
    left:-100px;
}

body::after{
    bottom:-100px;
    right:-100px;
}

.container{
    position:relative;
    width:420px;
    padding:35px;
    border-radius:20px;
    background:rgba(255,255,255,0.12);
    backdrop-filter:blur(15px);
    box-shadow:0 8px 32px rgba(0,0,0,0.35);
    border:1px solid rgba(255,255,255,0.2);
    color:white;
    animation:fadeIn 1s ease;
}

@keyframes fadeIn{
    from{
        opacity:0;
        transform:translateY(30px);
    }
    to{
        opacity:1;
        transform:translateY(0);
    }
}

h1{
    text-align:center;
    margin-bottom:25px;
    font-size:32px;
    color:#fff;
    letter-spacing:1px;
}

label{
    display:block;
    margin-bottom:10px;
    font-size:18px;
    font-weight:600;
}

input[type="text"]{
    width:100%;
    padding:14px;
    border:none;
    border-radius:12px;
    outline:none;
    font-size:16px;
    margin-bottom:20px;
    background:rgba(255,255,255,0.2);
    color:white;
    transition:0.3s;
}

input[type="text"]::placeholder{
    color:#eee;
}

input[type="text"]:focus{
    background:rgba(255,255,255,0.3);
    box-shadow:0 0 10px #6dd5ed;
}

input[type="submit"]{
    width:100%;
    padding:14px;
    border:none;
    border-radius:12px;
    background:linear-gradient(to right, #00c6ff, #0072ff);
    color:white;
    font-size:18px;
    font-weight:bold;
    cursor:pointer;
    transition:0.3s;
}

input[type="submit"]:hover{
    transform:scale(1.03);
    box-shadow:0 0 15px #00c6ff;
}

.result-box{
    margin-top:25px;
    padding:20px;
    border-radius:15px;
    background:rgba(255,255,255,0.15);
    box-shadow:0 4px 15px rgba(0,0,0,0.2);
}

.result-box h2{
    font-size:18px;
    margin:10px 0;
    color:#fff;
}

.result-box span{
    color:#ffe082;
    font-weight:bold;
}

.message{
    text-align:center;
    margin-top:15px;
    color:#ffeb3b;
    font-size:20px;
    font-weight:bold;
}

</style>

</head>

<body>

<div class="container">

    <h1>📦 Search Product</h1>

    <form action="save">

        <label>Enter Product ID</label>

        <input type="text" name="id" placeholder="Enter Product ID">

        <input type="submit" value="Search Product">

    </form>

    <div class="result-box">

        <h2>Product ID : <span>${Product.productId}</span></h2>

        <h2>Product Name : <span>${Product.productName}</span></h2>

        <h2>Brand : <span>${Product.brand}</span></h2>

        <h2>Price : <span>₹ ${Product.price}</span></h2>

        <h2>Quantity : <span>${Product.quantity}</span></h2>

        <h2>Category : <span>${Product.category}</span></h2>

    </div>

    <div class="message">
        ${mgs}
    </div>

</div>

</body>
</html>