<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login</title>

<link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap" rel="stylesheet">

<style>
:root{
  --bg:#f4f5f7;
  --card:#ffffff;
  --primary:#dc2626;
  --muted:#6b7280;
  --text:#111827;
}

*{
  margin:0;
  padding:0;
  box-sizing:border-box;
  font-family:'Inter',sans-serif;
}

body{
  background:var(--bg);
  min-height:100vh;
  display:flex;
  justify-content:center;
  align-items:center;
}

/* top accent */
.top-accent{
  position:fixed;
  top:0;
  left:0;
  width:100%;
  height:6px;
  background:var(--primary);
}

/* card */
.container{
  background:var(--card);
  width:380px;
  padding:45px;
  border-radius:26px;
  box-shadow:0 30px 80px rgba(0,0,0,.12);
}

/* title */
h2{
  text-align:center;
  font-size:24px;
  color:var(--primary);
  margin-bottom:30px;
}

/* fields */
label{
  font-size:13px;
  color:var(--muted);
  margin-bottom:6px;
  display:block;
}

input{
  width:100%;
  padding:12px;
  border-radius:12px;
  border:1px solid #e5e7eb;
  margin-bottom:20px;
  font-size:14px;
}

input:focus{
  outline:none;
  border-color:var(--primary);
}

/* button */
button{
  width:100%;
  padding:14px;
  border:none;
  border-radius:14px;
  background:var(--primary);
  color:white;
  font-size:15px;
  font-weight:600;
  cursor:pointer;
}

/* footer */
.footer-text{
  text-align:center;
  margin-top:20px;
  font-size:13px;
  color:var(--muted);
}

.footer-text a{
  color:var(--primary);
  text-decoration:none;
  font-weight:600;
}

/* error */
.error-box{
  background:#fee2e2;
  color:#b91c1c;
  padding:12px;
  border-radius:12px;
  margin-bottom:20px;
  text-align:center;
  font-size:13px;
}

/* back */
.back-btn{
  display:block;
  text-align:center;
  margin-top:20px;
  padding:10px;
  border-radius:12px;
  background:#f3f4f6;
  text-decoration:none;
  color:var(--text);
  font-size:13px;
}
</style>
</head>

<body>

<div class="top-accent"></div>

<div class="container">
  <h2>Login</h2>

  <%
    String validation = (String) request.getAttribute("validation");
    if ("invalid".equals(validation)) {
  %>
    <div class="error-box">Invalid email or password</div>
  <%
    }
  %>

  <form action="login" method="post">
    <label>Email</label>
    <input type="email" name="email" required>

    <label>Password</label>
    <input type="password" name="password" required>

    <button type="submit">Login</button>

    <div class="footer-text">
      Don’t have an account? <a href="Register.jsp">Register</a>
    </div>
  </form>

  <a href="restaurant" class="back-btn">← Back</a>
</div>

</body>
</html>
