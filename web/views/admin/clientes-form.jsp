<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core"%>
<%@page isELIgnored="false"%>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">

        <title>Cliente</title>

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
              href="${pageContext.request.contextPath}/assets/css/clientes_form.css">

    </head>

    <body>

         <jsp:include page="../includes/nav.jsp"/>

         <main class="main-content">

            <c:set var="esEdicion"
                   value="${clienteEditar != null}" />

            <jsp:include page="../includes/top.jsp">

                <jsp:param
                    name="titulo"
                    value="${esEdicion ? 'Editar Cliente' : 'Registrar Cliente'}"/>

                <jsp:param
                    name="modulo"
                    value="Clientes"/>

            </jsp:include>

        <div class="content-section">
            <div class="content-card">

            <div class="card-header-custom">
                        <div>
                            <h5 class="card-title">

                    <c:choose>

                        <c:when test="${esEdicion}">
                            Editar Cliente
                        </c:when>

                        <c:otherwise>
                            Registrar Cliente
                        </c:otherwise>

                    </c:choose>

               </h5>

                <div class="card-subtitle">
                    Complete los datos del cliente
                </div>
                            </div>

            </div>

            <div class="form-container">

                <form
                    action="${pageContext.request.contextPath}/ClienteServlet"
                    method="post">

                    <input
                        type="hidden"
                        name="accion"
                        value="${esEdicion ? 'actualizar' : 'registrar'}">

                    <c:if test="${esEdicion}">

                        <input
                            type="hidden"
                            name="idCliente"
                            value="${clienteEditar.idCliente}">

                    </c:if>

                    <!-- FILA 1 -->

                    <div class="form-row">

                        <div class="form-group">

                            <label>Nombres</label>

                            <input
                                type="text"
                                name="nombres"
                                value="${clienteEditar.nombres}"
                                required>

                        </div>

                        <div class="form-group">

                            <label>Apellidos</label>

                            <input
                                type="text"
                                name="apellidos"
                                value="${clienteEditar.apellidos}"
                                required>

                        </div>

                    </div>

                    <!-- FILA 2 -->

                    <div class="form-row">

                        <div class="form-group">

                            <label>DNI</label>

                            <input
                                type="text"
                                name="dni"
                                maxlength="8"
                                value="${clienteEditar.dni}">

                        </div>

                        <div class="form-group">

                            <label>Email</label>

                            <input
                                type="email"
                                name="email"
                                value="${clienteEditar.email}"
                                required>

                        </div>

                    </div>

                    <!-- FILA 3 -->

                    <div class="form-row">

                        <div class="form-group">

                            <label>Teléfono</label>

                            <input
                                type="text"
                                name="telefono"
                                value="${clienteEditar.telefono}">

                        </div>

                        <div class="form-group">

                            <label>Dirección</label>

                            <input
                                type="text"
                                name="direccion"
                                value="${clienteEditar.direccion}">

                        </div>

                    </div>
<div class="form-buttons">
                    <button
                        type="submit"
                        class="action-btn">

                        <i class="fas fa-save"></i>

                        <c:choose>

                            <c:when test="${esEdicion}">
                                Actualizar Cliente
                            </c:when>

                            <c:otherwise>
                                Guardar Cliente
                            </c:otherwise>

                        </c:choose>

                    </button>

                    <a
                        href="${pageContext.request.contextPath}/ClienteServlet?accion=listar"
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