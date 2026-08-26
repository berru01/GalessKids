<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>
<html>

    <head>

        <meta charset="UTF-8">

        <title>Editar perfil</title>

        <meta name="viewport"
              content="width=device-width, initial-scale=1">

        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
              rel="stylesheet">

        <link rel="stylesheet"
              href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css">

        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/index.css">

        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/mi-cuenta.css">

        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/perfil-editar.css">

    </head>

    <body>

        <jsp:include page="../includes/header.jsp"/>

        <jsp:include page="../includes/topbar.jsp"/>

        <jsp:include page="../includes/navbar.jsp"/>

        <section class="container my-5">

            <div class="row">

                <%--<div class="col-lg-3">

                    <jsp:include page="includes/sidebar-mi-cuenta.jsp"/>

                </div>--%>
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

                            <a href="${pageContext.request.contextPath}/MiCuentaServlet?accion=logout"
                               class="list-group-item list-group-item-action text-danger">

                                <i class="bi bi-box-arrow-right me-2"></i>

                                Cerrar sesión

                            </a>

                        </div>

                    </div>

                </div>

            </div>
                               
                               
                               

                <div class="col-lg-9">

                    <div class="card shadow border-0 rounded-4">

                        <div class="card-body p-5">

                            <div class="titulo-perfil">

                                <i class="bi bi-person-gear"></i>

                                <div>

                                    <h2>Editar perfil</h2>

                                    <p class="text-muted mb-0">

                                        Actualiza tu información personal.

                                    </p>

                                </div>

                            </div>

                            <hr>

                            <c:if test="${not empty success}">

                                <div class="alert alert-success">

                                    ${success}

                                </div>

                            </c:if>

                            <c:if test="${not empty error}">

                                <div class="alert alert-danger">

                                    ${error}

                                </div>

                            </c:if>

                            <form
                                action="${pageContext.request.contextPath}/MiCuentaServlet"
                                method="post">

                                <input
                                    type="hidden"
                                    name="accion"
                                    value="actualizarPerfil">

                                <div class="row">

                                    <div class="col-md-6 mb-3">

                                        <label class="form-label">

                                            Nombres

                                        </label>

                                        <input
                                            type="text"
                                            class="form-control"
                                            name="nombres"
                                            value="${cliente.nombres}"
                                            required>

                                    </div>

                                    <div class="col-md-6 mb-3">

                                        <label class="form-label">

                                            Apellidos

                                        </label>

                                        <input
                                            type="text"
                                            class="form-control"
                                            name="apellidos"
                                            value="${cliente.apellidos}"
                                            required>

                                    </div>

                                    <div class="col-md-6 mb-3">

                                        <label class="form-label">

                                            DNI

                                        </label>

                                        <input
                                            type="text"
                                            class="form-control"
                                            name="dni"
                                            maxlength="8"
                                            value="${cliente.dni}"
                                            required>

                                    </div>

                                    <div class="col-md-6 mb-3">

                                        <label class="form-label">

                                            Correo electrónico

                                        </label>

                                        <input
                                            type="email"
                                            class="form-control"
                                            value="${cliente.email}"
                                            readonly>

                                    </div>

                                    <div class="col-md-6 mb-3">

                                        <label class="form-label">

                                            Teléfono

                                        </label>

                                        <input
                                            type="text"
                                            class="form-control"
                                            name="telefono"
                                            value="${cliente.telefono}">

                                    </div>

                                    <div class="col-md-6 mb-3">

                                        <label class="form-label">

                                            Dirección

                                        </label>

                                        <input
                                            type="text"
                                            class="form-control"
                                            name="direccion"
                                            value="${cliente.direccion}">

                                    </div>

                                </div>

                                <div class="password-actions">

                                    <button
                                        class="btn btn-primary">

                                        <i class="bi bi-check-circle"></i>

                                        Guardar cambios

                                    </button>

                                    <a
                                        href="${pageContext.request.contextPath}/MiCuentaServlet?accion=perfil"
                                        class="btn btn-outline-secondary">

                                        Cancelar

                                    </a>

                                </div>

                            </form>

                        </div>

                    </div>

                </div>

            </div>

        </section>

        <jsp:include page="../includes/footer.jsp"/>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

    </body>

</html>