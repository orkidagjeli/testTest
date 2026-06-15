const BASE_URL = "http://localhost:8081/api/auth";

// REGISTER
function register() {

    const data = {
        username: document.getElementById("username").value,
        email: document.getElementById("email").value,
        password: document.getElementById("password").value
    };

    fetch(`${BASE_URL}/register`, {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(data)
    })
    .then(res => {
        if (!res.ok) {
            throw new Error("Registration failed");
        }
        return res.text();
    })
    .then(message => {

        document.getElementById("msg").innerText = message;

        setTimeout(() => {
            window.location.href = "login.html"; // optional page
        }, 1000);
    })
    .catch(err => {
        document.getElementById("msg").innerText = err.message;
    });
}

function login() {

    const email = document.getElementById("loginEmail").value;
    const password = document.getElementById("loginPassword").value;

    const authHeader = "Basic " + btoa(email + ":" + password);

    // Call ANY protected endpoint to verify login
    fetch(`${BASE_URL}/test`, {
        method: "GET",
        headers: {
            "Authorization": authHeader
        }
    })
    .then(res => {

        if (!res.ok) {
            throw new Error("Invalid email or password");
        }

        return res.text();
    })
    .then(message => {

        document.getElementById("loginMsg").innerText =
            "Login successful! Redirecting...";

        // store credentials temporarily (NOT secure, just for learning)
        sessionStorage.setItem("auth", authHeader);

        setTimeout(() => {
            window.location.href = "dashbord.html";
        }, 1000);
    })
    .catch(err => {
        document.getElementById("loginMsg").innerText = err.message;
    });
}