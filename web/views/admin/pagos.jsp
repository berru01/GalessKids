<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">

        <title>
            Gestión de Pagos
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
              href="${pageContext.request.contextPath}/assets/css/pagos.css">



    </head>
    <body>

        <jsp:include page="../includes/nav.jsp"/>
        <main class="main-content">
            <!-- TOPBAR -->
            <jsp:include page="../includes/top.jsp">

                <jsp:param
                    name="titulo"
                    value="Gestión de Métodos de Pago"/>

                <jsp:param
                    name="modulo"
                    value="Pagos"/>

            </jsp:include>

            <!-- CONTENIDO -->
            <div class="content-section">
                <div class="content-card">

                    <div class="card-header-custom">
                        <div>

                            <h5 class="card-title">
                                Gestión de Métodos de Pagos
                            </h5>

                            <div class="card-subtitle">
                                Administración de métodos de pago
                            </div>
                        </div>

                    </div>

                    <div class="marca-toolbar">
                        <button
                            class="action-btn"
                            onclick="abrirModal()">

                            <i class="fas fa-plus"></i>
                            Nuevo Pago

                        </button>
                        <div class="search-container">

                            <form
                                action="${pageContext.request.contextPath}/PagoServlet"
                                method="get">

                                <input
                                    type="hidden"
                                    name="accion"
                                    value="buscar">

                                <input
                                    type="text"
                                    name="nombre"
                                    placeholder="Buscar pago...">

                                <button
                                    type="submit"
                                    class="btn-buscar">

                                    <i class="fas fa-search"></i>

                                </button>

                                <a
                                    href="${pageContext.request.contextPath}/PagoServlet?accion=listar"
                                    class="btn-limpiar">

                                    Mostrar Todos

                                </a>

                            </form>

                        </div>



                    </div >

                    <div class="table-responsive">

                        <table class="table table-hover align-middle">
                            <thead>
                                <tr>

                                    <th>ID</th>
                                    <th>Nombre</th>
                                    <th>Estado</th>
                                    <th>Acciones</th>

                                </tr>

                            </thead>

                            <tbody>

                                <c:forEach
                                    items="${listaPagos}"
                                    var="cat">

                                    <tr>

                                        <td>${cat.idPago}</td>

                                        <td>${cat.nombre}</td>

                                        <td>

                                            <c:choose>

                                                <c:when test="${cat.estado}">

                                                    <span class="estado-activo">

                                                        Activo

                                                    </span>

                                                </c:when>

                                                <c:otherwise>

                                                    <span class="estado-inactivo">

                                                        Inactivo

                                                    </span>

                                                </c:otherwise>

                                            </c:choose>

                                        </td>

                                        <td> 

                                            <div class="acciones">
                                                <a
                                                    href="${pageContext.request.contextPath}/PagoServlet?accion=editar&id=${cat.idPago}"
                                                    class="btn-editar">

                                                    <i class="fas fa-pen"></i>

                                                </a>


                                                <a
                                                    href="${pageContext.request.contextPath}/PagoServlet?accion=estado&id=${cat.idPago}"
                                                    class="btn-estado"

                                                    onclick="return confirm('¿Desea cambiar el estado de este método de pago?');">

                                                    <c:choose>

                                                        <c:when test="${cat.estado}">

                                                            <%--<i class="fas fa-ban"></i> --%>

                                                            <i class="fas fa-trash"></i>
                                                        </c:when>

                                                        <c:otherwise>

                                                            <i class="fas fa-check"></i>


                                                        </c:otherwise>

                                                    </c:choose>

                                                </a> 
                                            </div>

                                        </td>

                                    </tr>

                                </c:forEach>

                            </tbody>

                        </table>
                    </div>


                    <div class="pagination">
                        <%
                            Integer paginaActual
                                    = (Integer) request.getAttribute(
                                            "paginaActual"
                                    );

                            Integer totalPaginas
                                    = (Integer) request.getAttribute(
                                            "totalPaginas"
                                    );

                            if (paginaActual != null
                                    && totalPaginas != null) {

                                for (int i = 1;
                                        i <= totalPaginas;
                                        i++) {
                        %>

                        <a
                            href="${pageContext.request.contextPath}/PagoServlet?accion=listar&pagina=<%=i%>"

                            class="<%= (i == paginaActual)
                                    ? "active-page"
                                    : ""%>">

                            <%=i%>

                        </a>

                        <%
                                }
                            }
                        %>
                    </div>



                </div>

            </div>

        </main>


        <!-- MODAL NUEVA CATEGORÍA -->

        <div id="modalPago" class="modal">

            <div class="modal-content">

                <div class="modal-header">

                    <h2>Nuevo Método de Pago</h2>

                    <span
                        class="close"
                        onclick="cerrarModal()">

                        &times;

                    </span>

                </div>

                <form
                    action="${pageContext.request.contextPath}/PagoServlet"

                    method="post">

                    <input
                        type="hidden"
                        name="accion"
                        value="registrar">

                    <div class="form-group">

                        <label>Nombre</label>

                        <input
                            type="text"
                            name="nombre"
                            required>

                    </div>



                    <button
                        type="submit"
                        class="action-btn">

                        Guardar

                    </button>

                </form>

            </div>

        </div>



        <!-- MODAL EDITAR -->  

        <c:if test="${pagoEditar != null}">

            <div
                id="modalEditar"
                class="modal"
                style="display:flex;">

                <div class="modal-content">

                    <div class="modal-header">

                        <h2>Editar Pago</h2>

                        <a
                            href="${pageContext.request.contextPath}/PagoServlet?accion=listar"
                            class="close">

                            &times;

                        </a>

                    </div>

                    <form
                        action="${pageContext.request.contextPath}/PagoServlet"
                        method="post">

                        <input
                            type="hidden"
                            name="accion"
                            value="actualizar">

                        <input
                            type="hidden"
                            name="idPago"
                            value="${pagoEditar.idPago}">

                        <div class="form-group">

                            <label>Nombre</label>

                            <input
                                type="text"
                                name="nombre"
                                value="${pagoEditar.nombre}"
                                required>

                        </div>



                        <%--<button
                            type="submit"
                            class="action-btn">

                Actualizar

            </button> --%>



                        <div class="form-buttons">

                            <button
                                type="submit"
                                class="action-btn">

                                Actualizar

                            </button>

                            <a
                                href="${pageContext.request.contextPath}/PagoServlet?accion=listar"
                                class="btn-cancela">

                                Cancelar

                            </a>

                        </div>

                    </form>


                </div>

            </div>

        </c:if>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

        <script src="${pageContext.request.contextPath}/assets/js/admin.js"></script>

        <script>

                            function abrirModal() {

                                document
                                        .getElementById("modalPago")
                                        .style.display = "flex";
                            }

                            function cerrarModal() {

                                document
                                        .getElementById("modalPago")
                                        .style.display = "none";
                            }

                            window.onclick = function (event) {

                                let modal =
                                        document.getElementById(
                                                "modalPago"
                                                );

                                if (event.target === modal) {

                                    modal.style.display = "none";
                                }
                            }

        </script>

    </body>
</html>

