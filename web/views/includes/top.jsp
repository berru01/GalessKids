<%@page contentType="text/html" pageEncoding="UTF-8"%>

<style>
    /* Asegura que el contenedor original sea el punto de referencia */
.header-nav-item.dropdown {
    position: relative;
    cursor: pointer;
    display: inline-flex;
    align-items: center;
    gap: 5px; /* Espacio entre los iconos y el texto */
    padding-bottom: 8px; /* ¡NUEVO! Mantiene el área activa un poco más abajo */
    margin-bottom: -8px; /* ¡NUEVO! Compensa el padding para no mover visualmente tu barra rosa */
}

/* Caja del menú flotante (oculta por defecto) */
.dropdown-menu {
    display: none;
    position: absolute;
    top: 100%; /* Aparece justo debajo de la barra rosa */
    left: 0;
    background-color: #ffffff;
    min-width: 220px;
    box-shadow: 0px 4px 12px rgba(0, 0, 0, 0.15); /* Sombra suave profesional */
    border-radius: 6px;
    padding: 8px 0;
    margin: 0; /* ¡MODIFICADO! Cambiado de 5px a 0 para eliminar el hueco físico */
    list-style: none;
    z-index: 9999; /* Se superpone a cualquier fondo rosa o texto de abajo */
}

/* ¡NUEVO! PUENTE INVISIBLE: Une perfectamente la barra con el menú si queda alguna separación */
.dropdown-menu::before {
    content: "";
    position: absolute;
    top: -10px;
    left: 0;
    width: 100%;
    height: 10px;
}

/* Filas de opciones dentro del menú */
.dropdown-menu li a {
    color: #333333; /* Texto oscuro legible sobre fondo blanco */
    font-family: inherit; /* Mantiene la misma tipografía de Galess KiDs */
    padding: 10px 16px;
    text-decoration: none;
    display: flex;
    align-items: center;
    gap: 10px; /* Separación entre el icono y el texto del utilitario */
    font-size: 14px;
    transition: background 0.2s ease;
}

/* Efecto cuando el usuario pasa el mouse sobre una opción */
.dropdown-menu li a:hover {
    background-color: #f5f5f5; 
    color: #000000;
}

/* Evento mágico: Muestra el menú al posicionarse sobre "Utilitarios" */
.header-nav-item.dropdown:hover .dropdown-menu {
    display: block;
}
</style>



<%
String titulo =
        request.getParameter("titulo");

String modulo =
        request.getParameter("modulo");

if (titulo == null) {
    titulo = "Dashboard";
}

if (modulo == null) {
    modulo = "Panel de Control";
}
%>


 <!-- Top Header -->
        <div class="top-header">
            <div class="header-left">
                <button class="menu-toggle" onclick="toggleSidebar()">
                    <i class="bi bi-list"></i>
                </button>
                
                <div class="header-nav">
                    <%--<div class="header-nav-item">
                        <i class="bi bi-gear"></i>
                        <span>Configuración</span>
                        <i class="bi bi-chevron-down"></i>
                    </div>--%>
                    <div class="header-nav-item dropdown">
                        <!-- Este es el contenedor que ya tienes en pantalla -->
                        
                        <i class="bi bi-tools"></i>
                        <span>Herramientas</span>
                        <i class="bi bi-chevron-down"></i>

                        <!-- Este es el nuevo bloque que se desplegará flotando abajo -->
                        <ul class="dropdown-menu">
                            <li>
                                <a href="https://calendar.google.com/calendar/u/0/r" target="_blank" rel="noopener noreferrer">
                                    <i class="bi bi-calendar2-date"></i> Agenda
                                </a>
                            </li>
                            <li>
                                <a href="https://docs.google.com/document/d/1cepTRiqLVpIxPMiIC3sGi4ahYq8c98I_ZNjaUrCHZ9w/edit?usp=sharing" target="_blank" rel="noopener noreferrer">
                                    <i class="bi bi-file-earmark-word"></i> Documentos
                                </a>
                            </li>
                            <li>
                                <a href="https://docs.google.com/spreadsheets/d/1e6NrL9CuT8GEAnIKTX-SonMso1EF6NpMQ8GdUUsIBAA/edit?usp=sharing" target="_blank" rel="noopener noreferrer">
                                    <i class="bi bi-file-earmark-text"></i> Cálculos
                                </a>
                            </li>
                        </ul>
                    </div>
                    <%--<div class="header-nav-item">
                        <i class="bi bi-folder"></i>
                        <span>Utilitarios</span>
                        <i class="bi bi-chevron-down"></i>
                    </div>--%>
                    <div class="header-nav-item dropdown">
                        <!-- Este es el contenedor que ya tienes en pantalla -->
                        <i class="bi bi-folder"></i>
                        <span>Aplicaciones</span>
                        <i class="bi bi-chevron-down"></i>

                        <!-- Este es el nuevo bloque que se desplegará flotando abajo -->
                        <ul class="dropdown-menu">
                            <li>
                                <a href="https://workspace.google.com/intl/es/gmail/" target="_blank" rel="noopener noreferrer">
                                    <i class="bi bi-envelope"></i> Gmail
                                </a>
                            </li>
                            <li>
                                <a href="https://www.desmos.com/scientific?lang=es" target="_blank" rel="noopener noreferrer">
                                    <i class="bi bi-calculator"></i> Calculadora
                                </a>
                            </li>
                            <li>
                                <a href="https://www.whiteboard.chat/board/eec19429-e6ee-4e6f-90a9-2c16b33a9ec7-pgNum-1" target="_blank" rel="noopener noreferrer">
                                    <i class="bi bi-laptop"></i> Mi Pizarra
                                </a>
                            </li>
                            
                            <li>
                                <a href="https://workspace.google.com/products/meet/" target="_blank" rel="noopener noreferrer">
                                    <i class="bi bi-camera-reels"></i> Crear Reunión
                                </a>
                            </li>
                        </ul>
                    </div>
                    
                    
                    
                </div>
            </div>
            
            <div class="header-right">
                <button class="header-icon-btn">
                    <i class="bi bi-search"></i>
                </button>
                <a href="${pageContext.request.contextPath}/InicioServlet" target="blanck"><button class="header-icon-btn">
                    <i class="bi bi-globe"></i>
                    </button></a>
                <button  id="theme-toggle" class="header-icon-btn" onclick="toggleTheme()">
                    <i id="theme-icon" class="bi bi-moon"></i>
                </button>
                <button class="header-icon-btn">
                    <i class="bi bi-cart"></i>
                    <span class="header-badge">5</span>
                </button>
                <button class="header-icon-btn">
                    <i class="bi bi-bell"></i>
                    <span class="header-badge">3</span>
                </button>
                    
                    <a href="${pageContext.request.contextPath}/CategoriaServlet?accion=listar"><button class="header-icon-btn">
                    <i class="bi bi-grid"></i>
                        </button></a>
                    
                    <button class="header-icon-btn" onclick="toggleFullScreen()">
                    <i class="bi bi-fullscreen"></i>
                </button>
                
                <div class="header-user">
                 <img src="${pageContext.request.contextPath}/assets/img/6.jpg" alt="Admin">
                    <div class="header-user-info d-none d-lg-block">
                        <div class="name">${usuario.nombres}</div>
                        <div class="role">${usuario.rol.nombre}</div>
                    </div>
                    <i class="bi bi-list d-lg-none" style="font-size: 1.5rem;"></i>
                    <i class="bi bi-gear d-none d-lg-block"></i>
                </div>
            </div>
        </div>
 
  <!-- Welcome Section -->
        <div class="welcome-section">
            <div class="welcome-content">
                <div class="welcome-left">
                    <%--<h2>¡Hola, Bienvenido de vuelta!</h2>--%>
                    <h2><%= titulo %></h2>
                    <div class="breadcrumb-custom">
                        <a href="#">Dashboard</a>
                        <i class="bi bi-chevron-right"></i>
                        <%--<span>Panel de Control</span>--%>
                        <span> <%= modulo %></span>
                    </div>
                </div>
                
                <div class="welcome-right">
                    <div class="mini-stat">
                        <div class="mini-stat-label">Gastos</div>
                        <div class="mini-stat-value">
                            S/12,450
                            <div class="mini-chart">
                                <div class="mini-bar" style="height: 40%"></div>
                                <div class="mini-bar" style="height: 60%"></div>
                                <div class="mini-bar" style="height: 45%"></div>
                                <div class="mini-bar" style="height: 80%"></div>
                                <div class="mini-bar" style="height: 55%"></div>
                            </div>
                        </div>
                    </div>
                    <div class="mini-stat">
                        <div class="mini-stat-label">Ganancias</div>
                        <div class="mini-stat-value">
                            S/28,320
                            <div class="mini-chart">
                                <div class="mini-bar" style="height: 30%"></div>
                                <div class="mini-bar" style="height: 70%"></div>
                                <div class="mini-bar" style="height: 50%"></div>
                                <div class="mini-bar" style="height: 90%"></div>
                                <div class="mini-bar" style="height: 65%"></div>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
                    
                    
                    
                    

<%--<div class="top-header">

    <div class="header-left">

        <button class="menu-toggle"
                onclick="toggleSidebar()">

            <i class="bi bi-list"></i>

        </button>

        <div class="header-nav">

            <div class="header-nav-item">

                <i class="bi bi-gear"></i>

                Configuración

            </div>

            <div class="header-nav-item">

                <i class="bi bi-folder"></i>

                Proyectos

            </div>

        </div>

    </div>

    <div class="header-right">

        <button class="header-icon-btn">
            <i class="bi bi-search"></i>
        </button>

        <button class="header-icon-btn">
            <i class="bi bi-bell"></i>
            <span class="header-badge">3</span>
        </button>

        <div class="header-user">

            <img src="${pageContext.request.contextPath}/assets/img/6.jpg">

            <div class="header-user-info">

                <div class="name">
                    María García
                </div>

                <div class="role">
                    Administrador
                </div>

            </div>

        </div>

    </div>

</div>

<div class="welcome-section">

    <div class="welcome-content">

        <div class="welcome-left">

            <h2>
                ¡Hola, Bienvenido de vuelta!
            </h2>

            <div class="breadcrumb-custom">

                <a href="#">
                    Dashboard
                </a>

                <i class="bi bi-chevron-right"></i>

                <span>
                    Panel de Control
                </span>

            </div>

        </div>

    </div>

</div>--%>