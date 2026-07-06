// Signup Function
function signup() {
    let username = document.getElementById("newUsername").value;
    let password = document.getElementById("newPassword").value;

    if(username === "" || password === "") {
        alert("Please fill all fields");
    } else {
        localStorage.setItem("username", username);
        localStorage.setItem("password", password);
        alert("Signup Successful!");
    }
}

// Login Function
function login() {
    let username = document.getElementById("username").value;
    let password = document.getElementById("password").value;

    let storedUser = localStorage.getItem("username");
    let storedPass = localStorage.getItem("password");

    if(username === storedUser && password === storedPass) {
      alert("Login Successful!");
      window.location.href = "home.html";
    } else {
        alert("Invalid Credentials");
    }
}