<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Nuevo Movimiento</title>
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
              href="${pageContext.request.contextPath}/assets/css/movimiento_form.css">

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
                        <div>

                            <h5 class="card-title">Registrar Movimiento</h5>

                            <div class="card-subtitle">Entrada, salida o ajuste de stock</div>

                        </div>
                    </div>

                    <div class="form-container">

                        <form
                            action="${pageContext.request.contextPath}/MovimientoInventarioServlet"
                            method="post">

                            <input
                                type="hidden"
                                name="accion"
                                value="registrar">

                            <!-- VARIANTE -->

                            <div class="form-group">

                                <label>Producto Variante</label>

                                <select
                                    name="idVariante"
                                    required>

                                    <option value="">
                                        Seleccione
                                    </option>

                                    <c:forEach
                                        items="${listaVariantes}"
                                        var="v">

                                        <option
                                            value="${v.idVariante}">

                                            ${v.producto.nombre}
                                            -
                                            ${v.talla.nombre}
                                            -
                                            ${v.color.nombre}

                                        </option>

                                    </c:forEach>

                                </select>

                            </div>

                            <!-- TIPO -->

                            <div class="form-group">

                                <label>Tipo Movimiento</label>

                                <select
                                    name="tipoMovimiento"
                                    required>

                                    <option value="ENTRADA">
                                        ENTRADA
                                    </option>

                                    <option value="SALIDA">
                                        SALIDA
                                    </option>

                                    <option value="AJUSTE">
                                        AJUSTE
                                    </option>

                                </select>

                            </div>

                            <!-- CANTIDAD -->

                            <div class="form-group">

                                <label>Cantidad</label>

                                <input
                                    type="number"
                                    min="1"
                                    name="cantidad"
                                    required>

                            </div>

                            <!-- OBSERVACION -->

                            <div class="form-group">

                                <label>Observación</label>

                                <textarea
                                    name="observacion"
                                    rows="4"></textarea>

                            </div>
                            <div class="form-buttons">

                                <button
                                    type="submit"
                                    class="action-btn">

                                    Guardar Movimiento

                                </button>

                                <a
                                    href="${pageContext.request.contextPath}/MovimientoInventarioServlet?accion=listar"
                                    class="action-btn">

                                    Regresar

                                </a>
                            </div>
                        </form>

                    </div>

                </div>
            </div>
        </main>
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

        <script src="${pageContext.request.contextPath}/assets/js/admin.js"></script>
        <script src="${pageContext.request.contextPath}/assets/js/fullscreen.js"></script>
    </body>
</html>
