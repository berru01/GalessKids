<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core"%>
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
        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/dropdown-usuario.css">
    </head>
    <body>
        <!--  BARRA SUPERIOR -->
        <div class="bg-light py-2 border-bottom">
            <div class="container d-flex justify-content-between small">
                <div>Bienvenido a <strong>Galess KiDs</strong></div>
                <div>
                    <c:choose>



                        <c:when test="${not empty sessionScope.cliente}">

                            <div class="dropdown d-inline">

                                <a href="#"
                                   class="text-decoration-none text-dark dropdown-toggle"
                                   data-bs-toggle="dropdown"
                                   aria-expanded="false">

                                    <i class="bi bi-person-circle"></i>

                                    Hola,

                                    <strong>

                                        ${sessionScope.cliente.nombres}

                                    </strong>

                                </a>

                                <ul class="dropdown-menu dropdown-menu-end shadow">

                                    <li>

                                        <a class="dropdown-item"
                                           href="${pageContext.request.contextPath}/MiCuentaServlet?accion=perfil">

                                            <i class="bi bi-person me-2"></i>

                                            Mi perfil

                                        </a>

                                    </li>

                                    <li>

                                        <a class="dropdown-item"
                                           href="${pageContext.request.contextPath}/MiCuentaServlet?accion=pedidos">

                                            <i class="bi bi-bag-check me-2"></i>

                                            Mis pedidos

                                        </a>

                                    </li>

                                    <li>

                                        <a class="dropdown-item"
                                           href="${pageContext.request.contextPath}/MiCuentaServlet?accion=cambiarPassword">

                                            <i class="bi bi-key me-2"></i>

                                            Cambiar contraseña

                                        </a>

                                    </li>

                                    <li>

                                        <hr class="dropdown-divider">

                                    </li>

                                    <li>

                                        <a class="dropdown-item text-danger"
                                           href="${pageContext.request.contextPath}/MiCuentaServlet?accion=logout">

                                            <i class="bi bi-box-arrow-right me-2"></i>

                                            Cerrar sesión

                                        </a>

                                    </li>

                                </ul>

                            </div>

                        </c:when>



                        <c:when test="${not empty sessionScope.usuario}">

                            <a href="${pageContext.request.contextPath}/LoginServlet"
                               class="text-decoration-none text-dark">

                                <i class="bi bi-speedometer2"></i>

                                Panel Administrativo

                            </a>

                        </c:when>



                        <c:otherwise>

                            <a href="${pageContext.request.contextPath}/LoginServlet"
                               class="text-decoration-none text-dark">

                                <i class="bi bi-person"></i>

                                Mi cuenta

                            </a>

                        </c:otherwise>

                    </c:choose>


                    &nbsp; | &nbsp;
                    <a><i class="bi bi-globe"></i> Español</a>
                </div>
            </div>
        </div>
    </body>
</html>