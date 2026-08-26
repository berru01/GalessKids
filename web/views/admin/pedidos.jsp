<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>
<html>

    <head>

        <meta charset="UTF-8">
        <!--  PARA ADAPTAR A CUALQUIER DISPOSITIVO-->
        <meta name="viewport" content="width=device-width, initial-scale=1.0">

        <title>Pedidos Web</title>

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
              href="${pageContext.request.contextPath}/assets/css/pedidos.css">

        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/oc.css">

    </head>

    <body>

        <jsp:include page="../includes/nav.jsp"/>

        <main class="main-content">

            <jsp:include page="../includes/top.jsp">

                <jsp:param
                    name="titulo"
                    value="Pedidos Web"/>

                <jsp:param
                    name="modulo"
                    value="Pedidos"/>

            </jsp:include>

            <div class="content-section">

                <div class="content-card">

                    <div class="card-header-custom">

                        <div>

                            <h5 class="card-title">

                                Pedidos Web

                            </h5>

                            <div class="card-subtitle">

                                Administración de pedidos realizados desde la tienda virtual

                            </div>

                        </div>
                        <br>
                        <!-- BUSCAR -->
                        <div class="search-container">
                            <form
                                action="${pageContext.request.contextPath}/PedidoServlet"
                                method="get"
                                style="display:flex; gap:10px;">

                                <input
                                    type="hidden"
                                    name="accion"
                                    value="buscar">

                                <input
                                    type="text"
                                    name="txtBuscar"
                                    placeholder="Buscar pedido...">

                                <button
                                    type="submit"
                                    class="action-btn">

                                    <i class="fas fa-search"></i>

                                    Buscar

                                </button>

                                <a
                                    href="${pageContext.request.contextPath}/PedidoServlet"
                                    class="action-btn">

                                    Mostrar Todo

                                </a>

                            </form></div>
                        <!-- FIN BUSCAR -->   



                    </div>



                    <!-- TARJETAS -->
                    <div class="pedido-resumen">

                        <div class="pedido-card pendiente">
                            <span>Pendientes</span>
                            <strong>${resumen.pendientes}</strong>
                        </div>

                        <div class="pedido-card confirmado">
                            <span>Confirmados</span>
                            <strong>${resumen.confirmados}</strong>
                        </div>

                        <div class="pedido-card preparando">
                            <span>Preparando</span>
                            <strong>${resumen.preparando}</strong>
                        </div>

                        <div class="pedido-card enviado">
                            <span>Enviados</span>
                            <strong>${resumen.enviados}</strong>
                        </div>

                        <div class="pedido-card entregado">
                            <span>Entregados</span>
                            <strong>${resumen.entregados}</strong>
                        </div>

                        <div class="pedido-card cancelado">
                            <span>Cancelados</span>
                            <strong>${resumen.cancelados}</strong>
                        </div>

                    </div>



                    <!-- FILTROS -->

                    <div class="marca-toolbar">



                        <div
                            style="display:flex;
                            gap:10px;
                            flex-wrap:wrap;">

                            <a
                                href="${pageContext.request.contextPath}/PedidoServlet"
                                class="action-btn">

                                Todos

                            </a>

                            <a
                                href="${pageContext.request.contextPath}/PedidoServlet?accion=pendientes"
                                class="action-btn">

                                Pendientes

                            </a>

                            <a
                                href="${pageContext.request.contextPath}/PedidoServlet?accion=confirmados"
                                class="action-btn">

                                Confirmados

                            </a>

                            <a
                                href="${pageContext.request.contextPath}/PedidoServlet?accion=preparando"
                                class="action-btn">

                                Preparando

                            </a>

                            <a
                                href="${pageContext.request.contextPath}/PedidoServlet?accion=enviados"
                                class="action-btn">

                                Enviados

                            </a>

                            <a
                                href="${pageContext.request.contextPath}/PedidoServlet?accion=entregados"
                                class="action-btn">

                                Entregados

                            </a>

                            <a
                                href="${pageContext.request.contextPath}/PedidoServlet?accion=cancelados"
                                class="action-btn">

                                Cancelados

                            </a>

                        </div>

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

                                    <th>Estado Pedido</th>

                                    <th>Acciones</th>

                                </tr>

                            </thead>

                            <tbody>

                                <c:forEach
                                    items="${listaPedidos}"
                                    var="p">

                                    <tr>

                                        <td>

                                            ${p.idVenta}

                                        </td>

                                        <td>

                                            ${p.fechaVenta}

                                        </td>

                                        <td>

                                            ${p.cliente.nombres}
                                            ${p.cliente.apellidos}

                                        </td>

                                        <td>

                                            ${p.tipoComprobante}

                                            ${p.numeroComprobante}

                                        </td>

                                        <td>

                                            S/. ${p.total}

                                        </td>

                                        <td>

                                            <c:choose>

                                                <c:when test="${p.estadoPedido=='PENDIENTE'}">

                                                    <span
                                                        style="background:#ffc107;
                                                        color:#000;
                                                        padding:5px 10px;
                                                        border-radius:5px;">

                                                        PENDIENTE

                                                    </span>

                                                </c:when>

                                                <c:when test="${p.estadoPedido=='CONFIRMADO'}">

                                                    <span class="estado-activo">

                                                        CONFIRMADO

                                                    </span>

                                                </c:when>

                                                <c:when test="${p.estadoPedido=='PREPARANDO'}">

                                                    <span
                                                        style="background:#0dcaf0;
                                                        color:white;
                                                        padding:5px 10px;
                                                        border-radius:5px;">

                                                        PREPARANDO

                                                    </span>

                                                </c:when>

                                                <c:when test="${p.estadoPedido=='ENVIADO'}">

                                                    <span
                                                        style="background:#6f42c1;
                                                        color:white;
                                                        padding:5px 10px;
                                                        border-radius:5px;">

                                                        ENVIADO

                                                    </span>

                                                </c:when>

                                                <c:when test="${p.estadoPedido=='ENTREGADO'}">

                                                    <span class="estado-activo">

                                                        ENTREGADO

                                                    </span>

                                                </c:when>

                                                <c:otherwise>

                                                    <span class="estado-inactivo">

                                                        CANCELADO

                                                    </span>

                                                </c:otherwise>

                                            </c:choose>

                                        </td>

                                        <td>

                                            <a
                                                href="${pageContext.request.contextPath}/PedidoServlet?accion=ver&id=${p.idVenta}"
                                                class="btn-editar">

                                                <i class="fas fa-eye"></i>

                                            </a>

                                        </td>

                                    </tr>

                                </c:forEach>

                            </tbody>

                        </table>

                    </div>

                </div>

            </div>

        </main>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

        <script src="${pageContext.request.contextPath}/assets/js/admin.js"></script>

        <script src="${pageContext.request.contextPath}/assets/js/fullscreen.js"></script>

    </body>

</html>