<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>
<html>

<head>

    <meta charset="UTF-8">

    <title>Nueva Compra</title>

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
          href="${pageContext.request.contextPath}/assets/css/compra_form.css">

</head>

<body>

    <jsp:include page="../includes/nav.jsp"/>

    <main class="main-content">

        <jsp:include page="../includes/top.jsp">

            <jsp:param
                name="titulo"
                value="Nueva Compra"/>

            <jsp:param
                name="modulo"
                value="Compras"/>

        </jsp:include>

        <div class="content-section">

            <div class="content-card">

                <div class="card-header-custom">

                    <div>

                        <h5 class="card-title">

                            Nueva Compra

                        </h5>

                        <div class="card-subtitle">

                            Registro de compras a proveedores

                        </div>

                    </div>

                </div>

                <div class="form-container">

                    <form
                        action="${pageContext.request.contextPath}/CompraServlet"
                        method="post">

                        <input
                            type="hidden"
                            name="accion"
                            value="registrar">

                <%--<form
                    action="${pageContext.request.contextPath}/CompraServlet"
                    method="post">

                    <input
                        type="hidden"
                        name="accion"
                        value="registrar">--%>

                    <!-- DATOS COMPRA -->

                    <div class="form-section">

                        <h3>
                            Datos de la Compra
                        </h3>

                        <div class="form-row">

                            <div class="form-group">

                                <label>
                                    Proveedor
                                </label>

                                <select
                                    name="idProveedor"
                                    required>

                                    <option value="">
                                        Seleccione
                                    </option>

                                    <c:forEach
                                        items="${listaProveedores}"
                                        var="p">

                                        <option
                                            value="${p.idProveedor}">

                                            ${p.razonSocial}

                                        </option>

                                    </c:forEach>

                                </select>


                            </div>

                            <div class="form-group">

                                <label>
                                    Tipo Comprobante
                                </label>

                                <select
                                    name="tipoComprobante"
                                    required>

                                    <option value="FACTURA">
                                        FACTURA
                                    </option>

                                    <option value="BOLETA">
                                        BOLETA
                                    </option>

                                    <option value="GUIA">
                                        GUÍA
                                    </option>

                                </select>

                            </div>

                            <div class="form-group">

                                <label>
                                    N° Comprobante
                                </label>

                                <input
                                    type="text"
                                    name="numeroComprobante"
                                    required>

                            </div>

                        </div>

                    </div>

                    <!-- DETALLE -->

                    <div class="form-section">

                        <h3>
                            Agregar Productos
                        </h3>

                        <div class="form-row">

                            <div class="form-group variante-group">

                                <label>
                                    Variante
                                </label>

                                <select
                                    id="variante">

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
                                            (Stock: ${v.stock})

                                        </option>

                                    </c:forEach>

                                </select>



                            </div>

                            <div class="form-group">

                                <label>
                                    Cantidad
                                </label>

                                <input
                                    type="number"
                                    id="cantidad"
                                    min="1">

                            </div>

                            <div class="form-group">

                                <label>
                                    Precio Compra
                                </label>

                                <input
                                    type="number"
                                    id="precio"
                                    min="0"
                                    step="0.01">

                            </div>

                            <div class="form-group btn-group">

                                <button
                                    type="button"
                                    id="btnAgregar"
                                    class="action-btn">

                                    <i class="fas fa-plus"></i>

                                    Agregar

                                </button>

                            </div>

                        </div>

                    </div>

                    <!-- TABLA DETALLE -->

                    <table
                        id="tablaDetalle">

                        <thead>

                            <tr>

                                <th>Producto</th>

                                <th>Cantidad</th>

                                <th>Precio</th>

                                <th>Subtotal</th>

                                <th>Acciones</th>

                            </tr>

                        </thead>

                        <tbody>

                        </tbody>

                    </table>

                    <!-- TOTALES -->

                    <div class="totales-container">

                        <div class="total-box">

                            <label>
                                Subtotal
                            </label>

                            <input
                                type="text"
                                id="subtotal"
                                readonly>

                        </div>

                        <div class="total-box">

                            <label>
                                IGV (18%)
                            </label>

                            <input
                                type="text"
                                id="igv"
                                readonly>

                        </div>

                        <div class="total-box">

                            <label>
                                Total
                            </label>

                            <input
                                type="text"
                                id="total"
                                name="total"
                                readonly>

                        </div>

                    </div>

                    <div class="form-buttons">

                        <button
                            type="submit"
                            class="action-btn">

                            <i class="fas fa-save"></i>

                            Guardar Compra

                        </button>

                        <a
                            href="${pageContext.request.contextPath}/CompraServlet?accion=listar"
                            class="btn-cancelar">

                            Cancelar

                        </a>

                    </div>

                    <div id="detalleInputs"></div>

                <%--</form>

            </div>

        </div>
                            
 </div>
        </main>
        <script
            src="${pageContext.request.contextPath}/assets/js/compras.js">
        </script>

    </body>

</html>--%>
                                    </form>

                </div>

            </div>

        </div>

    </main>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

    <script src="${pageContext.request.contextPath}/assets/js/admin.js"></script>
        <script src="${pageContext.request.contextPath}/assets/js/fullscreen.js"></script>

    <script src="${pageContext.request.contextPath}/assets/js/compras.js"></script>

</body>

</html>
