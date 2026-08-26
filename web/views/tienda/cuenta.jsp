<%-- 
    Document   : cuenta
    Created on : 12 jul. 2026, 10:28:26 p. m.
    Author     : joebe


<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>Hello World!</h1>
    </body>
</html>--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core"%>


<%
response.setHeader("Cache-Control",
        "no-cache, no-store, must-revalidate");

response.setHeader(
        "Pragma",
        "no-cache");

response.setDateHeader(
        "Expires",
        0);
%>

<!DOCTYPE html>
<html>

<head>

    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <!--  PARA ADAPTAR A CUALQUIER DISPOSITIVO-->
        <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Mi Cuenta</title>

    <meta name="viewport"
          content="width=device-width, initial-scale=1">

    <!-- Bootstrap -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
          rel="stylesheet">

    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css">

    <!-- Estilos de la tienda -->
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/index.css">

    <!-- Nuevo -->
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/mi-cuenta.css">

</head>

<body>

    <jsp:include page="../includes/header.jsp"/>

    <jsp:include page="../includes/topbar.jsp"/>

    <jsp:include page="../includes/navbar.jsp"/>

    <section class="container my-5">

        <div class="row">

            <!-- MENU -->

            <div class="col-lg-3">

                <div class="card shadow-sm border-0 rounded-4">

                    <div class="card-body">

                        <div class="text-center mb-4">

                            <i class="bi bi-person-circle fs-1 text-warning"></i>

                            <h5 class="mt-2">

                                ${cliente.nombres}

                            </h5>

                        </div>

                        <div class="list-group menu-cuenta">

                            <a href="${pageContext.request.contextPath}/MiCuentaServlet?accion=perfil"
                               class="list-group-item list-group-item-action active">

                                <i class="bi bi-person me-2"></i>

                                Mi Perfil

                            </a>

                            <a href="${pageContext.request.contextPath}/MiCuentaServlet?accion=pedidos"
                               class="list-group-item list-group-item-action">

                                <i class="bi bi-bag-check me-2"></i>

                                Mis Pedidos

                            </a>

                            <a href="${pageContext.request.contextPath}/MiCuentaServlet?accion=cambiarPassword"
                               class="list-group-item list-group-item-action">

                                <i class="bi bi-key me-2"></i>

                                Cambiar contraseña

                            </a>
                               
                               <%--<a href="${pageContext.request.contextPath}/MiCuentaServlet?accion=logout">--%>

                            <a href="${pageContext.request.contextPath}/MiCuentaServlet?accion=logout"
                               class="list-group-item list-group-item-action text-danger">

                                <i class="bi bi-box-arrow-right me-2"></i>

                                Cerrar sesión

                            </a>

                        </div>

                    </div>

                </div>

            </div>

            <!-- CONTENIDO -->

            <div class="col-lg-9">

                <div class="card shadow-sm border-0 rounded-4">

                    <div class="card-body p-4">

                        <h2 class="fw-bold">

                            Mi Perfil

                        </h2>

                        <hr>

                        <div class="row">

                            <div class="col-md-6 mb-3">

                                <label class="form-label">

                                    Nombres

                                </label>

                                <input
                                    class="form-control"
                                    readonly
                                    value="${cliente.nombres}">

                            </div>

                            <div class="col-md-6 mb-3">

                                <label class="form-label">

                                    Apellidos

                                </label>

                                <input
                                    class="form-control"
                                    readonly
                                    value="${cliente.apellidos}">

                            </div>

                            <div class="col-md-6 mb-3">

                                <label class="form-label">

                                    DNI

                                </label>

                                <input
                                    class="form-control"
                                    readonly
                                    value="${cliente.dni}">

                            </div>

                            <div class="col-md-6 mb-3">

                                <label class="form-label">

                                    Correo

                                </label>

                                <input
                                    class="form-control"
                                    readonly
                                    value="${cliente.email}">

                            </div>

                            <div class="col-md-6 mb-3">

                                <label class="form-label">

                                    Teléfono

                                </label>

                                <input
                                    class="form-control"
                                    readonly
                                    value="${cliente.telefono}">

                            </div>

                            <div class="col-md-6 mb-3">

                                <label class="form-label">

                                    Dirección

                                </label>

                                <input
                                    class="form-control"
                                    readonly
                                    value="${cliente.direccion}">

                            </div>
                                    
                                <div class="mt-4 text-end">

    <a href="${pageContext.request.contextPath}/MiCuentaServlet?accion=editarPerfil"
       class="btn btn-warning">

        <i class="bi bi-pencil-square"></i>
        Editar perfil

    </a>

</div>    
                                    

                        </div>

                    </div>

                </div>

            </div>

        </div>

    </section>

    <jsp:include page="../includes/footer.jsp"/>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

</body>

</html>
