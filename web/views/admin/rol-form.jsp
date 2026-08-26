<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>
            ${esEdicion ? 'Editar Rol' : 'Nuevo Rol'}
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
              href="${pageContext.request.contextPath}/assets/css/roles.css">



    </head>
    <body>
        <jsp:include page="../includes/nav.jsp"/>

        <main class="main-content">

            <c:set var="esEdicion"
                   value="${rolEditar != null}" />

            <jsp:include page="../includes/top.jsp">

                <jsp:param
                    name="titulo"
                    value="${esEdicion ? 'Editar Rol' : 'Registrar Rol'}"/>

                <jsp:param
                    name="modulo"
                    value="Roles"/>

            </jsp:include>

            <div class="content-section">
                <div class="content-card">

                    <div class="card-header-custom">
                        <div>
                            <h5 class="card-title">

                                ${esEdicion ? 'Editar Rol' : 'Registrar Rol'}

                            </h5>
                        </div>

                    </div>

                    <div class="form-container">

                        <form
                            action="RolServlet"
                            method="post">

                            <input
                                type="hidden"
                                name="accion"
                                value="${esEdicion ? 'actualizar' : 'registrar'}">

                            <c:if test="${esEdicion}">

                                <input
                                    type="hidden"
                                    name="idRol"
                                    value="${rolEditar.idRol}">

                            </c:if>

                            <div class="form-group">

                                <label>Nombre</label>

                                <input
                                    type="text"
                                    name="nombre"
                                    value="${rolEditar.nombre}"
                                    required>

                            </div>

                            <div class="form-group">

                                <label>Descripción</label>

                                <textarea
                                    name="descripcion"
                                    rows="5">${rolEditar.descripcion}</textarea>

                            </div>

                            

                            
                                
                                
                                <div class="form-buttons">

                                <button
                                type="submit"
                                class="action-btn">

                                <i class="fas fa-save"></i>

                                Guardar

                            </button>

                                <a
                                href="${pageContext.request.contextPath}/RolServlet?accion=listar"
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
