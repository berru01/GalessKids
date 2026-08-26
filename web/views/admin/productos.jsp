<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <!--  PARA ADAPTAR A CUALQUIER DISPOSITIVO-->
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Productos</title>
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
              href="${pageContext.request.contextPath}/assets/css/productos_1.css">


    </head>
    <body>


        <jsp:include page="../includes/nav.jsp"/>

        <main class="main-content">
            <!-- TOPBAR -->
            <jsp:include page="../includes/top.jsp">

                <jsp:param
                    name="titulo"
                    value="Gestión de Productos"/>

                <jsp:param
                    name="modulo"
                    value="Productos"/>

            </jsp:include>

            <!-- CONTENIDO -->
            <div class="content-section">
                <div class="content-card">

                    <div class="card-header-custom">
                        <div>

                            <h5 class="card-title">Gestión de Productos</h5>

                            <div class="card-subtitle">
                                Administración de productos de la tienda
                            </div>

                        </div>
                    </div>

                    <div class="marca-toolbar">


                        <a
                            href="${pageContext.request.contextPath}/ProductoServlet?accion=nuevo"
                            class="action-btn">

                            <i class="fas fa-plus"></i>
                            Nuevo Producto

                        </a>


                        <div class="search-container">

                            <form
                                action="${pageContext.request.contextPath}/ProductoServlet"
                                method="get">

                                <input
                                    type="hidden"
                                    name="accion"
                                    value="buscar">

                                <input
                                    type="text"
                                    name="txtBuscar"
                                    placeholder="Buscar producto...">

                                <button
                                    type="submit"
                                    class="action-btn">

                                    <i class="fas fa-search"></i>

                                    Buscar

                                </button>

                                <a
                                    href="${pageContext.request.contextPath}/ProductoServlet?accion=listar"
                                    class="action-btn">

                                    Mostrar Todos

                                </a>


                                <a
                                    href="ProductoVarianteServlet?accion=listar&idProducto=${p.idProducto}"
                                    class="action-btn">
                                    Variantes
                                </a>

                            </form>

                        </div>

                    </div>

                    <div class="table-responsive">

                        <table class="table table-hover align-middle">

                            <thead>

                                <tr>

                                    <th>ID</th>
                                    <th>Código</th>
                                    <th>Producto</th>
                                    <th>Categoría</th>
                                    <th>Marca</th>
                                    <th>Compra</th>
                                    <th>Venta</th>
                                    <th>Imagen</th>
                                    <th>Estado</th>
                                    <th>Acciones</th>

                                </tr>

                            </thead>

                            <tbody>

                                <c:forEach
                                    items="${listaProductos}"
                                    var="p">

                                    <tr>

                                        <td>${p.idProducto}</td>

                                        <td>${p.codigo}</td>

                                        <td>${p.nombre}</td>

                                        <td>${p.categoria.nombre}</td>

                                        <td>${p.marca.nombre}</td>

                                        <td>S/ ${p.precioCompra}</td>

                                        <td>S/ ${p.precioVenta}</td>

                                        <td>

                                            <c:choose>

                                                <c:when test="${not empty p.imagenPrincipal}">

                                                    <img
                                                        src="${pageContext.request.contextPath}/uploads/${p.imagenPrincipal}"
                                                        width="30"
                                                        <%--height="50" --%>
                                                        style="object-fit:cover;">

                                                </c:when>

                                                <c:otherwise>

                                                    <img
                                                        src="${pageContext.request.contextPath}/assets/img/no-image.png"
                                                        width="30"
                                                        <%--height="80"--%> > 

                                                </c:otherwise>

                                            </c:choose>

                                        </td>



                                        <td>

                                            <c:choose>

                                                <c:when test="${p.estado}">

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
                                                    href="${pageContext.request.contextPath}/ProductoServlet?accion=editar&id=${p.idProducto}"
                                                    class="btn-editar">

                                                    <i class="fas fa-pen"></i>
                                                </a>




                                                <a
                                                    href="${pageContext.request.contextPath}/ImagenProductoServlet?accion=listar&idProducto=${p.idProducto}"
                                                    class="btn-editar">

                                                    <i class="fas fa-images"></i>

                                                </a>



                                                <a
                                                    href="${pageContext.request.contextPath}/ProductoServlet?accion=estado&id=${p.idProducto}"
                                                    class="btn-eliminar"
                                                    onclick="return confirm('¿Desea cambiar el estado del producto?');">

                                                    <c:choose>

                                                        <c:when test="${p.estado}">

                                                            <%-- <i class="fas fa-power-off"></i>--%>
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
                            href="${pageContext.request.contextPath}/ProductoServlet?accion=listar&pagina=<%=i%>"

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
