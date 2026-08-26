
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core"%>
<%@taglib prefix="fmt" uri="jakarta.tags.fmt"%>

<!DOCTYPE html>

<html>

    <head>

        <title>${producto.nombre}</title>

        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
              rel="stylesheet">

    </head>

    <body>

        <jsp:include page="../includes/header.jsp"/>
        <jsp:include page="../includes/topbar.jsp"/>
        <jsp:include page="../includes/navbar.jsp"/>

        <div class="container mt-5">

            <div class="row">

                <div class="col-md-5">
                    <img
                        id="imagenPrincipal"
                        src="${pageContext.request.contextPath}/assets/img/${producto.imagenPrincipal}"
                        class="img-fluid rounded shadow w-100"
                        alt="${producto.nombre}">

                    <div class="d-flex mt-3 gap-2">

                        <c:forEach var="img"
                                   items="${imagenes}">

                            <%--<img
                                src="${pageContext.request.contextPath}/assets/img/${img.rutaImagen}"
                                width="70"
                                class="border rounded miniatura">--%>
                            <img
                                src="${pageContext.request.contextPath}/assets/img/${img.rutaImagen}"
                                data-imagen="${pageContext.request.contextPath}/assets/img/${img.rutaImagen}"
                                class="miniatura border rounded"
                                width="70"
                                style="cursor:pointer;">

                        </c:forEach>

                    </div>


                </div>

                <div class="col-md-7">

                    <h2>${producto.nombre}</h2>

                    <hr>

                    <p>

                        <strong>Categoría:</strong>

                        ${producto.categoria.nombre}

                    </p>

                    <p>

                        <strong>Marca:</strong>

                        ${producto.marca.nombre}

                    </p>

                    <p>

                        <strong>Edad:</strong>

                        ${producto.edadRecomendada}

                    </p>

                    <p>

                        <strong>Peso:</strong>

                        ${producto.peso} kg

                    </p>

                    <h3 class="text-warning">

                        S/

                        <fmt:formatNumber
                            value="${producto.precioVenta}"
                            minFractionDigits="2"/>

                    </h3>





                    <hr>

                    <hr>

                    <h5 class="mb-3">Talla</h5>

                    <div class="mb-4">

                        <c:forEach var="talla" items="${tallas}">

                            <button
                                type="button"
                                class="btn btn-outline-dark me-2 mb-2 btn-talla"
                                data-id="${talla.idTalla}">

                                ${talla.nombre}

                            </button>

                        </c:forEach>

                    </div>



                    <h5 class="mb-3">Color</h5>

                    <div class="mb-4">

                        <c:forEach var="color" items="${colores}">

                            <button
                                type="button"
                                class="btn btn-outline-secondary me-2 mb-2 btn-color"
                                data-id="${color.idColor}">

                                ${color.nombre}

                            </button>

                        </c:forEach>

                    </div>


                    <div class="mb-4">

                        <h5>

                            Stock disponible:

                            <span id="stockProducto">

                                Seleccione talla y color

                            </span>

                        </h5>

                    </div>
                    <div class="d-flex align-items-center mb-4">

                        <button
                            id="menos"
                            class="btn btn-outline-dark">

                            -

                        </button>


                        <input
                            id="cantidad"
                            value="1"
                            readonly
                            disabled
                            class="form-control text-center mx-2"
                            style="width:70px">

                        <button
                            id="mas"
                            class="btn btn-outline-dark" disabled>

                            +

                        </button>

                    </div>



                    <hr>

                    <p>

                        ${producto.descripcion}

                    </p>


                    <form id="formCarrito">
                        <button
                            id="btnAgregar"
                            class="btn btn-warning btn-lg"
                            disabled>

                            <i class="bi bi-cart-plus"></i>

                            Agregar al carrito

                        </button>

                        <input
                            type="hidden"
                            id="idProducto"
                            value="${producto.idProducto}">

                        <input
                            type="hidden"
                            id="idVariante"
                            value="">



                    </form>


                </div>

            </div>

        </div>











        <script>
            let stockActual = 0;


            document.querySelectorAll(".miniatura").forEach(img => {

                img.addEventListener("click", function () {

                    document.getElementById("imagenPrincipal").src =
                            this.dataset.imagen;

                });

            });


            /*nuevo */
            let tallaSeleccionada = null;

            let colorSeleccionado = null;



            document.querySelectorAll(".btn-talla")

                    .forEach(btn => {

                        btn.onclick = function () {

                            document.querySelectorAll(".btn-talla")

                                    .forEach(b => b.classList.remove("active"));

                            this.classList.add("active");

                            tallaSeleccionada = this.dataset.id;

                            buscarStock();

                        }

                    });



            document.querySelectorAll(".btn-color")

                    .forEach(btn => {

                        btn.onclick = function () {

                            document.querySelectorAll(".btn-color")

                                    .forEach(b => b.classList.remove("active"));

                            this.classList.add("active");

                            colorSeleccionado = this.dataset.id;

                            buscarStock();

                        }

                    });


            /* FUNCIONES*/
            function buscarStock() {


                if (tallaSeleccionada == null ||
                        colorSeleccionado == null) {

                    return;

                }

                fetch(
                        "${pageContext.request.contextPath}/ProductoServlet"

                        + "?accion=stock"

                        + "&idProducto=${producto.idProducto}"

                        + "&idTalla=" + tallaSeleccionada

                        + "&idColor=" + colorSeleccionado

                        )

                        .then(r => r.json())

                        .then(data => {


                            if (data.stock > 0) {

                                /*desactibiliar caundo no haya estock*/
                                document.getElementById("cantidad").disabled = false;

                                document.getElementById("mas").disabled = false;

                                document.getElementById("menos").disabled = false;


                                stockActual = data.stock;

                                document.getElementById("stockProducto").innerHTML =
                                        stockActual + " disponibles";

                                document.getElementById("cantidad").value = 1;

                            } else {



                                /* cuando hay estock*/
                                document.getElementById("cantidad").disabled = true;

                                document.getElementById("mas").disabled = true;

                                document.getElementById("menos").disabled = true;



                                stockActual = 0;

                                document.getElementById("stockProducto").innerHTML =
                                        "Sin stock";

                            }



                            document.getElementById("idVariante")

                                    .value = data.idVariante;

                            document.getElementById("btnAgregar")

                                    .disabled = (data.stock <= 0);

                        });

            }


            /* Programar el botón +*/
            document.getElementById("mas")
                    .addEventListener("click", function () {

                        let cantidad =
                                parseInt(
                                        document.getElementById("cantidad").value
                                        );

                        if (cantidad < stockActual) {

                            cantidad++;

                            document.getElementById("cantidad").value =
                                    cantidad;

                        }

                    });

            /* Programar el botón -*/
            document.getElementById("menos")
                    .addEventListener("click", function () {

                        let cantidad =
                                parseInt(
                                        document.getElementById("cantidad").value
                                        );

                        if (cantidad > 1) {

                            cantidad--;

                            document.getElementById("cantidad").value =
                                    cantidad;

                        }

                    });


            /*AGREGAR*/
            document.getElementById("btnAgregar")

                    .addEventListener("click", function () {

                        if (tallaSeleccionada == null) {

                            alert("Seleccione una talla.");

                            return;

                        }

                        if (colorSeleccionado == null) {

                            alert("Seleccione un color.");

                            return;

                        }

                        if (stockActual <= 0) {

                            alert("Producto sin stock.");

                            return;

                        }

                        agregarAlCarrito();

                    });


            /****************/
            function agregarAlCarrito() {

                const producto =
                        document.getElementById("idProducto").value;

                const variante =
                        document.getElementById("idVariante").value;

                const cantidad =
                        document.getElementById("cantidad").value;

                console.log(producto);

                console.log(variante);

                console.log(cantidad);

            }



            const badge =
                    document.getElementById("cantidadCarrito");

            badge.classList.add("animar");

            setTimeout(function () {

                badge.classList.remove("animar");

            }, 350);

        </script>


        <!--  FOOTER PRINCIPAL -->            
        <jsp:include page="../includes/footer.jsp"/>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
        <script src="../../assets/js/carrito.js" type="text/javascript"></script>


    </body>

</html>