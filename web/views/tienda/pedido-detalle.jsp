<%-- 
    Document   : pedido-detalle
    Created on : 12 jul. 2026, 11:16:06 p. m.
    Author     : joebe


<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>Hello World!</h1>
    </body>
</html>--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core"%>
<%@taglib prefix="fmt" uri="jakarta.tags.fmt"%>

<!DOCTYPE html>

<html>

    <head>

        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <!--  PARA ADAPTAR A CUALQUIER DISPOSITIVO-->
        <meta name="viewport" content="width=device-width, initial-scale=1.0">

        <title>
            Detalle del Pedido
        </title>

        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
              rel="stylesheet">

        <link rel="stylesheet"
              href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">

        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/pedido_detalle.css">
        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/pdf.css">

    </head>

    <body>

        <jsp:include page="../includes/header.jsp"/>

        <jsp:include page="../includes/topbar.jsp"/>

        <jsp:include page="../includes/navbar.jsp"/>

        <main class="container py-5">

            <div class="pedido-header">

                <div>

                    <a
                        href="${pageContext.request.contextPath}/MiCuentaServlet?accion=pedidos"
                        class="btn btn-outline-secondary mb-3">

                        <i class="bi bi-arrow-left"></i>

                        Volver a Mis pedidos

                    </a>

                    <h2>

                        Pedido

                        ${pedido.numeroComprobante}

                    </h2>

                    <p class="text-muted">

                        Realizado el

                        <fmt:formatDate
                            value="${pedido.fechaVenta}"
                            pattern="dd/MM/yyyy HH:mm"/>

                    </p>

                </div>

                <div>

                    <c:choose>

                        <c:when test="${pedido.estadoPedido=='PENDIENTE'}">

                            <span class="badge estado pendiente">

                                PENDIENTE

                            </span>

                        </c:when>

                        <c:when test="${pedido.estadoPedido=='CONFIRMADO'}">

                            <span class="badge estado confirmado">

                                CONFIRMADO

                            </span>

                        </c:when>

                        <c:when test="${pedido.estadoPedido=='PREPARANDO'}">

                            <span class="badge estado preparando">

                                EN PREPARACIÓN

                            </span>

                        </c:when>

                        <c:when test="${pedido.estadoPedido=='ENVIADO'}">

                            <span class="badge estado enviado">

                                ENVIADO

                            </span>

                        </c:when>

                        <c:when test="${pedido.estadoPedido=='ENTREGADO'}">

                            <span class="badge estado entregado">

                                ENTREGADO

                            </span>

                        </c:when>

                        <c:otherwise>

                            <span class="badge estado cancelado">

                                CANCELADO

                            </span>

                        </c:otherwise>

                    </c:choose>

                </div>

            </div>


            <!-- ===================================== -->
            <!-- SEGUIMIENTO DEL PEDIDO -->
            <!-- ===================================== -->

            <div class="timeline-card">

                <h4>

                    <i class="bi bi-truck"></i>

                    Seguimiento del pedido

                </h4>

                <div class="timeline">

                    <!-- RECIBIDO -->

                    <div class="step active">

                        <div class="circle">

                            <i class="bi bi-check-lg"></i>

                        </div>

                        <span>Recibido</span>

                    </div>

                    <div class="line active"></div>

                    <!-- CONFIRMADO -->

                    <div class="step
                         ${pedido.estadoPedido=='CONFIRMADO'
                           || pedido.estadoPedido=='PREPARANDO'
                           || pedido.estadoPedido=='ENVIADO'
                           || pedido.estadoPedido=='ENTREGADO'
                           ? 'active':''}">

                        <div class="circle">

                            <i class="bi bi-check-lg"></i>

                        </div>

                        <span>Confirmado</span>

                    </div>

                    <div class="line
                         ${pedido.estadoPedido=='CONFIRMADO'
                           || pedido.estadoPedido=='PREPARANDO'
                           || pedido.estadoPedido=='ENVIADO'
                           || pedido.estadoPedido=='ENTREGADO'
                           ? 'active':''}"></div>

                    <!-- PREPARANDO -->

                    <div class="step
                         ${pedido.estadoPedido=='PREPARANDO'
                           || pedido.estadoPedido=='ENVIADO'
                           || pedido.estadoPedido=='ENTREGADO'
                           ? 'active':''}">

                        <div class="circle">

                            <i class="bi bi-box-seam"></i>

                        </div>

                        <span>Preparando</span>

                    </div>

                    <div class="line
                         ${pedido.estadoPedido=='PREPARANDO'
                           || pedido.estadoPedido=='ENVIADO'
                           || pedido.estadoPedido=='ENTREGADO'
                           ? 'active':''}"></div>

                    <!-- ENVIADO -->

                    <div class="step
                         ${pedido.estadoPedido=='ENVIADO'
                           || pedido.estadoPedido=='ENTREGADO'
                           ? 'active':''}">

                        <div class="circle">

                            <i class="bi bi-truck"></i>

                        </div>

                        <span>Enviado</span>

                    </div>

                    <div class="line
                         ${pedido.estadoPedido=='ENVIADO'
                           || pedido.estadoPedido=='ENTREGADO'
                           ? 'active':''}"></div>

                    <!-- ENTREGADO -->

                    <div class="step
                         ${pedido.estadoPedido=='ENTREGADO'
                           ? 'active':''}">

                        <div class="circle">

                            <i class="bi bi-house-check"></i>

                        </div>

                        <span>Entregado</span>

                    </div>

                </div>

            </div>



            <c:if test="${pedido.estadoPedido=='CANCELADO'}">

                <div class="alert alert-danger mt-4">

                    <i class="bi bi-x-circle-fill"></i>

                    Este pedido fue cancelado.

                </div>

            </c:if>

            <!-- ===================================== -->
            <!-- INFORMACIÓN -->
            <!-- ===================================== -->

            <div class="row mt-5">

                <!-- CLIENTE -->

                <div class="col-lg-6 mb-4">

                    <div class="info-card">

                        <h5>

                            <i class="bi bi-person-circle"></i>

                            Datos del cliente

                        </h5>

                        <div class="info-item">

                            <span>Nombre</span>

                            <strong>

                                ${pedido.cliente.nombres}
                                ${pedido.cliente.apellidos}

                            </strong>

                        </div>

                        <div class="info-item">

                            <span>Correo</span>

                            <strong>

                                ${pedido.cliente.email}

                            </strong>

                        </div>

                        <div class="info-item">

                            <span>Teléfono</span>

                            <strong>

                                ${pedido.cliente.telefono}

                            </strong>

                        </div>

                        <div class="info-item">

                            <span>Dirección</span>

                            <strong>

                                ${pedido.cliente.direccion}

                            </strong>

                        </div>

                    </div>

                </div>

                <!-- PEDIDO -->

                <div class="col-lg-6 mb-4">

                    <div class="info-card">

                        <h5>

                            <i class="bi bi-receipt"></i>

                            Información del pedido

                        </h5>

                        <div class="info-item">

                            <span>Comprobante</span>

                            <strong>

                                ${pedido.numeroComprobante}

                            </strong>

                        </div>

                        <div class="info-item">

                            <span>Fecha</span>

                            <strong>

                                <fmt:formatDate
                                    value="${pedido.fechaVenta}"
                                    pattern="dd/MM/yyyy HH:mm"/>

                            </strong>

                        </div>

                        <div class="info-item">

                            <span>Método de pago</span>

                            <strong>

                                ${pedido.metodoPago.nombre}

                            </strong>

                        </div>

                        <div class="info-item">

                            <span>Estado</span>

                            <strong>

                                ${pedido.estadoPedido}

                            </strong>

                        </div>

                    </div>

                </div>

            </div>

            <!-- ===================================== -->
            <!-- PRODUCTOS -->
            <!-- ===================================== -->

            <div class="productos-card mt-4">

                <h4>

                    <i class="bi bi-bag-check-fill"></i>

                    Productos del pedido

                </h4>

                <c:forEach
                    var="d"
                    items="${pedido.detalles}">

                    <div class="producto-item">

                        <div class="producto-imagen">

                            <%--<img
                                src="${pageContext.request.contextPath}/assets/img/productos/${d.imagenPrincipal}"
                                alt="${d.producto}">--%>
                            <img
                                src="${pageContext.request.contextPath}/assets/img/${d.imagenPrincipal}"
                                alt="${d.producto}">
                            <%--<img
                                    id="imagenPrincipal"
                                    src="${pageContext.request.contextPath}/assets/img/${producto.imagenPrincipal}"
                                    class="img-fluid rounded shadow w-100"
                                    alt="${producto.nombre}">--%>


                        </div>

                        <div class="producto-info">

                            <h5>

                                ${d.producto}

                            </h5>

                            <p>

                                <strong>Talla:</strong>

                                ${d.talla}

                            </p>

                            <p>

                                <strong>Color:</strong>

                                ${d.color}

                            </p>

                        </div>

                        <div class="producto-cantidad">

                            <span>Cantidad</span>

                            <strong>

                                ${d.cantidad}

                            </strong>

                        </div>

                        <div class="producto-precio">

                            <span>Precio</span>

                            <strong>

                                S/
                                <fmt:formatNumber
                                    value="${d.precio}"
                                    minFractionDigits="2"/>

                            </strong>

                        </div>

                        <div class="producto-subtotal">

                            <span>Subtotal</span>

                            <strong>

                                S/
                                <fmt:formatNumber
                                    value="${d.subtotal}"
                                    minFractionDigits="2"/>

                            </strong>

                        </div>

                    </div>

                </c:forEach>

            </div>
            <div class="pedido-resumen">

                <h4>

                    <i class="bi bi-receipt"></i>

                    Resumen del pedido

                </h4>

                <table>

                    <tr>

                        <td>Subtotal</td>

                        <td>

                            S/. ${pedido.subtotal}

                        </td>

                    </tr>

                    <tr>

                        <td>IGV</td>

                        <td>

                            S/. ${pedido.igv}

                        </td>

                    </tr>

                    <tr>

                        <td>Descuento</td>

                        <td>

                            S/. ${pedido.descuento}

                        </td>

                    </tr>

                    <tr class="total">

                        <td>Total</td>

                        <td>

                            S/. ${pedido.total}

                        </td>

                    </tr>

                </table>

            </div>


            <div class="acciones-pedido">

                <%--<a
                    href="${pageContext.request.contextPath}/MiPedidoServlet?accion=pdf&id=${pedido.idVenta}"
                    class="btn-pdf">

        <i class="bi bi-file-earmark-pdf-fill"></i>

        Descargar comprobante

    </a>--%>
                <a
                    href="${pageContext.request.contextPath}/MiCuentaServlet?accion=pdf&id=${pedido.idVenta}"
                    class="btn-pdf">

                    <i class="bi bi-file-earmark-pdf"></i>

                    Descargar PDF

                </a>

                <a
                    href="${pageContext.request.contextPath}/MiCuentaServlet?accion=pedidos"
                    class="btn-volver">

                    <i class="bi bi-arrow-left"></i>

                    Volver a Mis pedidos

                </a>

            </div>
        </main>

        <!--  FOOTER PRINCIPAL -->            
        <jsp:include page="../includes/footer.jsp"/>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    </body>
</html>