<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <!--  PARA ADAPTAR A CUALQUIER DISPOSITIVO-->
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>
            Usuarios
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
              href="${pageContext.request.contextPath}/assets/css/usuarios_1.css">
    </head>
    <body>
        <!-- SIDEBAR -->
        <jsp:include page="../includes/nav.jsp"/>
        <main class="main-content">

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

                            <h5 class="card-title">Usuarios</h5>

                            <div class="card-subtitle">
                                Gestión de usuarios del sistema
                            </div>
                        </div>

                    </div>

                    <div class="marca-toolbar">
                        <a
                            href="${pageContext.request.contextPath}/UsuarioServlet?accion=nuevo"
                            class="action-btn">

                            <i class="fas fa-plus"></i>

                            Nuevo

                        </a>
                            
                        <div class="search-container">
                            <form
                                action="UsuarioServlet"
                                method="get">

                                <input
                                    type="hidden"
                                    name="accion"
                                    value="buscar">

                                <input
                                    type="text"
                                    name="txtBuscar"
                                    placeholder="Buscar usuario">

                                <button
                                    type="submit"
                                    class="action-btn">

                                    <i class="fas fa-search"></i>
                                    Buscar

                                </button>

                                <a
                                    href="RolServlet?accion=listar&idRol=${p.idRol}"
                                    class="action-btn">
                                    <i class="fas fa-user-shield"></i>
                                    Roles
                                </a>

                            </form>
                        </div>
                    </div>

                                    
                                    <div class="table-responsive">
                    <table class="table table-hover align-middle">

                        <thead>

                            <tr>

                                <th>ID</th>
                                <th>Rol</th>
                                <th>Nombres</th>
                                <th>Apellidos</th>
                                <th>Usuario</th>
                                <th>Email</th>
                                <th>Teléfono</th>
                                <th>Estado</th>
                                <th>Acciones</th>

                            </tr>

                        </thead>

                        <tbody>

                            <c:forEach
                                items="${listaUsuarios}"
                                var="u">

                                <tr>

                                    <td>${u.idUsuario}</td>

                                    <td>${u.rol.nombre}</td>

                                    <td>${u.nombres}</td>

                                    <td>${u.apellidos}</td>

                                    <td>${u.username}</td>

                                    <td>${u.email}</td>

                                    <td>${u.telefono}</td>

                                    <td>

                                        <c:choose>

                                            <c:when test="${u.estado}">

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
                                            href="${pageContext.request.contextPath}/UsuarioServlet?accion=editar&id=${u.idUsuario}"
                                            class="btn-editar">

                                            <i class="fas fa-pen"></i>

                                        </a>

                                        <a
                                            href="${pageContext.request.contextPath}/UsuarioServlet?accion=estado&id=${u.idUsuario}"
                                            class="btn-eliminar"
                                            onclick="return confirm('¿Desea cambiar el estado del usuario?');">

                                            <c:choose>

                                                <c:when test="${u.estado}">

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

                    <%--<div class="pagination">

            <c:forEach
                begin="1"
                end="${totalPaginas}"
                var="i">

                <a
                    href="${pageContext.request.contextPath}/UsuarioServlet?accion=listar&pagina=${i}"
                    class="${i == paginaActual ? 'active' : ''}">

                    ${i}

                </a>

            </c:forEach>

        </div>--%>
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
                            href="${pageContext.request.contextPath}/UsuarioServlet?accion=listar&pagina=<%=i%>"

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
