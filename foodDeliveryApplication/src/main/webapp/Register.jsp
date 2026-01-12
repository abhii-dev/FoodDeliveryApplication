<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Register</title>

<style>
* {
    box-sizing: border-box;
    font-family: "Segoe UI", sans-serif;
}

body {
    margin: 0;
    height: 100vh;
    background: linear-gradient(135deg, #6a11cb, #2575fc);
    display: flex;
    justify-content: center;
    align-items: center;
}

.container {
    background: #fff;
    width: 380px;
    padding: 40px;
    border-radius: 12px;
    box-shadow: 0 15px 30px rgba(0,0,0,0.2);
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
    border-color: #2575fc;
    outline: none;
}

button {
    width: 100%;
    padding: 12px;
    border: none;
    border-radius: 8px;
    background: #2575fc;
    color: white;
    font-size: 16px;
    cursor: pointer;
    font-weight: bold;
}

button:hover {
    background: #1a5fd0;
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
</style>

</head>

<body>

<div class="container">
    <h2>Create Account</h2>

    <!-- ================= ERROR HANDLING ================= -->
    <%
        String userExists = (String) request.getAttribute("userExists");
        String error = request.getParameter("error");

        if (userExists != null) {
    %>
        <div class="error-box">
            Email already registered!
        </div>
    <%
        }

        if ("phone_exists".equals(error)) {
    %>
        <div class="error-box">
            Phone number already registered!
        </div>
    <%
        } else if ("name_exists".equals(error)) {
    %>
        <div class="error-box">
            Username already taken!
        </div>
    <%
        }
    %>

    <!-- ================= REGISTER FORM ================= -->
    <form action="register" method="post">

        <label>Name</label>
        <input type="text" name="name" required>

        <label>Email</label>
        <input type="email" name="email" required>

        <label>Phone</label>
        <input type="text" name="phone" required>

        <label>Password</label>
        <input type="password" name="password" required>

        <label>City</label>
        <input type="text" name="city" required>

       <button type="submit">Register</button>

        <div class="footer-text">
            Already have an account? <a href="login.jsp">Login</a>
        </div>

    </form>
</div>

</body>
</html>
