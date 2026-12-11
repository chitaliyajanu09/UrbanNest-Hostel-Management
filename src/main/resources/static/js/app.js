document.querySelectorAll(".eye").forEach(button => {
  button.addEventListener("click", () => {
    const input = document.getElementById(button.dataset.target);
    const showing = input.type === "password";
    input.type = showing ? "text" : "password";
    button.classList.toggle("is-visible", showing);
    button.setAttribute("aria-label", showing ? "Hide password" : "Show password");
    button.innerHTML = showing
      ? '<svg viewBox="0 0 24 24"><path d="M3 3l18 18M10.6 10.6a2 2 0 002.8 2.8"/><path d="M9.9 5.2A10.8 10.8 0 0112 5c6.4 0 10 7 10 7a17 17 0 01-3.1 3.8M6.2 6.2C3.5 8 2 12 2 12s3.6 7 10 7c1 0 1.9-.2 2.8-.5"/></svg>'
      : '<svg viewBox="0 0 24 24"><path d="M2 12s3.6-7 10-7 10 7 10 7-3.6 7-10 7S2 12 2 12Z"/><circle cx="12" cy="12" r="3"/></svg>';
  });
});
const form = document.querySelector('form[action*="register"]');
if (form) form.addEventListener("submit", e => {
 const p = document.getElementById("password"), c = document.getElementById("confirmPassword");
 if (p && c && p.value !== c.value) { e.preventDefault(); alert("Passwords do not match."); c.focus(); }
});
