<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Detalle Compra</title>

    <!-- Bootstrap -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
          rel="stylesheet">

    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css">

    <!-- Layout -->
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/nav.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/topbar.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/dashboard1.css">

    <!-- Vista -->
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/compra_ver_1.css">

  
    </head>
    <body>
   
    <jsp:include page="../includes/nav.jsp"/>

    <main class="main-content">

        <jsp:include page="../includes/top.jsp">

            <jsp:param
                name="titulo"
                value="Detalle de Compra"/>

            <jsp:param
                name="modulo"
                value="Compras"/>

        </jsp:include>

        <div class="content-section">

            <div class="content-card">

                <div class="card-header-custom">

                    <div>

                        <h5 class="card-title">

                            Detalle de Compra

                        </h5>

                        <div class="card-subtitle">

                            Información completa de la compra

                        </div>

                    </div>

                </div>

                <div class="form-container">
                    
                    
        

            
            

            <div class="detalle-compra">

                <div class="info-grid">

                    <div>

                        <strong>ID Compra:</strong>

                        ${compra.idCompra}

                    </div>

                    <div>

                        <strong>Proveedor:</strong>

                        ${compra.idProveedor}

                    </div>

                    <div>

                        <strong>Usuario:</strong>

                        ${compra.idUsuario}

                    </div>

                    <div>

                        <strong>Fecha:</strong>

                        ${compra.fechaCompra}

                    </div>

                    <div>

                        <strong>Comprobante:</strong>

                        ${compra.tipoComprobante}

                    </div>

                    <div>

                        <strong>Número:</strong>

                        ${compra.numeroComprobante}

                    </div>

                    <div>

                        <strong>Estado:</strong>

                        <c:choose>

                            <c:when test="${compra.estado}">

                                <span class="estado-activo">
                                    Activa
                                </span>

                            </c:when>

                            <c:otherwise>

                                <span class="estado-inactivo">
                                    Anulada
                                </span>

                            </c:otherwise>

                        </c:choose>

                    </div>

                </div>

            </div>

            <hr style="margin:25px 0;">

            <h3>
                Productos Comprados
            </h3>

            <table>

                <thead>

                    <tr>

                        <th>ID Detalle</th>

                        <th>ID Variante</th>

                        <th>Cantidad</th>

                        <th>Precio</th>

                        <th>Subtotal</th>

                    </tr>

                </thead>

                <tbody>

                    <c:forEach
                        items="${compra.detalles}"
                        var="d">

                        <tr>

                            <td>

                                ${d.idDetalleCompra}

                            </td>

                            <td>

                                ${d.idVariante}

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

            <div class="totales-ver">

                <div>

                    <strong>Subtotal:</strong>

                    S/. ${compra.subtotal}

                </div>

                <div>

                    <strong>IGV:</strong>

                    S/. ${compra.igv}

                </div>

                <div>

                    <strong>Total:</strong>

                    S/. ${compra.total}

                </div>

            </div>

            <c:if test="${!compra.estado}">

                <div class="anulacion-box">

                    <h3>
                        Información de Anulación
                    </h3>

                    <p>

                        <strong>Fecha:</strong>

                        ${compra.fechaAnulacion}

                    </p>

                    <p>

                        <strong>Motivo:</strong>

                        ${compra.motivoAnulacion}

                    </p>

                </div>

            </c:if>

            <div class="form-buttons">

                <a
                    href="${pageContext.request.contextPath}/CompraServlet?accion=listar"
                    class="btn-cancelar">

                    Volver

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