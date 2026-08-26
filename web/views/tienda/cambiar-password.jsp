<%-- 
    Document   : cambiar-password
    Created on : 13 jul. 2026, 1:35:04 a. m.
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

<!DOCTYPE html>

<html>

    <head>

        <meta charset="UTF-8">

        <title>Cambiar contraseña</title>

        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
              rel="stylesheet">

        <link rel="stylesheet"
              href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css">

        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/index.css">

        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/navbar.css">

        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/footer.css">

        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/mi-cuenta.css">

        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/cambiar-password.css">

    </head>

    <body>


        <jsp:include page="../includes/header.jsp"/>

        <jsp:include page="../includes/topbar.jsp"/>

        <jsp:include page="../includes/navbar.jsp"/>

        <div class="container my-5">

            <div class="row">

                <%--<!-- MENÚ -->

                <div class="col-lg-3">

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

                <!-- CONTENIDO -->

                <div class="col-lg-9">

                    <div class="card shadow-sm border-0">

                        <div class="card-body p-5">

                            <div class="titulo">

                                <i class="bi bi-shield-lock-fill"></i>

                                <h3>Cambiar contraseña</h3>

                            </div>

                            <p class="text-muted">

                                Mantén segura tu cuenta utilizando una contraseña segura.

                            </p>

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
                                    value="guardarPassword">

                                <!-- Actual -->

                                <div class="mb-4">

                                    <label class="form-label">

                                        Contraseña actual

                                    </label>

                                    <div class="input-group">

                                        <input
                                            type="password"
                                            class="form-control"
                                            id="actual"
                                            name="passwordActual"
                                            required>

                                        <button
                                            class="btn btn-outline-secondary"
                                            type="button"
                                            onclick="mostrar('actual', this)">

                                            <i class="bi bi-eye"></i>

                                        </button>

                                    </div>

                                </div>

                                <!-- Nueva -->

                                <div class="mb-4">

                                    <label class="form-label">

                                        Nueva contraseña

                                    </label>

                                    <div class="input-group">

                                        <input
                                            type="password"
                                            class="form-control"
                                            id="nueva"
                                            name="passwordNueva"
                                            minlength="8"
                                            required>

                                        <button
                                            class="btn btn-outline-secondary"
                                            type="button"
                                            onclick="mostrar('nueva', this)">

                                            <i class="bi bi-eye"></i>

                                        </button>

                                    </div>

                                </div>

                                <!-- Confirmar -->

                                <div class="mb-4">

                                    <label class="form-label">

                                        Confirmar contraseña

                                    </label>

                                    <div class="input-group">

                                        <input
                                            type="password"
                                            class="form-control"
                                            id="confirmar"
                                            name="confirmarPassword"
                                            minlength="8"
                                            required>

                                        <button
                                            class="btn btn-outline-secondary"
                                            type="button"
                                            onclick="mostrar('confirmar', this)">

                                            <i class="bi bi-eye"></i>

                                        </button>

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

        </div>

        <!--  FOOTER PRINCIPAL -->  

        <jsp:include page="../includes/footer.jsp"/>


        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>

        <script>

                                                function mostrar(id, btn) {

                                                    let input = document.getElementById(id);

                                                    let icon = btn.querySelector("i");

                                                    if (input.type === "password") {

                                                        input.type = "text";

                                                        icon.className = "bi bi-eye-slash";

                                                    } else {

                                                        input.type = "password";

                                                        icon.className = "bi bi-eye";

                                                    }

                                                }

        </script>

    </body>

</html>