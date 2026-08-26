<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core"%>
<%@taglib prefix="fmt" uri="jakarta.tags.fmt"%>

<!DOCTYPE html>

<html>

    <head>

        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <!--  PARA ADAPTAR A CUALQUIER DISPOSITIVO-->
        <meta name="viewport" content="width=device-width, initial-scale=1.0">

        <title>Compra realizada</title>

        <jsp:include page="../includes/header.jsp"/>

        <style>

            @media print{

                body{

                    background:white !important;

                }

                .no-print{

                    display:none !important;

                }

                nav,
                footer,
                .navbar,
                .sidebar,
                .topbar{

                    display:none !important;

                }

                .card{

                    border:none !important;

                    box-shadow:none !important;

                }

            }

        </style>

    </head>

    <body class="bg-light">

        <jsp:include page="../includes/topbar.jsp"/>
        <jsp:include page="../includes/navbar.jsp"/>

        <div class="container py-5">

            <div class="row justify-content-center">

                <div class="col-lg-8">

                    <div class="card shadow border-0 rounded-4">

                        <div class="card-body p-5">

                            <div class="text-center mb-4">

                                <i class="bi bi-check-circle-fill text-success"
                                   style="font-size:70px"></i>

                                <h2 class="fw-bold mt-3">

                                    ¡Compra realizada con éxito!

                                </h2>

                                <p class="text-muted">

                                    Gracias por comprar en
                                    <strong>Galess Kids</strong>

                                </p>

                            </div>

                            <hr>

                            <div class="row mb-4">

                                <div class="col-md-6">

                                    <strong>N° Pedido</strong>

                                    <br>

                                    ${ultimaVenta.numeroComprobante}

                                </div>

                                <div class="col-md-6 text-md-end">

                                    <strong>Fecha</strong>

                                    <br>

                                    <fmt:formatDate
                                        value="${ultimaVenta.fechaVenta}"
                                        pattern="dd/MM/yyyy HH:mm"/>

                                </div>

                            </div>

                            <div class="row mb-4">

                                <div class="col-md-6">

                                    <strong>Cliente</strong>

                                    <br>

                                    ${ultimaVenta.cliente.nombres}
                                    ${ultimaVenta.cliente.apellidos}

                                </div>

                                <div class="col-md-6">

                                    <strong>Correo</strong>

                                    <br>

                                    ${ultimaVenta.cliente.email}

                                </div>

                            </div>

                            <div class="mb-4">

                                <strong>Método de pago</strong>

                                <br>

                                ${ultimaVenta.metodoPago.nombre}

                            </div>

                            <hr>

                            <h5 class="fw-bold mb-3">

                                Resumen del pedido

                            </h5>

                            <c:forEach
                                var="d"
                                items="${ultimaVenta.detalles}">

                                <div class="d-flex justify-content-between mb-2">

                                    <div>

                                        <strong>

                                            ${d.producto}

                                        </strong>

                                        <br>

                                        <small>

                                            ${d.cantidad}
                                            x
                                            S/

                                            <fmt:formatNumber
                                                value="${d.precio}"
                                                minFractionDigits="2"/>

                                        </small>

                                    </div>

                                    <strong>

                                        S/

                                        <fmt:formatNumber
                                            value="${d.subtotal}"
                                            minFractionDigits="2"/>

                                    </strong>

                                </div>

                            </c:forEach>

                            <hr>

                            <div class="d-flex justify-content-between">

                                <span>Subtotal</span>

                                <strong>

                                    S/

                                    <fmt:formatNumber
                                        value="${ultimaVenta.subtotal}"
                                        minFractionDigits="2"/>

                                </strong>

                            </div>

                            <div class="d-flex justify-content-between">

                                <span>Descuento</span>

                                <strong class="text-success">

                                    - S/

                                    <fmt:formatNumber
                                        value="${ultimaVenta.descuento}"
                                        minFractionDigits="2"/>

                                </strong>

                            </div>

                            <div class="d-flex justify-content-between">

                                <span>IGV</span>

                                <strong>

                                    S/

                                    <fmt:formatNumber
                                        value="${ultimaVenta.igv}"
                                        minFractionDigits="2"/>

                                </strong>

                            </div>

                            <hr>

                            <div class="d-flex justify-content-between">

                                <h4>Total</h4>

                                <h4 class="text-primary">

                                    S/

                                    <fmt:formatNumber
                                        value="${ultimaVenta.total}"
                                        minFractionDigits="2"/>

                                </h4>

                            </div>

                            <%-- <div class="d-grid gap-2 mt-5">

                                <a
                                    href="${pageContext.request.contextPath}/InicioServlet"
                                    class="btn btn-warning btn-lg">

                                    Seguir comprando

                                </a>

                            </div>--%>



                            <%-- <div class="text-center mt-4 no-print">

                                <button
                                    class="btn btn-primary btn-lg me-3"
                                    onclick="window.print()">

                                    <i class="bi bi-printer-fill"></i>

                                    Imprimir comprobante

                                </button>

                                <a
                                    href="${pageContext.request.contextPath}/ProductoServlet"
                                    class="btn btn-warning btn-lg">

                                    <i class="bi bi-cart-fill"></i>

                                    Seguir comprando

                                </a>

                            </div>--%>
                            <div class="text-center mt-4 no-print">

                                <button
                                    class="btn btn-primary btn-lg me-2"
                                    onclick="window.print()">

                                    <i class="bi bi-printer-fill"></i>
                                    Imprimir comprobante

                                </button>

                                <a
                                    href="${pageContext.request.contextPath}/ComprobantePDFServlet"
                                    class="btn btn-danger btn-lg me-2">

                                    <i class="bi bi-file-earmark-pdf-fill"></i>
                                    Descargar PDF

                                </a>
                                <%--<a href="${pageContext.request.contextPath}/ComprobantePDFServlet"
                                   class="btn btn-danger">

                                    <i class="bi bi-file-earmark-pdf-fill"></i>

                                    Descargar PDF

                                </a>--%>

                                <a
                                    href="${pageContext.request.contextPath}/InicioServlet"
                                    class="btn btn-warning btn-lg">

                                    <i class="bi bi-bag-fill"></i>
                                    Seguir comprando

                                </a>

                            </div>

                        </div>

                    </div>

                </div>

            </div>

        </div>

        <jsp:include page="../includes/footer.jsp"/>

    </body>

</html>