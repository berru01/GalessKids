<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Galess KiDs</title>

        <!-- Bootstrap -->
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">

        <!-- ICONOS -->
        <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons/font/bootstrap-icons.css" rel="stylesheet">

        <!-- CSS -->
        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/mystilo.css">
    </head>
    <body>
        <!--  MENÚ CENTRADO -->
        <nav class="navbar navbar-expand-lg navbar-light custom-navbar">
            <div class="container">

                <!-- BOTÓN HAMBURGUESA (abre offcanvas en móvil/tablet) -->
                <button class="navbar-toggler d-lg-none" type="button" data-bs-toggle="offcanvas" data-bs-target="#offcanvasMenu"
                        aria-controls="offcanvasMenu">
                    <span class="navbar-toggler-icon"></span>
                </button>

                <!-- MENÚ VISIBLE EN DESKTOP -->
                <div class="collapse navbar-collapse justify-content-center" id="menu">
                    <ul class="navbar-nav text-center gap-4">

                        <li class="nav-item">
                            <a class="nav-link active" href="${pageContext.request.contextPath}/InicioServlet"><i class="bi bi-house"></i> Inicio</a>
                        </li>

                        <li class="nav-item">
                            <a class="nav-link"
                               href="${pageContext.request.contextPath}/InicioServlet?accion=catalogo">
                                <i class="bi bi-grid"></i>
                                Catálogo
                            </a>
                        </li>

                        

                        <li class="nav-item">
                            <a class="nav-link" href="${pageContext.request.contextPath}/views/tienda/notfound.jsp"><i class="bi bi-tags"></i> Ofertas</a>
                        </li>


                        <li class="nav-item">
                            <a class="nav-link" href="${pageContext.request.contextPath}/views/tienda/contacto.jsp"><i class="bi bi-envelope"></i> Contáctanos</a>
                        </li>

                    </ul>
                </div>

                <!-- OFFCANVAS LATERAL (móvil/tablet) -->
                <div class="offcanvas offcanvas-start bg-dark text-white" tabindex="-1" id="offcanvasMenu"
                     aria-labelledby="offcanvasMenuLabel">
                    <div class="offcanvas-header">
                        <h5 class="offcanvas-title text-warning" id="offcanvasMenuLabel">Menu</h5>
                        <button type="button" class="btn-close btn-close-white" data-bs-dismiss="offcanvas"
                                aria-label="Close"></button>
                    </div>
                    <div class="offcanvas-body">
                        <ul class="navbar-nav">
                            <li class="nav-item"><a class="nav-link text-white" href="${pageContext.request.contextPath}/index.jsp"><i class="bi bi-house me-2"></i>Inicio</a></li>

                            <li class="nav-item">

                                <a class="nav-link text-white"
                                   href="${pageContext.request.contextPath}/InicioServlet?accion=catalogo">

                                    <i class="bi bi-grid me-2"></i>

                                    Catálogo

                                </a>

                            </li>
                            
                            
                            <li class="nav-item">
                            <a class="nav-link" href="${pageContext.request.contextPath}/views/tienda/notfound.jsp"><i class="bi bi-tags"></i> Ofertas</a>
                        </li>
                                        
                            <li class="nav-item"><a class="nav-link text-white" href="${pageContext.request.contextPath}/views/tienda/contacto.jsp"><i
                                        class="bi bi-envelope me-2"></i>Contáctanos</a></li>
                        </ul>
                    </div>
                </div>

            </div>
        </nav>
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>

    </body>
</html>
