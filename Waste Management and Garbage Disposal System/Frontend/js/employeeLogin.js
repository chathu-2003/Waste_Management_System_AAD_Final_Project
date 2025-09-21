document
  .getElementById("loginForm")
  .addEventListener("submit", async function (e) {
    e.preventDefault();

    const email = document.getElementById("email").value;
    const password = document.getElementById("password").value;
    const loginDto = {
      email: email,
      password: password,
    };

    try {
      const response = await fetch("http://localhost:8080/auth/login", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(loginDto),
      });

      const result = await response.json();
      console.log(result);
      if ("OK" === result.status) {
        alert("✅ Login successful!");
        // Redirect to dashboard
        if (result.data.role === "USER") {
          window.location.href = "../pages/user_dashboard.html";
        }
        if (result.data.role === "ADMIN") {
          window.location.href = "../pages/admin_dashboard.html";
        }
        if (result.data.role === "EMPLOYEE") {
          window.location.href = "../pages/employee_dashboard.html";
        }
      } else {
        alert("❌ Invalid credentials");
      }
    } catch (error) {
      console.error("Error:", error);
      alert("Server error!");
    }
  });
