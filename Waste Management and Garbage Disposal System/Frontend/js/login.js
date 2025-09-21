document.getElementById("loginForm").addEventListener("submit", async function (e) {
    e.preventDefault();

    const email = document.getElementById("email").value;
    const password = document.getElementById("password").value;

    try {
        const response = await fetch("http://localhost:8080/api/auth/login", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({ email, password })
        });

        const result = await response.text();
        if (result === "Login successful") {
            alert("✅ Login successful!");
            // Redirect to dashboard
            window.location.href = "dashboard.html";
        } else {
            alert("❌ Invalid credentials");
        }
    } catch (error) {
        console.error("Error:", error);
        alert("Server error!");
    }
});
