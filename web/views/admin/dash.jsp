<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="es" data-bs-theme="light">

    <head>

        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <!--  PARA ADAPTAR A CUALQUIER DISPOSITIVO-->
        <meta name="viewport" content="width=device-width, initial-scale=1.0">

        <title>Dashboard</title>

        <link rel="stylesheet"
              href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">

        <link rel="stylesheet"
              href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css">

        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/nav.css">

        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/topbar.css">

        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/dashboard1.css">


    </head>

    <body>

        <jsp:include page="../includes/nav.jsp"/>

        <main class="main-content">

            <jsp:include page="../includes/top.jsp">

                <jsp:param
                    name="titulo"
                    value="Panel de Control"/>

                <jsp:param
                    name="modulo"
                    value="Dashboard"/>

            </jsp:include>

            <!-- KPI CARDS -->

            <!-- Stats Cards -->
            <div class="stats-container">
                <div class="row g-4">
                    <div class="col-xl-3 col-md-6">
                        <div class="stat-card">
                            <div class="stat-icon blue">
                                <i class="bi bi-receipt"></i>
                            </div>
                            <div class="stat-info">
                                <div class="stat-title">Facturas</div>
                                <div class="stat-row">
                                    <span class="stat-label">Procesando</span>
                                    <span class="stat-value">8</span>
                                </div>
                                <div class="stat-row">
                                    <span class="stat-label">Pagadas</span>
                                    <span class="stat-value">42</span>
                                </div>
                            </div>
                        </div>
                    </div>

                    <div class="col-xl-3 col-md-6">
                        <div class="stat-card">
                            <div class="stat-icon pink">
                                <i class="bi bi-clipboard-check"></i>
                            </div>
                            <div class="stat-info">
                                <div class="stat-title">Pedidos</div>
                                <div class="stat-row">
                                    <span class="stat-label">Pendientes</span>
                                    <span class="stat-value">15</span>
                                </div>
                                <div class="stat-row">
                                    <span class="stat-label">Completados</span>
                                    <span class="stat-value">128</span>
                                </div>
                            </div>
                        </div>
                    </div>

                    <div class="col-xl-3 col-md-6">
                        <div class="stat-card">
                            <div class="stat-icon green">
                                <i class="bi bi-alarm"></i>
                            </div>
                            <div class="stat-info">
                                <div class="stat-title">Stock</div>
                                <div class="stat-row">
                                    <span class="stat-label">Bajo Stock</span>
                                    <span class="stat-value">5</span>
                                </div>
                                <div class="stat-row">
                                    <span class="stat-label">Disponible</span>
                                    <span class="stat-value">342</span>
                                </div>
                            </div>
                        </div>
                    </div>

                    <div class="col-xl-3 col-md-6">
                        <div class="stat-card">
                            <div class="stat-icon orange">
                                <i class="bi bi-cash-stack"></i>
                            </div>
                            <div class="stat-info">
                                <div class="stat-title">Ingresos</div>
                                <div class="stat-row">
                                    <span class="stat-label">Hoy</span>
                                    <span class="stat-value">S/2,840</span>
                                </div>
                                <div class="stat-row">
                                    <span class="stat-label">Mes</span>
                                    <span class="stat-value">S/45,230</span>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </div>

            <!-- CHART + TABLE -->

            <!-- Content Section -->
            <div class="content-section">
                <div class="row g-4">
                    <!-- Chart Card -->
                    <div class="col-xl-8">
                        <div class="content-card">
                            <div class="card-header-custom">
                                <div>
                                    <h5 class="card-title">Ventas Mensuales</h5>
                                    <div class="card-subtitle">
                                        Comparativa de ventas entre este año y el anterior. 
                                        <a href="#">Ver reporte completo</a>
                                    </div>
                                </div>
                            </div>
                            <div class="chart-container">
                                <canvas id="salesChart"></canvas>
                            </div>
                        </div>
                    </div>

                    <!-- Tasks Card -->
                    <div class="col-xl-4">
                        <div class="content-card">
                            <div class="card-header-custom">
                                <div>
                                    <h5 class="card-title">Pedidos Recientes</h5>
                                    <div class="card-subtitle">
                                        Últimos pedidos recibidos. 
                                        <a href="#">Ver todos</a>
                                    </div>
                                </div>
                            </div>
                            <table class="tasks-table">
                                <thead>
                                    <tr>
                                        <th>Pedido</th>
                                        <th>Estado</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <tr>
                                        <td>
                                            <div class="task-item">
                                                <div class="task-avatar" style="background: #6366f1;">M</div>
                                                <span class="task-name">María López</span>
                                            </div>
                                        </td>
                                        <td><span class="badge-status badge-completed">Completado</span></td>
                                    </tr>
                                    <tr>
                                        <td>
                                            <div class="task-item">
                                                <div class="task-avatar" style="background: #ec4899;">R</div>
                                                <span class="task-name">Roberto G.</span>
                                            </div>
                                        </td>
                                        <td><span class="badge-status badge-pending">Pendiente</span></td>
                                    </tr>
                                    <tr>
                                        <td>
                                            <div class="task-item">
                                                <div class="task-avatar" style="background: #10b981;">A</div>
                                                <span class="task-name">Ana Martínez</span>
                                            </div>
                                        </td>
                                        <td><span class="badge-status badge-cancelled">Cancelado</span></td>
                                    </tr>
                                    <tr>
                                        <td>
                                            <div class="task-item">
                                                <div class="task-avatar" style="background: #f59e0b;">P</div>
                                                <span class="task-name">Pedro S.</span>
                                            </div>
                                        </td>
                                        <td><span class="badge-status badge-ongoing">Enviado</span></td>
                                    </tr>
                                    <tr>
                                        <td>
                                            <div class="task-item">
                                                <div class="task-avatar" style="background: #8b5cf6;">L</div>
                                                <span class="task-name">Laura F.</span>
                                            </div>
                                        </td>
                                        <td><span class="badge-status badge-completed">Completado</span></td>
                                    </tr>
                                </tbody>
                            </table>
                        </div>
                    </div>
                </div>
            </div>
        </main>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

        <script src="https://cdn.jsdelivr.net/npm/chart.js"></script>

        <script src="${pageContext.request.contextPath}/assets/js/admin.js"></script>

        <script src="${pageContext.request.contextPath}/assets/js/dashboard.js"></script>
        <script src="${pageContext.request.contextPath}/assets/js/fullscreen.js"></script>

        <script src="${pageContext.request.contextPath}/assets/js/theme.js"></script>


        <script>
            // 1. Al cargar la página, aplica el tema guardado anteriormente
            /*document.addEventListener("DOMContentLoaded", () => {
             const savedTheme = localStorage.getItem("theme") || "light";
             document.documentElement.setAttribute("data-theme", savedTheme);
             updateThemeIcon(savedTheme);
             });
     
             // 2. Función que se ejecuta al hacer clic en el botón
             function toggleTheme() {
             const currentTheme = document.documentElement.getAttribute("data-theme");
             const newTheme = currentTheme === "dark" ? "light" : "dark";
     
             document.documentElement.setAttribute("data-theme", newTheme);
             localStorage.setItem("theme", newTheme); // Guarda la opción en el navegador
             updateThemeIcon(newTheme);
             }
     
             // 3. Función auxiliar para cambiar el icono visualmente
             function updateThemeIcon(theme) {
             const icon = document.getElementById("theme-icon");
             if (!icon) return;
     
             if (theme === "dark") {
             icon.className = "bi bi-sun"; // Cambia a icono de sol en modo oscuro
             } else {
             icon.className = "bi bi-moon"; // Cambia a icono de luna en modo claro
             }
             }*/

            document.addEventListener("DOMContentLoaded", () => {
                const html = document.documentElement;
                const icon = document.getElementById("theme-icon");

                const savedTheme = localStorage.getItem("theme") || "light";

                html.setAttribute("data-bs-theme", savedTheme);

                if (savedTheme === "dark") {
                    icon.classList.remove("bi-moon");
                    icon.classList.add("bi-sun");
                } else {
                    icon.classList.remove("bi-sun");
                    icon.classList.add("bi-moon");
                }
            });

        </script>

    </body>

</html>