<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>
<html>

    <head>

        <meta http-equiv="Content-Type"
              content="text/html; charset=UTF-8">

        <title>Ventas</title>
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
              href="${pageContext.request.contextPath}/assets/css/ventas.css">



    </head>

    <body>

        <jsp:include page="../includes/nav.jsp"/>

        <main class="main-content">
            <!-- TOPBAR -->
            <jsp:include page="../includes/top.jsp">

                <jsp:param
                    name="titulo"
                    value="Gestión de Ventas"/>

                <jsp:param
                    name="modulo"
                    value="Ventas"/>

            </jsp:include>

            <!-- CONTENIDO -->

            <div class="content-section">
                <div class="content-card">

                    <div class="card-header-custom">
                        <div>

                            <h5 class="card-title">Ventas</h5>

                            <div class="card-subtitle">
                                Administración de ventas
                            </div>
                        </div>

                    </div>

                    <div class="marca-toolbar">



                        <!-- BUSCADOR -->

                        <div class="search-container">

                            <form
                                action="${pageContext.request.contextPath}/VentaServlet"
                                method="get"
                                style="display:flex; gap:10px;">

                                <input
                                    type="hidden"
                                    name="accion"
                                    value="buscar">

                                <input
                                    type="text"
                                    name="txtBuscar"
                                    placeholder="Buscar venta por cliente...">

                                <button
                                    type="submit"
                                    class="action-btn">

                                    <i class="fas fa-search"></i>

                                    Buscar

                                </button>

                                <a
                                    href="${pageContext.request.contextPath}/VentaServlet"
                                    class="action-btn">

                                    Mostrar Todo

                                </a>


                                <a
                                    href="CuponServlet?accion=listar&idCupon=${p.idCupon}"
                                    class="action-btn">
                                    <i class="bi bi-gift"></i>
                                    Cupones
                                </a>

                            </form>

                        </div>

                        <!-- NUEVA VENTA -->

                        <a
                            href="${pageContext.request.contextPath}/VentaServlet?accion=nuevo"
                            class="action-btn">

                            <i class="fas fa-plus"></i>

                            Nueva Venta

                        </a>


                    </div>

                    <!-- TABLA -->

                    <div class="table-responsive">
                        <table class="table table-hover align-middle">

                            <thead>

                                <tr>

                                    <th>ID</th>

                                    <th>Fecha</th>

                                    <th>Cliente</th>

                                    <th>Comprobante</th>

                                    <th>Total</th>

                                    <th>Estado</th>

                                    <th>Acciones</th>

                                </tr>

                            </thead>

                            <tbody>

                                <c:forEach
                                    items="${listaVentas}"
                                    var="v">

                                    <tr>

                                        <td>
                                            ${v.idVenta}
                                        </td>

                                        <td>
                                            ${v.fechaVenta}
                                        </td>

                                        <td>
                                            ${v.cliente.nombres}
                                        </td>

                                        <td>

                                            ${v.tipoComprobante}


                                            ${v.numeroComprobante}

                                        </td>

                                        <td>

                                            S/. ${v.total}

                                        </td>

                                        <td>

                                            <c:choose>

                                                <c:when test="${v.estado == 'PAGADA'}">

                                                    <span class="estado-activo">

                                                        PAGADA

                                                    </span>

                                                </c:when>

                                                <c:when test="${v.estado == 'PENDIENTE'}">

                                                    <span
                                                        style="
                                                        color:#856404;
                                                        background:#fff3cd;
                                                        padding:4px 8px;
                                                        border-radius:5px;">

                                                        PENDIENTE

                                                    </span>

                                                </c:when>

                                                <c:otherwise>

                                                    <span class="estado-inactivo">

                                                        ANULADA

                                                    </span>

                                                </c:otherwise>

                                            </c:choose>

                                        </td>

                                        <td>
                                            <div class="acciones">

                                                <!-- VER -->

                                                <a
                                                    href="${pageContext.request.contextPath}/VentaServlet?accion=ver&id=${v.idVenta}"
                                                    class="btn-editar">

                                                    <i class="fas fa-eye"></i>

                                                </a>

                                                <!-- PDF -->

                                                <a
                                                    href="${pageContext.request.contextPath}/VentaServlet?accion=pdf&id=${v.idVenta}"
                                                    class="btn-pdf">

                                                    <i class="fas fa-file-pdf"></i>
                                                    PDF

                                                </a>

                                                <!-- ANULAR -->

                                                <c:if test="${v.estado != 'ANULADA'}">

                                                    <a
                                                        href="${pageContext.request.contextPath}/VentaServlet?accion=anular&id=${v.idVenta}"
                                                        class="btn-eliminar"
                                                        onclick="return confirm('¿Desea anular la venta?');">

                                                        <i class="fas fa-ban"></i>

                                                    </a>

                                                </c:if>
                                            </div>

                                        </td>

                                    </tr>

                                </c:forEach>

                            </tbody>

                        </table>
                    </div>



                    <!-- PAGINACIÓN -->

                    <div class="pagination">

                        <%
                            Integer paginaActual
                                    = (Integer) request.getAttribute(
                                            "paginaActual");

                            Integer totalPaginas
                                    = (Integer) request.getAttribute(
                                            "totalPaginas");

                            if (paginaActual != null
                                    && totalPaginas != null) {

                                for (int i = 1;
                                        i <= totalPaginas;
                                        i++) {
                        %>

                        <a
                            href="${pageContext.request.contextPath}/VentaServlet?accion=listar&pagina=<%=i%>"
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
