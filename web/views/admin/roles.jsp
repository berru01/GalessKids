<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>
            Roles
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
              href="${pageContext.request.contextPath}/assets/css/roles_1.css">



    </head>
    <body>
        <jsp:include page="../includes/nav.jsp"/>

        <main class="main-content">
            <!-- TOPBAR -->
            <jsp:include page="../includes/top.jsp">

                <jsp:param
                    name="titulo"
                    value="Gestión de Roles"/>

                <jsp:param
                    name="modulo"
                    value="Roles"/>

            </jsp:include>

            <!-- CONTENIDO -->

            <div class="content-section">
                <div class="content-card">

                    <div class="card-header-custom">
                        <div>

                            <h5 class="card-title">Roles</h5>

                            <div class="card-subtitle">
                                Gestión de Roles del Sistema
                            </div>
                        </div>

                    </div>

                    <div class="marca-toolbar">

                        <a
                            href="${pageContext.request.contextPath}/RolServlet?accion=nuevo"
                            class="action-btn">

                            <i class="fas fa-plus"></i>

                            Nuevo

                        </a>


                        <div class="search-container">
                            <form
                                action="RolServlet"
                                method="get">

                                <input
                                    type="hidden"
                                    name="accion"
                                    value="buscar">

                                <input
                                    type="text"
                                    name="txtBuscar"
                                    placeholder="Buscar rol">

                                <button
                                    type="submit"
                                    class="action-btn">

                                    <i class="fas fa-search"></i>
                                    Buscar

                                </button>

                                <a
                                    href="${pageContext.request.contextPath}/UsuarioServlet?accion=listar"
                                    class="action-btn">

                                    Regresar

                                </a>




                            </form>
                        </div>

                    </div>


                    <div class="table-responsive">
                        <table class="table table-hover align-middle">

                            <thead>

                                <tr>

                                    <th>ID</th>
                                    <th>Nombre</th>
                                    <th>Descripción</th>
                                    <th>Estado</th>
                                    <th>Acciones</th>

                                </tr>

                            </thead>

                            <tbody>

                                <c:forEach
                                    items="${listaRoles}"
                                    var="r">

                                    <tr>

                                        <td>${r.idRol}</td>

                                        <td>${r.nombre}</td>

                                        <td>${r.descripcion}</td>

                                        <td>

                                            <c:choose>

                                                <c:when test="${r.estado}">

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
                                                    href="${pageContext.request.contextPath}/RolServlet?accion=editar&id=${r.idRol}"
                                                    class="btn-editar">

                                                    <i class="fas fa-pen"></i>

                                                </a>

                                                <a
                                                    href="${pageContext.request.contextPath}/RolServlet?accion=estado&id=${r.idRol}"
                                                    class="btn-eliminar"
                                                    onclick="return confirm('¿Desea cambiar el estado del rol?');">

                                                    <c:choose>

                                                        <c:when test="${r.estado}">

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
                            href="${pageContext.request.contextPath}/RolServlet?accion=listar&pagina=<%=i%>"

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

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

        <script src="${pageContext.request.contextPath}/assets/js/admin.js"></script>
    </body>
</html>
