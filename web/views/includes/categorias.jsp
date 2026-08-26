<%-- 
    Document   : cate
    Created on : 24 jun. 2026, 9:24:21 a. m.
    Author     : joebe
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Categorías - KidsStore Admin</title>
    <!-- Bootstrap 5 CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <!-- Bootstrap Icons -->
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css">
    <link href="../../assets/css/nav.css" rel="stylesheet" type="text/css"/>
    <link href="../../assets/css/movimiento_form.css" rel="stylesheet" type="text/css"/>
    
    
    

        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/dashboard.css">

        <link rel="stylesheet"
              href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">

        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/nav.css">
        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/usuarios.css">
    
    </head>
    <body>
 
<div class="main-content">

            <div class="dashboard-header">

                <h1>Usuarios</h1>

                <p>
                    Gestión de usuarios del sistema
                </p>

            </div>

            <div class="dashboard-card">

                <div
                    style="display:flex;
                    justify-content:space-between;
                    margin-bottom:20px;">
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
                    <a
                        href="${pageContext.request.contextPath}/UsuarioServlet?accion=nuevo"
                        class="action-btn">

                        <i class="fas fa-plus"></i>

                        Nuevo

                    </a>

                </div>

                <table>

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

                                <td
                                    style="display:flex;
                                    gap:15px;
                                    justify-content:center;">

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

                                </td>

                            </tr>

                        </c:forEach>

                    </tbody>

                </table>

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

    
    
    </body>
</html>
