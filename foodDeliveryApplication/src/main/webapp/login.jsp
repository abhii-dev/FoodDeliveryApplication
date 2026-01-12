<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login</title>

<style>
* {
    box-sizing: border-box;
    font-family: "Segoe UI", sans-serif;
}

body {
    margin: 0;
    height: 100vh;
    background: linear-gradient(135deg, #141E30, #243B55);
    display: flex;
    justify-content: center;
    align-items: center;
}

.container {
    background: #fff;
    width: 360px;
    padding: 40px;
    border-radius: 12px;
    box-shadow: 0 15px 30px rgba(0,0,0,0.3);
}

h2 {
    text-align: center;
    margin-bottom: 25px;
    color: #333;
}

label {
    display: block;
    margin-bottom: 6px;
    font-weight: 600;
}

input {
    width: 100%;
    padding: 10px;
    margin-bottom: 18px;
    border-radius: 6px;
    border: 1px solid #ccc;
    font-size: 14px;
}

input:focus {
    border-color: #243B55;
    outline: none;
}

button {
    width: 100%;
    padding: 12px;
    border: none;
    border-radius: 8px;
    background: #243B55;
    color: white;
    font-size: 16px;
    cursor: pointer;
    font-weight: bold;
}

button:hover {
    background: #141E30;
}

.footer-text {
    text-align: center;
    margin-top: 15px;
    font-size: 14px;
}

.error-box {
    background: #ffdddd;
    color: #b00000;
    padding: 10px;
    margin-bottom: 15px;
    border-radius: 6px;
    text-align: center;
}
.back-btn {
    display: block;
    width: 100%;
    text-align: center;
    margin-top: 15px;
    padding: 10px;
    border-radius: 8px;
    background: #eee;
    text-decoration: none;
    color: #333;
    font-weight: 600;
    transition: 0.3s;
}

.back-btn:hover {
    background: #ddd;
}

</style>

</head>

<body>

<div class="container">
    <h2>Login</h2>

    <!-- ===== BACKEND ERROR HANDLING ===== -->
    <%
        String validation = (String) request.getAttribute("validation");

        if ("invalid".equals(validation)) {
    %>
        <div class="error-box">
            Invalid email or password!
        </div>
    <%
        }
    %>

    <!-- ===== LOGIN FORM ===== -->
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
    <a href="restaurant" class="back-btn">← Back to Restaurants</a>
    
</div>

</body>
</html>
