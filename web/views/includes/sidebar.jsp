<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="model.Usuario"%>

<%--<%
    Usuario usuario
            = (Usuario) session.getAttribute(
                    "usuario"
            );

    int rol
            = usuario.getRol()
                    .getIdRol();
%> --%>
<%
    Usuario usuario
            = (Usuario) session.getAttribute(
                    "usuario"
            );

    if (usuario == null) {

        response.sendRedirect(
                request.getContextPath()
                + "/views/admin/login.jsp"
        );

        return;
    }

    int rol
            = usuario.getRol()
                    .getIdRol();
%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <!--  PARA ADAPTAR A CUALQUIER DISPOSITIVO-->
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Sidebar</title>
        <link href="../../assets/css/sidebar.css" rel="stylesheet" type="text/css"/>

        <link rel="stylesheet"
              href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css">
        <link rel="stylesheet"
              href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">

    </head>
    <body>
        <div class="sidebar-admin">

            <div class="sidebar-logo">
                <h2>GALESS <span>KIDS</span></h2>
            </div>



            <%-- VER ROL
            <div class="sidebar-user">

                <strong>
                    <%= usuario.getNombreCompleto()%>
                </strong>

                <br>

                <small>
                    <%= usuario.getRol().getNombre()%>
                </small>

            </div>
            <p>Rol:<%= rol%></p>--%>


            <ul class="sidebar-menu">  
                <%--<li>
                   <a href="${pageContext.request.contextPath}//views/admin/dashboard.jsp">
                       <i class="fas fa-chart-line"></i>
                       Dashboard
                   </a>
               </li>
               <li>
                   <a href="${pageContext.request.contextPath}/CompraServlet?accion=listar">
                       <i class="fas fa-chart-line"></i>
                       Compra
                   </a>
               </li>--%>
                <%
                    if (rol == 1 || rol == 5 || rol == 3 || rol == 4 || rol == 2) {
                %>

                <li>
                    <a href="${pageContext.request.contextPath}//views/admin/dashboard.jsp">
                        <i class="fas fa-chart-line"></i>
                        Dashboard
                    </a>
                </li>
                <%
                    }
                %>



                <%
                    if (rol == 1 || rol == 5 || rol == 3) {
                %>
                <li>
                    <a href="${pageContext.request.contextPath}/ProductoServlet?accion=listar">
                        <i class="fas fa-box"></i>
                        Productos
                    </a>
                </li>
                <%
                    }
                %>


                <%
                    if (rol == 1 || rol == 5 || rol == 3) {
                %>
                <li>
                    <a href="${pageContext.request.contextPath}/CategoriaServlet?accion=listar">
                        <i class="fas fa-tags"></i>
                        Categorías
                    </a>
                </li>
                <%
                    }
                %>


                <%
                    if (rol == 1 || rol == 5 || rol == 3) {
                %>
                <li>
                    <a href="${pageContext.request.contextPath}/MarcaServlet?accion=listar">
                        <i class="bi bi-r-circle"></i>
                        Marcas
                    </a>
                </li>
                <%
                    }
                %>


                <%
                    if (rol == 1 || rol == 5 || rol == 3) {
                %>
                <li>
                    <a href="${pageContext.request.contextPath}/TallaServlet?accion=listar">
                        <i class="bi bi-rulers"></i>
                        Tallas
                    </a>
                </li>
                <%
                    }
                %>

                <%
                    if (rol == 1 || rol == 5 || rol == 3) {
                %>
                <li>
                    <a href="${pageContext.request.contextPath}/ColorServlet?accion=listar">
                        <i class="bi bi-palette"></i>
                        Colores
                    </a>
                </li>
                <%
                    }
                %>
                
                
                <%
                    if (rol == 1) {
                %>

                <li>
                    <a href="${pageContext.request.contextPath}/ClienteServlet?accion=listar">
                        <i class="fas fa-address-card"></i>
                        Clientes
                    </a>
                </li>

                <%
                    }
                %>

                <%
                    if (rol == 1 || rol == 5 || rol == 3) {
                %>
                <li>
                    <a href="${pageContext.request.contextPath}/CompraServlet?accion=listar">
                        <i class="fas fa-shopping-cart"></i>
                        Compras
                    </a>
                </li>
                <%
                    }
                %>

                <%
                    if (rol == 1 || rol == 5 || rol == 4 || rol == 2) {
                %>
                <li>
                    <a href="${pageContext.request.contextPath}/VentaServlet?accion=listar">
                        <i class="bi bi-bag-heart-fill"></i>
                        Ventas
                    </a>
                </li>
                <%
                    }
                %>


                <%
                    if (rol == 1 || rol == 5 || rol == 3) {
                %>
                <li>
                    <a href="${pageContext.request.contextPath}/MovimientoInventarioServlet?accion=listar">
                        <i class="bi bi-clipboard2-data"></i>
                        Inventario
                    </a>
                </li>
                <%
                    }
                %>


                <%
                    if (rol == 1) {
                %>
                <li>
                    <a href="${pageContext.request.contextPath}/UsuarioServlet?accion=listar">
                        <i class="fas fa-users"></i>
                        Usuarios
                    </a>
                </li>
                <%
                    }
                %>


                

                <%-- seguira bloquedo hasta el final<li>
                    <a href="../tienda/notfound.jsp">
                        <i class="fas fa-shopping-cart"></i>
                        Pedidos
                    </a>
                </li>--%>

                <%--<li>
                    <a href="reportes.jsp">
                        <i class="fas fa-chart-bar"></i>
                        Reportes
                    </a>
                </li> --%>

                <li>
                    <a href="${pageContext.request.contextPath}/views/admin/login.jsp">
                        <i class="fas fa-sign-out-alt"></i>
                        Cerrar Sesión
                    </a>
                </li>
            </ul>

        </div>
    </body>
</html>
