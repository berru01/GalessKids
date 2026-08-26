<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>
            ${esEdicion ? 'Editar Proveedor' : 'Nuevo Proveedor'}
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
              href="${pageContext.request.contextPath}/assets/css/proveedor_from.css">


    </head>
    <body>
        <jsp:include page="../includes/nav.jsp"/>

        <main class="main-content">

            <c:set var="esEdicion"
                   value="${proveedorEditar != null}" />

            <jsp:include page="../includes/top.jsp">

                <jsp:param
                    name="titulo"
                    value="${esEdicion ? 'Editar Proveedor' : 'Registrar Proveedor'}"/>

                <jsp:param
                    name="modulo"
                    value="Proveedor"/>

            </jsp:include>



            <div class="content-section">

                <div class="content-card">
                    <div class="card-header-custom">
                        <div>
                            <h5 class="card-title">


                            ${esEdicion ? 'Editar Proveedor' : 'Registrar Proveedor'}

                        </h5>
                            </div>

                    </div>

                    <div class="form-container">

                        <form
                            action="ProveedorServlet"
                            method="post">

                            <input
                                type="hidden"
                                name="accion"
                                value="${esEdicion ? 'actualizar' : 'registrar'}">

                            <c:if test="${esEdicion}">

                                <input
                                    type="hidden"
                                    name="idProveedor"
                                    value="${proveedorEditar.idProveedor}">

                            </c:if>

                            <div class="form-row">

                                <div class="form-group">

                                    <label>Razón Social</label>

                                    <input
                                        type="text"
                                        name="razonSocial"
                                        value="${proveedorEditar.razonSocial}"
                                        required>

                                </div>

                                <div class="form-group">

                                    <label>RUC</label>

                                    <input
                                        type="text"
                                        name="ruc"
                                        maxlength="11"
                                        value="${proveedorEditar.ruc}"
                                        required>

                                </div>

                            </div>

                            <div class="form-row">

                                <div class="form-group">

                                    <label>Teléfono</label>

                                    <input
                                        type="text"
                                        name="telefono"
                                        value="${proveedorEditar.telefono}">

                                </div>

                                <div class="form-group">

                                    <label>Email</label>

                                    <input
                                        type="email"
                                        name="email"
                                        value="${proveedorEditar.email}">

                                </div>

                            </div>

                            <div class="form-group">

                                <label>Dirección</label>

                                <textarea
                                    name="direccion"
                                    rows="4">${proveedorEditar.direccion}</textarea>

                            </div>
                                    
                                    <div class="form-buttons">

                            <button
                                type="submit"
                                class="action-btn">

                                <i class="fas fa-save"></i>

                                Guardar

                            </button>

                            <a
                                href="${pageContext.request.contextPath}/ProveedorServlet?accion=listar"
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
