<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Connexion</title>

    <style>
body {
font-family: Arial, sans-serif;
background-color: #f4f6f8;
height: 100vh;
margin: 0;
display: flex;
justify-content: center;
align-items: center;
}

.login-container {
    width: 100%;
    max-width: 380px;
    animation: fadeIn 0.6s ease-in-out;
}

@keyframes fadeIn {
    from {
        opacity: 0;
        transform: translateY(15px);
    }
    to {
        opacity: 1;
        transform: translateY(0);
    }
}

h2 {
    text-align: center;
    margin-bottom: 20px;
}

.card {
    background-color: #fff;
    padding: 25px;
    border-radius: 8px;
    box-shadow: 0 4px 10px rgba(0,0,0,0.1);
    transition: transform 0.3s ease, opacity 0.3s ease;
}

.card.fade-out {
    opacity: 0;
    transform: scale(0.96);
}

label {
    display: block;
    margin-bottom: 5px;
    font-weight: bold;
}

input {
    width: 100%;
    padding: 8px;
    margin-bottom: 15px;
    border: 1px solid #ccc;
    border-radius: 4px;
    box-sizing: border-box;
}

input:focus {
    outline: none;
    border-color: #007bff;
}

.password-container {
    position: relative;
}

.toggle-password {
    position: absolute;
    right: 8px;
    top: 32px;
    cursor: pointer;
    font-size: 13px;
    color: #007bff;
    user-select: none;
}

.btn {
    width: 100%;
    padding: 10px;
    background-color: #007bff;
    border: none;
    color: white;
    font-weight: bold;
    border-radius: 4px;
    cursor: pointer;
}

.btn:hover {
    opacity: 0.9;
}

.register-link {
    text-align: center;
    margin-top: 15px;
}

.register-link a {
    text-decoration: none;
    color: #007bff;
    font-weight: bold;
}

.error {
    color: red;
    text-align: center;
    margin-top: 10px;
}



.password-group {
    position: relative;
}

.password-group input {
    width: 100%;
    padding: 10px 40px 10px 10px;
    border-radius: 6px;
    border: 1px solid #ccc;
    font-size: 14px;
}

.toggle-eye {
    position: absolute;
    right: 12px;
    top: 50%;
    transform: translateY(-50%);
    cursor: pointer;
    font-size: 18px;
    color: #666;
    transition: 0.3s;
}

.toggle-eye:hover {
    color: #000;
}
     
</style>
</head>
<body>

<div class="login-container">
    

    <div class="card" id="loginCard">
        <form action="login" method="post" onsubmit="return animateLogin();">
			<h2>Connexion</h2>
            <label>Email</label>
            <input type="email" name="email" required>

            <label>Mot de passe</label>
            <div class="form-group password-group">
			    <input type="password" name="password" id="password" required>
			    <span class="toggle-eye" onclick="togglePassword()">
			        👁
			    </span>
			</div>


            <button type="submit" class="btn">Se connecter</button>
        </form>

        <c:if test="${not empty error}">
            <p class="error">${error}</p>
        </c:if>

        <div class="register-link">
            Pas de compte ? <a href="register">Inscription</a>
        </div>
    </div>
</div>

<script>
function togglePassword() {
    const pwd = document.getElementById("password");
    const eye = document.querySelector(".toggle-eye");

    if (pwd.type === "password") {
        pwd.type = "text";
        eye.textContent = " 👁‍🗨";
    } else {
        pwd.type = "password";
        eye.textContent = "👁";
    }
}
</script>



</body>
</html>
