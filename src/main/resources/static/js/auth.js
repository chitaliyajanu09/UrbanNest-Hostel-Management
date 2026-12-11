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

// Password show/hide with an eye icon on every authentication form.
document.addEventListener("DOMContentLoaded", function () {
    const eyeOpen = '<svg viewBox="0 0 24 24" aria-hidden="true" focusable="false"><path d="M2 12s3.6-7 10-7 10 7 10 7-3.6 7-10 7S2 12 2 12Z"/><circle cx="12" cy="12" r="3"/></svg>';
    const eyeClosed = '<svg viewBox="0 0 24 24" aria-hidden="true" focusable="false"><path d="m3 3 18 18M10.6 10.6a2 2 0 0 0 2.8 2.8"/><path d="M9.9 5.2A10.8 10.8 0 0 1 12 5c6.4 0 10 7 10 7a16 16 0 0 1-3.1 3.8M6.2 6.2C3.5 8 2 12 2 12s3.6 7 10 7c1.4 0 2.7-.3 3.8-.8"/></svg>';

    document.querySelectorAll('input[type="password"]').forEach(function (field) {
        if (field.dataset.eyeToggleAdded === "true") return;
        field.dataset.eyeToggleAdded = "true";

        const wrap = document.createElement("div");
        wrap.className = "password-field-wrap";
        field.parentNode.insertBefore(wrap, field);
        wrap.appendChild(field);

        const toggle = document.createElement("button");
        toggle.type = "button";
        toggle.className = "password-toggle";
        toggle.innerHTML = eyeClosed;
        toggle.setAttribute("aria-label", "Show password");
        toggle.setAttribute("aria-pressed", "false");
        toggle.title = "Show password";
        wrap.appendChild(toggle);

        toggle.addEventListener("click", function () {
            const show = field.type === "password";
            field.type = show ? "text" : "password";
            toggle.innerHTML = show ? eyeOpen : eyeClosed;
            toggle.setAttribute("aria-label", show ? "Hide password" : "Show password");
            toggle.setAttribute("aria-pressed", String(show));
            toggle.title = show ? "Hide password" : "Show password";
            field.focus();
        });
    });

    const registerForm = document.getElementById("registerForm");
    if (registerForm) {
        registerForm.addEventListener("submit", function (event) {
            const password = document.getElementById("password");
            const confirm = document.getElementById("confirmPassword");
            const strong = /^(?=.*[a-z])(?=.*[A-Z])(?=.*\d)(?=.*[^A-Za-z0-9]).{8,}$/;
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
