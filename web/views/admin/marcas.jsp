<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">

        <title>
            Gestión de Marcas
        </title>

        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/marcas.css">

        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/dashboard.css">

        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/sidebar.css">

        <link rel="stylesheet"
              href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">

    </head>
    <body>

        <!-- Includes -->
        <jsp:include page="../includes/sidebar.jsp"/>

        <div class="main-content">

            <div class="dashboard-header">

                <h1>
                    Gestión de Marcas
                </h1>

                <p>
                    Administración de marcas de productos
                </p>

            </div>

            <div class="quick-actions">
                <button
                    class="action-btn"
                    onclick="abrirModal()">

                    <i class="fas fa-plus"></i>
                    Nueva Marca

                </button>
                <div class="search-container">

                    <form
                        action="${pageContext.request.contextPath}/MarcaServlet"
                        method="get">

                        <input
                            type="hidden"
                            name="accion"
                            value="buscar">

                        <input
                            type="text"
                            name="nombre"
                            placeholder="Buscar marca...">

                        <button
                            type="submit"
                            class="btn-buscar">

                            <i class="fas fa-search"></i>

                        </button>

                        <a
                            href="${pageContext.request.contextPath}/MarcaServlet?accion=listar"
                            class="btn-limpiar">

                            Mostrar Todas

                        </a>

                    </form>
                </div>


            </div>
            <div class="dashboard-card">
                <table>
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
                            items="${listaMarcas}"
                            var="cat">

                            <tr>

                                <td>${cat.idMarca}</td>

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

                                <td style="display: flex; gap: 15px; justify-content: center; align-items: center;"> 

                                    <a
                                        href="${pageContext.request.contextPath}/MarcaServlet?accion=editar&id=${cat.idMarca}"
                                        class="btn-editar">

                                        <i class="fas fa-pen"></i>

                                    </a>
                                        
                                    <a
                                        href="${pageContext.request.contextPath}/MarcaServlet?accion=estado&id=${cat.idMarca}"
                                        class="btn-estado"

                                        onclick="return confirm('¿Desea cambiar el estado de esta marca?');">

                                        <c:choose>

                                            <c:when test="${cat.estado}">

                                                <i class="fas fa-trash"></i>
                                            </c:when>

                                            <c:otherwise>

                                                <i class="fas fa-check"></i>

                                            </c:otherwise>

                                        </c:choose>

                                    </a> 

                                </td>

                            </tr>

                        </c:forEach>

                    </tbody>
                </table>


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
                        href="${pageContext.request.contextPath}/MarcaServlet?accion=listar&pagina=<%=i%>"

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


        <!-- MODAL NUEVA CATEGORÍA -->

        <div id="modalMarca" class="modal">

            <div class="modal-content">

                <div class="modal-header">

                    <h2>Nueva Marca</h2>

                    <span
                        class="close"
                        onclick="cerrarModal()">

                        &times;

                    </span>

                </div>

                <form
                    action="${pageContext.request.contextPath}/MarcaServlet"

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

        <c:if test="${marcaEditar != null}">

            <div
                id="modalEditar"
                class="modal"
                style="display:flex;">

                <div class="modal-content">

                    <div class="modal-header">

                        <h2>Editar Categoría</h2>

                        <a
                            href="${pageContext.request.contextPath}/MarcaServlet?accion=listar"
                            class="close">

                            &times;

                        </a>

                    </div>

                    <form
                        action="${pageContext.request.contextPath}/MarcaServlet"
                        method="post">

                        <input
                            type="hidden"
                            name="accion"
                            value="actualizar">

                        <input
                            type="hidden"
                            name="idMarca"
                            value="${marcaEditar.idMarca}">

                        <div class="form-group">

                            <label>Nombre</label>

                            <input
                                type="text"
                                name="nombre"
                                value="${marcaEditar.nombre}"
                                required>

                        </div>

                        <div class="form-buttons">

                            <button
                                type="submit"
                                class="action-btn">

                                Actualizar

                            </button>

                            <a
                                href="${pageContext.request.contextPath}/MarcaServlet?accion=listar"
                                class="btn-cancela">

                                Cancelar

                            </a>

                        </div>

                    </form>


                </div>

            </div>

        </c:if>


        <script>

            function abrirModal() {

                document
                        .getElementById("modalMarca")
                        .style.display = "flex";
            }

            function cerrarModal() {

                document
                        .getElementById("modalMarca")
                        .style.display = "none";
            }

            window.onclick = function (event) {

                let modal =
                        document.getElementById(
                                "modalMarca"
                                );

                if (event.target === modal) {

                    modal.style.display = "none";
                }
            }

        </script>
    </body>
</html>
