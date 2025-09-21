 // register.js
document.addEventListener("DOMContentLoaded", () => {
    const form = document.querySelector("form");

    form.addEventListener("submit", async function(e) {
        e.preventDefault();

        // Get form values
        const fullName = document.getElementById("fullname").value.trim();
        const email = document.getElementById("email").value.trim();
        const password = document.getElementById("password").value.trim();
        const confirmPassword = document.getElementById("confirmPassword").value.trim();
        const address = document.getElementById("address").value.trim();

        // Password confirmation check
        if(password !== confirmPassword){
            alert("Passwords do not match!");
            return;
        }

        // Build DTO
        const registerDTO = {
            fullName: fullName,
            email: email,
            password: password,
            address: address
        };

        try {
            const response = await fetch("http://localhost:8080/api/register", {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify(registerDTO)
            });

            const result = await response.text();
            alert(result);

            if(result === "User registered successfully"){
                window.location.href = "login.html";
            }

        } catch (error) {
            console.error("Error:", error);
            alert("Registration failed. Try again later.");
        }
    });
});
