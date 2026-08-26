<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>
            ${esEdicion ? 'Editar Usuario' : 'Nuevo Usuario'}
        </title>

        <!-- Bootstrap -->
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
              rel="stylesheet">

        <link rel="stylesheet"
              href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css">

        <link rel="stylesheet"
              href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">

        <!-- Layout -->
        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/nav.css">

        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/topbar.css">

        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/dashboard1.css">

        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/usuario_form.css">


    </head>
    <body>
        <jsp:include page="../includes/nav.jsp"/>
        <main class="main-content">

            <!-- TOPBAR -->
            <jsp:include page="../includes/top.jsp">

                <jsp:param
                    name="titulo"
                    value="Gestión de Usuarios"/>

                <jsp:param
                    name="modulo"
                    value="Usuarios"/>

            </jsp:include>

            <div class="content-section">
                <div class="content-card">

                    <div class="card-header-custom">
                        <div>

                            <h5 class="card-title">

                                ${esEdicion ? 'Editar Usuario' : 'Registrar Usuario'}

                            </h5>
                        </div>

                    </div>

                    <div class="form-container">

                        <form
                            action="UsuarioServlet"
                            method="post">

                            <input
                                type="hidden"
                                name="accion"
                                value="${esEdicion ? 'actualizar' : 'registrar'}">

                            <c:if test="${esEdicion}">

                                <input
                                    type="hidden"
                                    name="idUsuario"
                                    value="${usuarioEditar.idUsuario}">

                            </c:if>

                            <div class="form-row">

                                <div class="form-group">

                                    <label>Rol</label>

                                    <select
                                        name="idRol"
                                        required>

                                        <option value="">
                                            Seleccione
                                        </option>

                                        <c:forEach
                                            items="${listaRoles}"
                                            var="r">

                                            <option
                                                value="${r.idRol}"

                                                ${esEdicion && usuarioEditar.rol.idRol == r.idRol ? 'selected' : ''}>

                                                ${r.nombre}

                                            </option>

                                        </c:forEach>

                                    </select>

                                </div>

                                <div class="form-group">

                                    <label>Usuario</label>

                                    <input
                                        type="text"
                                        name="username"
                                        value="${usuarioEditar.username}"
                                        required>

                                </div>

                            </div>

                            <div class="form-row">

                                <div class="form-group">

                                    <label>Nombres</label>

                                    <input
                                        type="text"
                                        name="nombres"
                                        value="${usuarioEditar.nombres}"
                                        required>

                                </div>

                                <div class="form-group">

                                    <label>Apellidos</label>

                                    <input
                                        type="text"
                                        name="apellidos"
                                        value="${usuarioEditar.apellidos}"
                                        required>

                                </div>

                            </div>

                            <div class="form-row">

                                <div class="form-group">

                                    <label>Email</label>

                                    <input
                                        type="email"
                                        name="email"
                                        value="${usuarioEditar.email}">

                                </div>

                                <div class="form-group">

                                    <label>Teléfono</label>

                                    <input
                                        type="text"
                                        name="telefono"
                                        value="${usuarioEditar.telefono}">

                                </div>

                            </div>

                            <c:if test="${!esEdicion}">

                                <div class="form-group">

                                    <label>Contraseña</label>

                                    <input
                                        type="password"
                                        name="password"
                                        required>

                                </div>

                            </c:if>

                            <div class="form-buttons">

                                <button
                                    type="submit"
                                    class="action-btn">

                                    <i class="fas fa-save"></i>
                                    Guardar

                                </button>

                                <a
                                    href="${pageContext.request.contextPath}/UsuarioServlet?accion=listar"
                                    class="action-btn">

                                    Regresar

                                </a>

                            </div>
                        </form>

                    </div>
                </div>

            </div>
        </main>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

        <script src="${pageContext.request.contextPath}/assets/js/admin.js"></script>
        <script src="${pageContext.request.contextPath}/assets/js/fullscreen.js"></script>

    </body>
</html>
