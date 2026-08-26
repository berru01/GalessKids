<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>
<html>
    <head>

        <meta http-equiv="Content-Type"
              content="text/html; charset=UTF-8">

        <title>Detalle de Venta</title>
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

        <!-- Vista -->

        <!-- Estilos propios -->
        
        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/venta_ver_1.css">


    </head>

    <body>

    <body>

        <jsp:include page="../includes/nav.jsp"/>

        <main class="main-content">


              <jsp:include page="../includes/top.jsp">

            <jsp:param
                name="titulo"
                value="Detalle de Venta"/>

            <jsp:param
                name="modulo"
                value="Ventas"/>

        </jsp:include>
            <div class="content-section">
                <div class="content-card">

                    <div class="card-header-custom">

                        <div>

                            <h5 class="card-title">Detalle de Venta</h5>

                            <div class="card-subtitle">
                                Información completa de la venta
                            </div>
                        </div>
                    </div>

                   <div class="form-container">

                <h2>Datos Generales</h2>
                
                <div class="table-responsive">

                <table>

                    <tr>

                        <th>ID Venta</th>

                        <td>
                            ${venta.idVenta}
                        </td>

                    </tr>

                    <tr>

                        <th>Fecha</th>

                        <td>
                            ${venta.fechaVenta}
                        </td>

                    </tr>

                    <tr>

                        <th>Cliente</th>

                        <td>

                            ${venta.cliente.nombres}
                            ${venta.cliente.apellidos}

                        </td>

                    </tr>

                    <tr>

                        <th>Usuario</th>

                        <td>

                            ${venta.usuario.nombres}
                            ${venta.usuario.apellidos}

                        </td>

                    </tr>

                    <tr>

                        <th>Método Pago</th>

                        <td>

                            ${venta.metodoPago.nombre}

                        </td>

                    </tr>

                    <tr>

                        <th>Comprobante</th>

                        <td>

                            ${venta.tipoComprobante}


                            ${venta.numeroComprobante}

                        </td>

                    </tr>

                    <tr>

                        <th>Estado</th>

                        <td>

                            <c:choose>

                                <c:when test="${venta.estado=='PAGADA'}">

                                    <span class="estado-activo">

                                        PAGADA

                                    </span>

                                </c:when>

                                <c:when test="${venta.estado=='PENDIENTE'}">

                                    <span
                                        style="
                                        background:#ffc107;
                                        color:#000;
                                        padding:5px 10px;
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

                    </tr>

                </table>
                </div>

                <br>

                <h2>Detalle de Productos</h2>

                <table>

                    <thead>

                        <tr>

                            <th>Producto</th>

                            <th>Cantidad</th>

                            <th>Precio</th>

                            <th>Subtotal</th>

                        </tr>

                    </thead>

                    <tbody>

                        <c:forEach
                            items="${venta.detalles}"
                            var="d">

                            <tr>

                                <td>

                                    ${d.producto}

                          

                                    ${d.talla}

                    

                                    ${d.color}

                                </td>

                                <td>

                                    ${d.cantidad}

                                </td>

                                <td>

                                    S/. ${d.precio}

                                </td>

                                <td>

                                    S/. ${d.subtotal}

                                </td>

                            </tr>

                        </c:forEach>

                    </tbody>

                </table>

                <br>

                <%--<div style="
                     width:350px;
                     margin-left:auto;">--%>
                    <div class="resumen-venta">

                    <table>

                        <tr>

                            <th>Subtotal</th>

                            <td>

                                S/. ${venta.subtotal}

                            </td>

                        </tr>

                        <tr>

                            <th>IGV</th>

                            <td>

                                S/. ${venta.igv}

                            </td>

                        </tr>

                        <tr>

                            <th>Descuento</th>

                            <td>

                                S/. ${venta.descuento}

                            </td>

                        </tr>

                        <tr>

                            <th>Total</th>

                            <td>

                                <strong>

                                    S/. ${venta.total}

                                </strong>

                            </td>

                        </tr>

                    </table>

                </div>

                <br>

                <%--<div style="
                     display:flex;
                     gap:10px;">--%>
                    <div class="acciones">

                    <a
                        href="${pageContext.request.contextPath}/VentaServlet"
                        class="action-btn">

                        <i class="fas fa-arrow-left"></i>

                        Volver

                    </a>

                    <a
                        href="${pageContext.request.contextPath}/VentaServlet?accion=pdf&id=${venta.idVenta}"
                        class="btn-pdf">

                        <i class="fas fa-file-pdf"></i>

                        PDF

                    </a>

                </div>
                         </div>

                        
                        
                        
                        



                </div>

            </div>
        </main>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

    <script src="${pageContext.request.contextPath}/assets/js/admin.js"></script>
    <script src="${pageContext.request.contextPath}/assets/js/fullscreen.js"></script>

    </body>

</html>