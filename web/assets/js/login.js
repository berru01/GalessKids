const btnSignIn = document.getElementById("sign-in");
const btnSignUp = document.getElementById("sign-up");
const containerRegister = document.querySelector(".register");
const containerLogin = document.querySelector(".login");

// Cambiar a Login
btnSignIn.addEventListener("click", () => {
    containerRegister.classList.add("hide");
    containerLogin.classList.remove("hide");
});

// Cambiar a Registro
btnSignUp.addEventListener("click", () => {
    containerLogin.classList.add("hide");
    containerRegister.classList.remove("hide");
});


// --- FORMULARIO DE REGISTRO ---
const formRegister = document.getElementById("formRegister");

formRegister.addEventListener("submit", function(e) {
    e.preventDefault();

    if (!formRegister.checkValidity()) {
        formRegister.reportValidity();
        return;
    }

    alert("Registro exitoso. Ahora inicia sesión.");

    //volver al login
    containerRegister.classList.add("hide");
    containerLogin.classList.remove("hide");

    formRegister.reset();
});


//Validacion para ingresar a la pagina web
const loginForm = document.getElementById('formLogin');

loginForm.addEventListener('submit', function(event) {
    event.preventDefault(); // Evita que el formulario se envíe de forma tradicional

    const emailInput = document.getElementById('email').value;
    const passwordInput = document.getElementById('password').value;

    // Las credenciales correctas
    const correctUsername = 'nelson@gmail.com';
    const correctPassword = '123456';

    if (emailInput === correctUsername && passwordInput === correctPassword) {
        // Redirige al menú principal si las credenciales son correctas
        window.location.href = 'dashboard.jsp';
    } else {
        alert('Nombre de usuario o contraseña incorrectos.');
    }
});


//Redirigir al menú
document.querySelector(".fa-glasses").addEventListener("click", () => {
    window.location.href = "index.html";
});


// Redirigir al menú al hacer clic en cualquier ícono
//document.querySelectorAll(".icons i").forEach(icon => {
   // icon.addEventListener("click", () => {
    //    window.location.href = "menu.html"; // Cambiar por tu archivo real
   // });
//});



