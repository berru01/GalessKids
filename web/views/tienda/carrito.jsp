<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%@taglib prefix="c"
          uri="jakarta.tags.core"%>

<%@taglib prefix="fmt"
          uri="jakarta.tags.fmt"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <!--  PARA ADAPTAR A CUALQUIER DISPOSITIVO-->
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Carrito</title>
    </head>
    <body>
        <jsp:include page="../includes/header.jsp"/>
        <jsp:include page="../includes/topbar.jsp"/>
        <jsp:include page="../includes/navbar.jsp"/>
        <!--  CONTENIDO -->
        
        <c:if test="${not empty mensaje}">

    <div class="alert alert-danger">

        ${mensaje}

    </div>

</c:if>


        <div class="container py-5">

            <div class="d-flex justify-content-between align-items-center mb-4">

                <h2 class="fw-bold">
                    <i class="bi bi-cart3 me-2"></i>
                    Carrito de compras
                </h2>

                <a
                    href="${pageContext.request.contextPath}/InicioServlet"
                    class="btn btn-outline-dark">

                    <i class="bi bi-arrow-left"></i>

                    Seguir comprando

                </a>

            </div>

            <c:choose>

                <c:when test="${empty carrito.items}">
                    <div class="text-center py-5">

                        <i class="bi bi-cart-x"
                           style="font-size:70px;color:#d6d6d6;">
                        </i>

                        <h3 class="mt-3">

                            Tu carrito está vacío

                        </h3>

                        <p class="text-muted">

                            Agrega productos para comenzar tu compra.

                        </p>

                        <a
                            href="${pageContext.request.contextPath}/InicioServlet"
                            class="btn btn-warning">

                            Ver productos

                        </a>

                    </div>
                </c:when>
                <c:otherwise>
                    <div class="row">

                        <!-- PRODUCTOS -->

                        <div class="col-lg-8">

                            <c:forEach
                                var="item"
                                items="${carrito.items}">
                                <div class="card shadow-sm border-0 mb-4">

                                    <div class="card-body">

                                        <div class="row align-items-center">
                                            <div class="col-md-3 text-center">

                                                <img

                                                    src="${pageContext.request.contextPath}/assets/img/${item.imagen}"

                                                    class="img-fluid rounded"

                                                    style="max-height:140px;">

                                            </div>
                                            <div class="col-md-4">

                                                <h5 class="fw-bold">

                                                    ${item.nombreProducto}

                                                </h5>

                                                <p class="mb-1">

                                                    <strong>Talla:</strong>

                                                    ${item.talla}

                                                </p>

                                                <p>

                                                    <strong>Color:</strong>

                                                    ${item.color}

                                                </p>

                                            </div>
                                            <div class="col-md-2 text-center">

                                                <small class="text-muted">

                                                    Precio

                                                </small>

                                                <h6>

                                                    S/

                                                    <fmt:formatNumber
                                                        value="${item.precio}"
                                                        minFractionDigits="2"/>

                                                </h6>

                                            </div>

                                            <div class="col-md-2 text-center">

                                                <small class="text-muted d-block mb-2">
                                                    Cantidad
                                                </small>

                                                <div class="d-flex justify-content-center align-items-center">

                                                    <button
                                                        class="btn btn-outline-secondary btn-sm btnMenos"
                                                        data-id="${item.idVariante}">

                                                        <i class="bi bi-dash"></i>

                                                    </button>

                                                    <input
                                                        type="text"
                                                        class="form-control text-center mx-2 cantidadInput"
                                                        value="${item.cantidad}"
                                                        data-id="${item.idVariante}"
                                                        readonly
                                                        style="width:60px;">

                                                    <button
                                                        class="btn btn-outline-secondary btn-sm btnMas"
                                                        data-id="${item.idVariante}">

                                                        <i class="bi bi-plus"></i>

                                                    </button>

                                                </div>

                                            </div>

                                            <div class="col-md-1 text-end">

                                                <small class="text-muted">
                                                    Subtotal
                                                </small>

                                                <h6>

                                                    S/
                                                    <fmt:formatNumber
                                                        value="${item.subtotal}"
                                                        minFractionDigits="2"/>

                                                </h6>
                                                <a
                                                    href="${pageContext.request.contextPath}/CarritoServlet?accion=eliminar&idVariante=${item.idVariante}"
                                                    class="btn btn-outline-danger btn-sm mt-2"
                                                    onclick="return confirm('¿Eliminar este producto del carrito?');">

                                                    <i class="bi bi-trash"></i>

                                                </a>

                                            </div>

                                        </div>

                                    </div>

                                </div>

                            </c:forEach>

                        </div>

                        <div class="col-lg-4">

                            <div class="card shadow border-0 rounded-4">

                                <div class="card-body p-4">

                                    <h4 class="fw-bold mb-4">

                                        Resumen del pedido

                                    </h4>



                                    <div
                                        id="mensajeCupon"
                                        class="alert alert-success d-none">

                                    </div>


                                    <div class="d-flex justify-content-between mb-2">

                                        <span>Subtotal</span>

                                        <strong>

                                            S/

                                            <%--<span id="subtotalResumen">

                                                <fmt:formatNumber
                                                    value="${carrito.total}"
                                                    minFractionDigits="2"/>

                                            </span>--%>
                                            <span id="subtotalResumen">

                                                <fmt:formatNumber
                                                    value="${carrito.subtotal}"
                                                    minFractionDigits="2"/>

                                            </span>

                                        </strong>

                                    </div>


                                    <div class="d-flex justify-content-between mb-2">

                                        <span>Descuento</span>

                                        <strong class="text-success">

                                            - S/

                                            <%--<span id="descuentoResumen">

                                                0.00

                                            </span>--%>
                                            <span id="descuentoResumen">

                                                <fmt:formatNumber
                                                    value="${carrito.descuento}"
                                                    minFractionDigits="2"/>

                                            </span>

                                        </strong>

                                    </div>


                                    <div class="d-flex justify-content-between mb-3">

                                        <span>Envío</span>

                                        <strong class="text-success">

                                            Gratis

                                        </strong>

                                    </div>

                                    <hr>


                                    <div class="d-flex justify-content-between mb-4">

                                        <h5 class="fw-bold">

                                            Total

                                        </h5>

                                        <h4 class="fw-bold text-dark">

                                            S/

                                            <span id="totalResumen">

                                                <fmt:formatNumber
                                                    value="${carrito.total}"
                                                    minFractionDigits="2"/>

                                            </span>

                                        </h4>

                                    </div>





                                    <h6 class="fw-bold mb-3">

                                        Cupón de descuento

                                    </h6>

                                    <div class="input-group mb-4">

                                        <input

                                            type="text"

                                            id="codigoCupon"

                                            class="form-control"

                                            placeholder="Código">

                                        <button

                                            class="btn btn-outline-dark"

                                            id="btnAplicarCupon">

                                            Aplicar

                                        </button>

                                    </div>

                                    <%-- NUEVO--%>
                                    <%--<div
                                        id="cuponAplicado"
                                        class="alert alert-success d-none">--%>
                                    <div
                                        id="cuponAplicado"
                                        class="alert alert-success ${carrito.tieneCupon() ? '' : 'd-none'}">

                                        <div class="d-flex justify-content-between align-items-center">

                                            <%--<span id="textoCupon"></span>--%>
                                            <span id="textoCupon">

                                                <c:if test="${carrito.tieneCupon()}">

                                                    Cupón:
                                                    ${carrito.cupon.codigo}

                                                </c:if>

                                            </span>

                                            <button
                                                class="btn btn-sm btn-outline-danger"
                                                id="btnQuitarCupon">

                                                Quitar

                                            </button>

                                        </div>

                                    </div>


                                    <a

                                        href="${pageContext.request.contextPath}/CarritoServlet?accion=vaciar"

                                        class="btn btn-outline-danger w-100 mb-3"

                                        onclick="return confirm('¿Vaciar el carrito?');">

                                        <i class="bi bi-trash"></i>

                                        Vaciar carrito

                                    </a>


                                    <%--<button

                                        class="btn btn-warning w-100 py-3 fw-bold"

                                        id="btnCheckout">

                                        <i class="bi bi-credit-card"></i>

                                        Finalizar compra

                                    </button>--%>
                                    <a
                                        href="${pageContext.request.contextPath}/CarritoServlet?accion=checkout"
                                        class="btn btn-warning w-100 py-3 fw-bold">

                                        <i class="bi bi-credit-card"></i>
                                        Finalizar compra

                                    </a>


                                </div>

                            </div>

                        </div>


                    </div>

                </c:otherwise>

            </c:choose>

        </div>

        <jsp:include page="../includes/footer.jsp"/>

        <script>

            document.querySelectorAll(".btnMas").forEach(btn => {

                btn.onclick = function () {

                    actualizarCantidad(
                            this.dataset.id,
                            1
                            );

                };

            });

            document.querySelectorAll(".btnMenos").forEach(btn => {

                btn.onclick = function () {

                    actualizarCantidad(
                            this.dataset.id,
                            -1
                            );

                };

            });

            function actualizarCantidad(idVariante, cambio) {

                fetch(
                        "${pageContext.request.contextPath}/CarritoServlet",
                        {

                            method: "POST",

                            headers: {
                                "Content-Type": "application/x-www-form-urlencoded"
                            },

                            body:
                                    "accion=actualizar"
                                    + "&idVariante=" + idVariante
                                    + "&cambio=" + cambio

                        }

                )

                        .then(r => r.json())

                        .then(data => {

                            if (data.ok) {

                                location.reload();

                            } else {

                                alert(data.mensaje);

                            }

                        });

            }

            /*cupones*/
            document.getElementById("btnAplicarCupon")
                    .addEventListener("click", aplicarCupon);

            function aplicarCupon() {

                const codigo =
                        document.getElementById("codigoCupon").value.trim();

                if (codigo === "") {

                    alert("Ingrese un código.");

                    return;

                }

                fetch(
                        "${pageContext.request.contextPath}/CarritoServlet",
                        {

                            method: "POST",

                            headers: {
                                "Content-Type": "application/x-www-form-urlencoded"
                            },

                            body:
                                    "accion=aplicarCupon"
                                    + "&codigo=" + encodeURIComponent(codigo)

                        })

                        .then(r => r.json())

                        .then(data => {

                            if (data.ok) {

                                actualizarResumen(
                                        data.descuento,
                                        data.total
                                        );

                                /*alert("Cupón aplicado correctamente.");*/
                                mostrarMensajeCupon(
                                        "Cupón aplicado correctamente.",
                                        "success");

                            } else {

                                /*alert(data.mensaje);*/
                                mostrarMensajeCupon(
                                        data.mensaje,
                                        "danger");

                            }

                        });

            }


            function actualizarResumen(descuento, total) {

                document.getElementById("descuentoResumen")
                        .innerHTML =
                        Number(descuento).toFixed(2);

                document.getElementById("totalResumen")
                        .innerHTML =
                        Number(total).toFixed(2);

                const totalTopbar =
                        document.getElementById("totalCarrito");

                if (totalTopbar) {

                    totalTopbar.innerHTML =
                            "S/ "
                            + Number(total).toFixed(2);

                }

            }


            function mostrarMensajeCupon(texto, tipo) {

                const mensaje =
                        document.getElementById("mensajeCupon");

                mensaje.className =
                        "alert alert-" + tipo;

                mensaje.innerHTML = texto;

                mensaje.classList.remove("d-none");

            }

            /* QUITAR CUPON*/
            document.getElementById("btnQuitarCupon")
                    .addEventListener("click", quitarCupon);

            function quitarCupon() {

                fetch(
                        "${pageContext.request.contextPath}/CarritoServlet",
                        {

                            method: "POST",

                            headers: {
                                "Content-Type":
                                        "application/x-www-form-urlencoded"
                            },

                            body:
                                    "accion=quitarCupon"

                        })

                        .then(r => r.json())

                        .then(data => {

                            if (data.ok) {

                                /*document.getElementById("descuentoResumen")
                                 .innerHTML = "0.00";
                                 
                                 document.getElementById("totalResumen")
                                 .innerHTML =
                                 Number(data.total).toFixed(2);
                                 
                                 document.getElementById("cuponAplicado")
                                 .classList.add("d-none");
                                 
                                 document.getElementById("codigoCupon")
                                 .value = "";
                                 
                                 document.getElementById("codigoCupon")
                                 .disabled = false;
                                 
                                 document.getElementById("btnAplicarCupon")
                                 .disabled = false;*/
                                document.getElementById("subtotalResumen").innerHTML =
                                        Number(data.subtotal).toFixed(2);

                                document.getElementById("descuentoResumen").innerHTML =
                                        Number(data.descuento).toFixed(2);

                                document.getElementById("totalResumen").innerHTML =
                                        Number(data.total).toFixed(2);

                                document.getElementById("cuponAplicado")
                                        .classList.add("d-none");

                                document.getElementById("textoCupon")
                                        .innerHTML = "";




                                document.getElementById("codigoCupon").value = "";

                                document.getElementById("codigoCupon").disabled = false;

                                document.getElementById("btnAplicarCupon").disabled = false;


                                actualizarResumen(
                                        data.descuento,
                                        data.total
                                        );

                                /*actualizarTopbar(
                                 ${carrito.cantidadItems},
                                 data.total
                                 );*/

                            }

                        });

            }



        </script>
    </body>
</html>
