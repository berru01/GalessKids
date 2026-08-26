// 1. Al cargar la página, aplica el tema guardado en TODO el sitio
document.addEventListener("DOMContentLoaded", () => {
    const savedTheme = localStorage.getItem("theme") || "light";
    document.documentElement.setAttribute("data-bs-theme", savedTheme);
    updateThemeIcon(savedTheme);
});

// 2. Función que se ejecuta al hacer clic en el botón de la luna
function toggleTheme() {
    const currentTheme = document.documentElement.getAttribute("data-bs-theme");
    const newTheme = currentTheme === "dark" ? "light" : "dark";
    
    document.documentElement.setAttribute("data-bs-theme", newTheme);
    localStorage.setItem("theme", newTheme); // Guarda la opción para las otras pantallas
    updateThemeIcon(newTheme);
}

// 3. Cambia el icono visualmente (Luna / Sol)
function updateThemeIcon(theme) {
    const icon = document.getElementById("theme-icon");
    if (!icon) return;
    
    if (theme === "dark") {
        icon.className = "bi bi-sun"; 
    } else {
        icon.className = "bi bi-moon"; 
    }
}