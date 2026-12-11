document.addEventListener("DOMContentLoaded", function () {

    // ==================================================
    // REGISTRATION (UNCHANGED)
    // ==================================================

    const registerForm =
        document.getElementById("registerForm");

    if (registerForm) {
        registerForm.addEventListener(
            "submit",
            async function (event) {
                event.preventDefault();

                const fullName =
                    document.getElementById("fullName").value.trim();

                const email =
                    document.getElementById("email").value.trim();

                const mobile =
                    document.getElementById("mobile").value.trim();

                const password =
                    document.getElementById("password").value;

                const confirmPassword =
                    document.getElementById("confirmPassword").value;

                const message =
                    document.getElementById("message");

                const strongPassword = /^(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9])(?=.*[^A-Za-z0-9]).{8,}$/;
                if (!strongPassword.test(password)) {
                    message.innerText = "Use 8+ characters with uppercase, lowercase, number and special character.";
                    message.style.color = "red";
                    return;
                }

                if (password !== confirmPassword) {
                    message.innerText =
                        "Password and Confirm Password do not match";
                    message.style.color = "red";
                    return;
                }

                const userData = {
                    fullName: fullName,
                    email: email,
                    mobile: mobile,
                    password: password,
                    confirmPassword: confirmPassword
                };

                try {
                    const response = await fetch(
                        "/api/auth/register",
                        {
                            method: "POST",
                            headers: {
                                "Content-Type": "application/json"
                            },
                            body: JSON.stringify(userData)
                        }
                    );

                    const result = await response.text();

                    message.innerText = result;

                    if (result.trim() === "Registration successful") {
                        message.style.color = "green";
                        registerForm.reset();

                        setTimeout(function () {
                            window.location.href = "/api/auth/login";
                        }, 1000);

                    } else {
                        message.style.color = "red";
                    }

                } catch (error) {
                    console.error(error);
                    message.innerText =
                        "Server error. Please try again.";
                    message.style.color = "red";
                }
            }
        );
    }


    // ==================================================
    // LOGIN - STUDENT / ADMIN / PARENT
    // ==================================================

    const loginForm =
        document.getElementById("loginForm");

    if (loginForm) {

        loginForm.addEventListener(
            "submit",
            async function (event) {

                event.preventDefault();

                const email =
                    document.getElementById("loginEmail")
                        .value.trim();

                const password =
                    document.getElementById("loginPassword")
                        .value;

                const role =
                    document.getElementById("loginRole")
                        .value;

                const message =
                    document.getElementById("loginMessage");

                message.innerText = "Please wait...";
                message.style.color = "gray";

                const loginData = {
                    email: email,
                    password: password
                };

                // Parent ke liye alag endpoint
                const loginUrl =
                    role === "PARENT"
                        ? "/api/auth/parent/login"
                        : "/api/auth/login";

                try {

                    const response = await fetch(
                        loginUrl,
                        {
                            method: "POST",
                            headers: {
                                "Content-Type": "application/json"
                            },
                            body: JSON.stringify(loginData)
                        }
                    );

                    const result =
                        await response.text();

                    console.log("Login Response:", result);

                    // ======================================
                    // PARENT LOGIN SUCCESS
                    // ======================================

                    if (
                        role === "PARENT" &&
                        result.trim() === "PARENT_LOGIN_SUCCESS"
                    ) {

                        message.style.color = "green";
                        message.innerText =
                            "Parent login successful";

                        loginForm.reset();

                        setTimeout(function () {
                            window.location.href =
                                "/api/auth/parent/dashboard";
                        }, 500);

                    }

                    // ======================================
                    // ADMIN LOGIN SUCCESS
                    // ======================================

                    else if (
                        role === "ADMIN" &&
                        result.trim() === "ADMIN_LOGIN_SUCCESS"
                    ) {

                        message.style.color = "green";
                        message.innerText =
                            "Admin login successful";

                        loginForm.reset();

                        setTimeout(function () {
                            window.location.href =
                                "/api/admin/dashboard";
                        }, 500);

                    }

                    // ======================================
                    // STUDENT LOGIN SUCCESS
                    // ======================================

                    else if (
                        role === "USER" &&
                        result.trim() === "USER_LOGIN_SUCCESS"
                    ) {

                        message.style.color = "green";
                        message.innerText =
                            "Login successful";

                        loginForm.reset();

                        setTimeout(function () {
                            window.location.href =
                                "/api/auth/dashboard";
                        }, 500);

                    }

                    // ======================================
                    // LOGIN FAILED
                    // ======================================

                    else {

                        message.style.color = "red";
                        message.innerText = result;

                    }

                } catch (error) {

                    console.error(error);

                    message.innerText =
                        "Server error. Please try again.";

                    message.style.color = "red";

                }
            }
        );
    }

});

// Password strength and show/hide controls (all authentication forms)
document.addEventListener("DOMContentLoaded", function () {
    document.querySelectorAll('input[type="password"]').forEach(function (field) {
        const wrap = document.createElement("div");
        wrap.className = "password-field-wrap";
        field.parentNode.insertBefore(wrap, field);
        wrap.appendChild(field);
        const toggle = document.createElement("button");
        toggle.type = "button";
        toggle.className = "password-toggle";
        toggle.textContent = "Show";
        toggle.setAttribute("aria-label", "Show password");
        wrap.appendChild(toggle);
        toggle.addEventListener("click", function () {
            const showing = field.type === "password";
            field.type = showing ? "text" : "password";
            toggle.textContent = showing ? "Hide" : "Show";
            toggle.setAttribute("aria-label", showing ? "Hide password" : "Show password");
        });
    });
    const style = document.createElement("style");
    style.textContent = `.password-field-wrap{position:relative;width:100%;display:flex;align-items:center}.password-field-wrap input{width:100%;padding-right:66px!important}.password-toggle{position:absolute;right:10px;border:0;background:transparent;color:#75563b;font-weight:600;cursor:pointer;padding:6px 8px}.password-toggle:focus-visible{outline:2px solid #75563b;border-radius:4px}`;
    document.head.appendChild(style);
    const registerForm = document.getElementById("registerForm");
    if (registerForm) {
        registerForm.addEventListener("submit", function (event) {
            const password = document.getElementById("password");
            const confirm = document.getElementById("confirmPassword");
            const strong = /^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^A-Za-z0-9]).{8,}$/;
            const message = document.getElementById("message");
            if (!strong.test(password.value)) {
                event.preventDefault();
                message.textContent = "Use 8+ characters with uppercase, lowercase, number and special character.";
                message.style.color = "red";
            } else if (password.value !== confirm.value) {
                event.preventDefault();
                message.textContent = "Password and Confirm Password do not match.";
                message.style.color = "red";
            }
        });
    }
});
