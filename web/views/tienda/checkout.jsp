<%--<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core"%>
<%@taglib
    prefix="fmt"
    uri="jakarta.tags.fmt"%>

    <!DOCTYPE html>

    <html>

        <head>

            <meta charset="UTF-8">

            <title>Checkout</title>

        </head>

        <body>

            <jsp:include page="../includes/header.jsp"/>
            <jsp:include page="../includes/topbar.jsp"/>
            <jsp:include page="../includes/navbar.jsp"/>

            <div class="container py-5">

                <h2 class="fw-bold">

                    Confirmar compra

                </h2>

                <hr>

                <p>

                    Aquí mostraremos el resumen del pedido.

                </p>
                <div class="card shadow-sm border-0 rounded-4 mb-4">

                    <div class="card-body">

                        <h4 class="fw-bold mb-4">

                            Datos del cliente

                        </h4>

                        <div class="mb-3">

                            <label class="form-label">

                                Nombre

                            </label>

                            <input
                                type="text"
                                class="form-control"
                                readonly
                                value="${cliente.nombres} ${cliente.apellidos}">

                        </div>

                        <div class="mb-3">

                            <label class="form-label">

                                Correo

                            </label>

                            <input
                                type="text"
                                class="form-control"
                                readonly
                                value="${cliente.email}">
                        </div>

                    </div>

                </div>

                <div class="card shadow-sm border-0 rounded-4 mb-4">

                    <div class="card-body">

                        <h4 class="fw-bold mb-4">

                            Dirección de entrega

                        </h4>

                        <div class="mb-3">

                            <label class="form-label">

                                Dirección

                            </label>

                            <textarea
                                id="direccion"
                                class="form-control"
                                rows="3">${cliente.direccion}</textarea>

                        </div>

                        <div>

                            <label class="form-label">

                                Referencia

                            </label>

                            <input
                                id="referencia"
                                class="form-control"
                                placeholder="Ejemplo: Frente al parque">

                        </div>

                    </div>

                </div>

                <label class="form-label">
                    Método de pago
                </label>

                <select
                    class="form-select"
                    name="idPago"
                    required>

                    <option value="">
                        Seleccione...
                    </option>

                    <c:forEach
                        var="m"
                        items="${metodosPago}">

                        <c:if test="${m.estado}">

                            <option value="${m.idPago}">
                                ${m.nombre}
                            </option>

                        </c:if>

                    </c:forEach>

                </select>

                <c:forEach
                    var="item"
                    items="${carrito.items}">

                    <div class="d-flex justify-content-between mb-2">

                        <div>

                            <strong>

                                ${item.nombreProducto}

                            </strong>

                            <br>

                            <small>

                                ${item.cantidad} ×
                                S/
                                <fmt:formatNumber
                                    value="${item.precio}"
                                    minFractionDigits="2"/>

                            </small>

                        </div>

                        <strong>

                            S/
                            <fmt:formatNumber
                                value="${item.subtotal}"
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
                            value="${carrito.subtotal}"
                            minFractionDigits="2"/>

                    </strong>

                </div>

                <div class="d-flex justify-content-between">

                    <span>Descuento</span>

                    <strong class="text-success">

                        - S/
                        <fmt:formatNumber
                            value="${carrito.descuento}"
                            minFractionDigits="2"/>

                    </strong>

                </div>

                <hr>

                <div class="d-flex justify-content-between">

                    <h4>Total</h4>

                    <h4>

                        S/
                        <fmt:formatNumber
                            value="${carrito.total}"
                            minFractionDigits="2"/>

                    </h4>

                </div>

                <%--<form
                    action="${pageContext.request.contextPath}/VentaServlet"
                    method="post">

                    <button
                        class="btn btn-warning w-100 py-3 fw-bold">

                        Confirmar compra

                    </button>

                </form>-->
                    
                <form
                    action="${pageContext.request.contextPath}/CarritoServlet"
                    method="post">

                    <input
                        type="hidden"
                        name="accion"
                        value="confirmarCompra">

                    <button
                        class="btn btn-warning w-100 py-3 fw-bold">

                        Confirmar compra

                    </button>
                </form>

            </div>


            <jsp:include page="../includes/footer.jsp"/>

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

    <title>Checkout</title>

</head>

<body>

    <jsp:include page="../includes/header.jsp"/>
    <jsp:include page="../includes/topbar.jsp"/>
    <jsp:include page="../includes/navbar.jsp"/>

    <div class="container py-5">

        <h2 class="fw-bold mb-4">
            Confirmar compra
        </h2>

        <form
            action="${pageContext.request.contextPath}/CarritoServlet"
            method="post">

            <input
                type="hidden"
                name="accion"
                value="confirmarCompra">

            <div class="row">

                <!-- DATOS CLIENTE -->
                <div class="col-lg-8">

                    <div class="card shadow-sm border-0 rounded-4 mb-4">

                        <div class="card-body">

                            <h4 class="fw-bold mb-4">
                                Datos del cliente
                            </h4>

                            <div class="mb-3">

                                <label class="form-label">
                                    Nombre
                                </label>

                                <input
                                    type="text"
                                    class="form-control"
                                    readonly
                                    value="${sessionScope.cliente.nombres} ${sessionScope.cliente.apellidos}">

                            </div>

                            <div class="mb-3">

                                <label class="form-label">
                                    Correo
                                </label>

                                <input
                                    type="text"
                                    class="form-control"
                                    readonly
                                    value="${sessionScope.cliente.email}">

                            </div>

                        </div>

                    </div>

                    <!-- DIRECCIÓN -->

                    <div class="card shadow-sm border-0 rounded-4 mb-4">

                        <div class="card-body">

                            <h4 class="fw-bold mb-4">
                                Dirección de entrega
                            </h4>

                            <div class="mb-3">

                                <label class="form-label">
                                    Dirección
                                </label>

                                <textarea
                                    class="form-control"
                                    rows="3"
                                    name="direccion"
                                    required>${sessionScope.cliente.direccion}</textarea>

                            </div>

                            <div class="mb-3">

                                <label class="form-label">
                                    Referencia
                                </label>

                                <input
                                    type="text"
                                    class="form-control"
                                    name="referencia"
                                    placeholder="Ejemplo: Frente al parque">

                            </div>

                        </div>

                    </div>

                    <!-- MÉTODO DE PAGO -->

                    <div class="card shadow-sm border-0 rounded-4">

                        <div class="card-body">

                            <h4 class="fw-bold mb-4">
                                Método de pago
                            </h4>

                            <select
                                class="form-select"
                                name="idPago"
                                required>

                                <option value="">
                                    Seleccione...
                                </option>

                                <c:forEach
                                    var="m"
                                    items="${metodosPago}">

                                    <c:if test="${m.estado}">

                                        <option value="${m.idPago}">
                                            ${m.nombre}
                                        </option>

                                    </c:if>

                                </c:forEach>

                            </select>
                            
                            
                            <div class="mb-3">

    <label class="form-label">

        Tipo de comprobante

    </label>

    <select
        name="tipoComprobante"
        class="form-select"
        required>

        <option value="BOLETA">
            Boleta
        </option>

        <option value="FACTURA">
            Factura
        </option>

    </select>

</div>

                        </div>

                    </div>

                </div>

                <!-- RESUMEN -->

                <div class="col-lg-4">

                    <div class="card shadow border-0 rounded-4">

                        <div class="card-body">

                            <h4 class="fw-bold mb-4">
                                Resumen del pedido
                            </h4>

                            <c:forEach
                                var="item"
                                items="${sessionScope.carrito.items}">

                                <div class="d-flex justify-content-between mb-3">

                                    <div>

                                        <strong>
                                            ${item.nombreProducto}
                                        </strong>

                                        <br>

                                        <small class="text-muted">

                                            ${item.cantidad}
                                            ×
                                            S/

                                            <fmt:formatNumber
                                                value="${item.precio}"
                                                minFractionDigits="2"/>

                                        </small>

                                    </div>

                                    <strong>

                                        S/

                                        <fmt:formatNumber
                                            value="${item.subtotal}"
                                            minFractionDigits="2"/>

                                    </strong>

                                </div>

                            </c:forEach>

                            <hr>

                            <div class="d-flex justify-content-between mb-2">

                                <span>Subtotal</span>

                                <strong>

                                    S/

                                    <fmt:formatNumber
                                        value="${sessionScope.carrito.subtotal}"
                                        minFractionDigits="2"/>

                                </strong>

                            </div>

                            <div class="d-flex justify-content-between mb-2">

                                <span>Descuento</span>

                                <strong class="text-success">

                                    - S/

                                    <fmt:formatNumber
                                        value="${sessionScope.carrito.descuento}"
                                        minFractionDigits="2"/>

                                </strong>

                            </div>

                            <hr>

                            <div class="d-flex justify-content-between">

                                <h5>Total</h5>

                                <h4 class="fw-bold">

                                    S/

                                    <fmt:formatNumber
                                        value="${sessionScope.carrito.total}"
                                        minFractionDigits="2"/>

                                </h4>

                            </div>

                            <button
                                type="submit"
                                class="btn btn-warning w-100 mt-4 py-3 fw-bold">

                                Confirmar compra

                            </button>

                        </div>

                    </div>

                </div>

            </div>

        </form>

    </div>

    <jsp:include page="../includes/footer.jsp"/>

</body>

</html>