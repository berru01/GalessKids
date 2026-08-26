function toggleSidebar() {
    document
        .getElementById('sidebar')
        .classList.toggle('show');
}

function toggleSubmenu(element) {

    const submenu =
        element.nextElementSibling;

    const isExpanded =
        element.classList.contains('expanded');

    document
        .querySelectorAll('.submenu')
        .forEach(sub =>
            sub.classList.remove('show'));

    document
        .querySelectorAll('.nav-link')
        .forEach(link =>
            link.classList.remove('expanded'));

    if (!isExpanded) {

        submenu.classList.add('show');

        element.classList.add('expanded');
    }
}
/*
 // Toggle Sidebar en móvil
        function toggleSidebar() {
            document.getElementById('sidebar').classList.toggle('show');
        }

        // Toggle Submenú
        function toggleSubmenu(element) {
            const submenu = element.nextElementSibling;
            const isExpanded = element.classList.contains('expanded');
            
            // Cerrar todos los submenús
            document.querySelectorAll('.submenu').forEach(sub => {
                sub.classList.remove('show');
            });
            document.querySelectorAll('.nav-link').forEach(link => {
                link.classList.remove('expanded');
            });
            
            // Abrir el seleccionado si no estaba abierto
            if (!isExpanded) {
                submenu.classList.add('show');
                element.classList.add('expanded');
            }
        }

 */


//
// Cerrar sidebar al hacer clic fuera en móvil
        document.addEventListener('click', function(e) {
            const sidebar = document.getElementById('sidebar');
            const toggle = document.querySelector('.menu-toggle');
            
            if (window.innerWidth <= 1200 && 
                !sidebar.contains(e.target) && 
                !toggle.contains(e.target) && 
                sidebar.classList.contains('show')) {
                sidebar.classList.remove('show');
            }
        });

