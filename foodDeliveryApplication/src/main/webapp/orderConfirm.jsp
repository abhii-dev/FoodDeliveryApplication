<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<title>Order Confirmed</title>

<link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap" rel="stylesheet">

<style>
:root{
  --bg:#f4f5f7;
  --card:#ffffff;
  --primary:#dc2626;
  --muted:#6b7280;
}

*{
  margin:0;
  padding:0;
  box-sizing:border-box;
  font-family:'Inter',sans-serif;
}

body{
  background:var(--bg);
  display:flex;
  justify-content:center;
  align-items:center;
  min-height:100vh;
}

/* Top accent */
.top-accent{
  position:fixed;
  top:0;
  left:0;
  width:100%;
  height:6px;
  background:var(--primary);
}

/* Card */
.card{
  background:var(--card);
  padding:50px 45px;
  border-radius:26px;
  box-shadow:0 30px 80px rgba(0,0,0,.12);
  text-align:center;
  max-width:420px;
}

/* Icon */
.icon{
  width:80px;
  height:80px;
  background:#fee2e2;
  color:var(--primary);
  border-radius:50%;
  display:flex;
  align-items:center;
  justify-content:center;
  font-size:40px;
  margin:0 auto 20px;
}

/* Text */
.card h1{
  font-size:24px;
  font-weight:700;
  color:var(--primary);
  margin-bottom:12px;
}

.card p{
  font-size:14px;
  color:var(--muted);
  margin-bottom:10px;
  line-height:1.6;
}

/* Button */
.btn{
  display:inline-block;
  margin-top:25px;
  padding:14px 36px;
  background:var(--primary);
  color:white;
  text-decoration:none;
  border-radius:16px;
  font-size:14px;
  font-weight:600;
  transition:.3s ease;
}

.btn:hover{
  transform:translateY(-3px);
  box-shadow:0 10px 25px rgba(220,38,38,.35);
}
</style>
</head>

<body>

<div class="top-accent"></div>

<div class="card">
  <div class="icon">✓</div>
  <h1>Order Confirmed</h1>
  <p>Your food is being prepared and will be delivered soon.</p>
  <p>Thank you for ordering with us.</p>
  <a href="restaurant" class="btn">Order More</a>
</div>

</body>
</html>
