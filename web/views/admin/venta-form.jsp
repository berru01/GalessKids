<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>
<html>
    <head>

        <meta http-equiv="Content-Type"
              content="text/html; charset=UTF-8">

        <title>Nueva Venta</title>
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

        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/venta_form.css">

    </head>

    <body>

       <jsp:include page="../includes/nav.jsp"/>

    <main class="main-content">

        <jsp:include page="../includes/top.jsp">

            <jsp:param
                name="titulo"
                value="Nueva Venta"/>

            <jsp:param
                name="modulo"
                value="Ventas"/>

        </jsp:include>

        <div class="content-section">

            <div class="content-card">

                <div class="card-header-custom">

                    <div>

                        <h5 class="card-title">

                            Nueva Venta

                        </h5>

                        <div class="card-subtitle">

                            Registro de ventas de productos

                        </div>

                    </div>

                </div>

                <div class="form-container">
            

                <form
                    action="${pageContext.request.contextPath}/VentaServlet"
                    method="post">

                    <input
                        type="hidden"
                        name="accion"
                        value="registrar">

                    <!-- DATOS VENTA -->

                    <h3>Datos de la Venta</h3>

                    <div class="form-grid">

                        <div class="form-group">

                            <label>Cliente</label>

                            <select
                                name="idCliente"
                                required>

                                <option value="">
                                    Seleccione
                                </option>

                                <c:forEach
                                    items="${listaClientes}"
                                    var="c">

                                    <option
                                        value="${c.idCliente}">

                                        ${c.nombres}
                                        ${c.apellidos}

                                    </option>

                                </c:forEach>

                            </select>

                        </div>

                        <div class="form-group">

                            <label>Método Pago</label>

                            <select
                                name="idPago"
                                required>

                                <option value="">
                                    Seleccione
                                </option>

                                <c:forEach
                                    items="${listaMetodosPago}"
                                    var="m">

                                    <option
                                        value="${m.idPago}">

                                        ${m.nombre}

                                    </option>

                                </c:forEach>

                            </select>

                        </div>
                        
                        <%-- NUEVO--%>
                        <div class="form-group">

                            <label>Cupón</label>

                            <select
                                name="idCupon">

                                <option value="">

                                    Sin cupón

                                </option>

                                <c:forEach
                                    items="${listaCupones}"
                                    var="c">

                                    <option
                                        value="${c.idCupon}">

                                        ${c.codigo}

                                    </option>
                
                                </c:forEach>

                            </select>

                        </div>


                    </div>

                    <div class="form-grid">

                        <div class="form-group">

                            <label>Tipo Comprobante</label>

                            <select
                                name="tipoComprobante"
                                required>

                                <option value="BOLETA">
                                    BOLETA
                                </option>

                                <option value="FACTURA">
                                    FACTURA
                                </option>

                                <option value="NOTA_VENTA">
                                    NOTA DE VENTA
                                </option>

                            </select>

                        </div>

                        <div class="form-group">

                            <label>Serie</label>

                            <input
                                type="text"
                                name="serie">

                        </div>

                        <div class="form-group">

                            <label>Correlativo</label>

                            <input
                                type="text"
                                name="correlativo">

                        </div>

                        <div class="form-group">

                            <label>N° Comprobante</label>

                            <input
                                type="text"
                                name="numeroComprobante"
                                required>

                        </div>

                    </div>

                    <hr>

                    <!-- DETALLE -->

                    <h3>Detalle de Venta</h3>

                    <div class="form-grid">

                        <div class="form-group">

                            <label>Producto</label>

                            <select id="variante">

                                <option value="">
                                    Seleccione
                                </option>

                                <c:forEach
                                    items="${listaVariantes}"
                                    var="v">

                                    <option
                                        value="${v.idVariante}">

                                        ${v.producto.nombre}
                                    
                                        ${v.talla.nombre}
                                        
                                        ${v.color.nombre}

                                    </option>

                                </c:forEach>

                            </select>

                        </div>

                        <div class="form-group">

                            <label>Cantidad</label>

                            <input
                                type="number"
                                id="cantidad"
                                min="1">

                        </div>

                        <div class="form-group">

                            <label>Precio Venta</label>

                            <input
                                type="number"
                                id="precio"
                                min="0"
                                step="0.01">

                        </div>

                        <div class="form-group">

                            <label>&nbsp;</label>

                            <button
                                type="button"
                                id="btnAgregar"
                                class="action-btn">

                                <i class="fas fa-plus"></i>

                                Agregar

                            </button>

                        </div>

                    </div>

                    <!-- TABLA DETALLE -->

                    <table id="tablaDetalle">

                        <thead>

                            <tr>

                                <th>Producto</th>

                                <th>Cantidad</th>

                                <th>Precio</th>

                                <th>Subtotal</th>

                                <th>Acción</th>

                            </tr>

                        </thead>

                        <tbody>

                        </tbody>

                    </table>

                    <br>

                    <!-- TOTALES -->

                    <div class="form-grid">

                        <div class="form-group">

                            <label>Subtotal</label>

                            <input
                                type="text"
                                id="subtotal"
                                name="subtotal"
                                readonly>

                        </div>

                        <div class="form-group">

                            <label>IGV</label>

                            <input
                                type="text"
                                id="igv"
                                name="igv"
                                readonly>

                        </div>

                        <div class="form-group">

                            <label>Descuento</label>

                            <input
                                type="number"
                                id="descuento"
                                name="descuento"
                                value="0"
                                step="0.01">

                        </div>

                        <div class="form-group">

                            <label>Total</label>

                            <input
                                type="text"
                                id="total"
                                name="total"
                                readonly>

                        </div>

                    </div>

                    <br>

                    <div style="
                         display:flex;
                         gap:10px;">

                        <button
                            type="submit"
                            class="action-btn">

                            <i class="fas fa-save"></i>

                            Registrar Venta

                        </button>

                        <a
                            href="${pageContext.request.contextPath}/VentaServlet"
                            class="btn-cancelar">

                            Cancelar

                        </a>

                    </div>

                </form>

                        </div>

            </div>

        </div>

    </main>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

    <script src="${pageContext.request.contextPath}/assets/js/admin.js"></script>

    <script src="${pageContext.request.contextPath}/assets/js/ventas.js"></script>

</body>

</html>
