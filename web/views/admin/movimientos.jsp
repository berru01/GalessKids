<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <!--  PARA ADAPTAR A CUALQUIER DISPOSITIVO-->
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Movimientos de Inventario</title>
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
              href="${pageContext.request.contextPath}/assets/css/movimientos_1.css">


    </head>
    <body>
        <jsp:include page="../includes/nav.jsp"/>

        <main class="main-content">
            <!-- TOPBAR -->
            <jsp:include page="../includes/top.jsp">

                <jsp:param
                    name="titulo"
                    value="Gestión de Inventario"/>

                <jsp:param
                    name="modulo"
                    value="Movimientos"/>

            </jsp:include>

            <!-- CONTENIDO -->

        <div class="content-section">
                <div class="content-card">

                    <div class="card-header-custom">
            <div class="dashboard-header">
                <div>

                <h5 class="card-title">Movimientos de Inventario</h5>

                <div class="card-subtitle">Control de entradas, salidas y ajustes</div>
                </div>

            </div>
                         </div>

            <div style="margin-bottom:20px;">

                <div class="marca-toolbar">

                    <a
                        href="${pageContext.request.contextPath}/MovimientoInventarioServlet?accion=nuevo"
                        class="action-btn">

                        <i class="fas fa-plus"></i>
                        Nuevo Movimiento

                    </a>


                    <div class="search-container">

                        <form
                            action="${pageContext.request.contextPath}/MovimientoInventarioServlet"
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
                                href="${pageContext.request.contextPath}/MovimientoInventarioServlet?accion=listar"
                                class="action-btn">

                                Mostrar Todos

                            </a>


                        </form>



                    </div>  



                </div>

            </div>    

            <div class="table-responsive">

                <table class="table table-hover align-middle">

                    <thead>

                        <tr>

                            <th>ID</th>
                            <th>Producto</th>
                            <th>Talla</th>
                            <th>Color</th>
                            <th>Tipo</th>
                            <th>Cantidad</th>
                            <th>Fecha</th>
                            <th>Estado</th>
                            <th>Acciones</th>

                        </tr>

                    </thead>

                    <tbody>

                        <c:forEach
                            items="${listaMovimientos}"
                            var="mov">

                            <tr>

                                <td>${mov.idMovimiento}</td>

                                <td>
                                    ${mov.variante.producto.nombre}
                                </td>

                                <td>
                                    ${mov.variante.talla.nombre}
                                </td>

                                <td>
                                    ${mov.variante.color.nombre}
                                </td>

                                <td>
                                    ${mov.tipoMovimiento}
                                </td>

                                <td>
                                    ${mov.cantidad}
                                </td>

                                <td>
                                    ${mov.fechaMovimiento}
                                </td>

                                <td>

                                    <c:choose>

                                        <c:when test="${mov.estado}">
                                            Activo
                                        </c:when>

                                        <c:otherwise>
                                            Anulado
                                        </c:otherwise>

                                    </c:choose>

                                </td>

                                <td>
                                    <div class="acciones">

                                    <c:if test="${mov.estado}">
                                        
                                        

                                        <a
                                            href="${pageContext.request.contextPath}/MovimientoInventarioServlet?accion=anular&id=${mov.idMovimiento}"
                                            class="action-btn delete-btn"
                                            onclick="return confirm('¿Anular movimiento?')">
                                            <i class="bi bi-eraser-fill"></i>

                                            Anular

                                        </a>

                                    </c:if>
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
                        href="${pageContext.request.contextPath}/MovimientoInventarioServlet?accion=listar&pagina=<%=i%>"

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
        <script src="${pageContext.request.contextPath}/assets/js/fullscreen.js"></script>
    </body>
</html>
