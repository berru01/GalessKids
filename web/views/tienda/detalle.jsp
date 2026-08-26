<%--<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <!--  PARA ADAPTAR A CUALQUIER DISPOSITIVO-->
        <meta name="viewport" content="width=device-width, initial-scale=1.0">

        <title>Datalle Producto</title>
    </head>
    <body>
        <jsp:include page="../includes/header.jsp"/>
        <jsp:include page="../includes/topbar.jsp"/>
        <jsp:include page="../includes/navbar.jsp"/>


        <!-- CONTENIDO-->
        <div class="container mt-5">
            <div class="row">
                <!-- GALERÍA -->
                <div class="col-md-6 d-flex">

                    <!-- MINIATURAS -->
                    <div class="me-3">
                        <img src="../../assets/img/nina1-1.png" class="img-thumbnail mb-2 thumb">
                        <img src="../../assets/img/nina1-2.png" class="img-thumbnail mb-2 thumb">
                        <img src="../../assets/img/nina1-3.png" class="img-thumbnail mb-2 thumb">
                        <img src="../../assets/img/nina1-3.png" class="img-thumbnail mb-2 thumb">
                    </div>

                    <!-- IMAGEN PRINCIPAL -->
                    <div>
                        <img src="../../assets/img/nina1.png" id="imagenPrincipal" class="img-fluid rounded">
                    </div>

                </div>

                <!-- DETALLE -->
                <div class="col-md-6">

                    <h5 class="text-muted">Galess Kids</h5>
                    <h3>Casaca Niña Eleven</h3>

                    <!-- ESTRELLAS -->
                    <div class="text-warning mb-2">
                        <i class="bi bi-star-fill"></i>
                        <i class="bi bi-star-fill"></i>
                        <i class="bi bi-star-fill"></i>
                        <i class="bi bi-star-fill"></i>
                        <i class="bi bi-star"></i>
                        <span class="text-muted ms-2">(21 reseñas)</span>
                    </div>

                    <!-- PRECIO -->
                    <h2 class="text-success fw-bold">S/ 48.93</h2>

                    <p>Blusa moderna ideal para ocasiones formales y casuales. Diseño elegante y cómodo.</p>

                    <!-- COLORES -->
                    <h6>Color</h6>
                    <div class="mb-3 d-flex gap-2">
                        <span class="color-box bg-dark activo"></span>
                        <span class="color-box bg-success"></span>
                        <span class="color-box bg-primary"></span>
                    </div>

                    <!-- TALLAS -->
                    <h6>Talla</h6>
                    <div class="mb-3">
                        <button class="btn btn-outline-dark btn-sm talla">S</button>
                        <button class="btn btn-outline-dark btn-sm talla">M</button>
                        <button class="btn btn-outline-dark btn-sm talla">L</button>
                        <button class="btn btn-outline-dark btn-sm talla">XL</button>
                    </div>

                    <!-- CANTIDAD -->
                    <div class="d-flex align-items-center mb-3">
                        <button class="btn btn-outline-secondary" onclick="cambiarCantidad(-1)">-</button>
                        <input type="text" id="cantidad" value="1" class="form-control text-center mx-2" style="width:60px;">
                        <button class="btn btn-outline-secondary" onclick="cambiarCantidad(1)">+</button>
                    </div>

                    <!-- BOTONES -->
                    <div class="d-flex gap-2">
                        <a href="carrito.jsp"><button class="btn btn-dark btn-lg flex-grow-1">
                                <i class="bi bi-cart-plus"></i> Añadir al carrito
                            </button></a>

                        <button class="btn btn-outline-secondary">
                            <i class="bi bi-heart"></i>
                        </button>
                    </div>

                    <!-- INFO EXTRA -->
                    <hr>
                    <ul class="list-unstyled small">
                        <li><i class="bi bi-truck"></i> Envío a todo el Perú</li>
                        <li><i class="bi bi-box"></i> Stock disponible</li>
                        <li><i class="bi bi-arrow-repeat"></i> Cambios y devoluciones</li>
                    </ul>

                </div>
            </div>

            <!--  ESPECIFICACIONES (DEBAJO DEL DETALLE)-->
            <div class="mt-5">

                <div class="accordion" id="infoProducto">

                    <!-- ESPECIFICACIONES -->
                    <div class="accordion-item">
                        <h2 class="accordion-header">
                            <button class="accordion-button" data-bs-toggle="collapse" data-bs-target="#especificaciones">
                                Especificaciones
                            </button>
                        </h2>

                        <div id="especificaciones" class="accordion-collapse collapse show">
                            <div class="accordion-body">

                                <table class="table table-bordered">
                                    <tbody>
                                        <tr>
                                            <th>Condición del producto</th>
                                            <td>Nuevo</td>
                                        </tr>
                                        <tr>
                                            <th>Material de vestuario</th>
                                            <td>Algodón</td>
                                        </tr>
                                        <tr>
                                            <th>Hecho en</th>
                                            <td>Bangladesh</td>
                                        </tr>
                                        <tr>
                                            <th>Composición</th>
                                            <td>80% Algodón, 18% Poliéster, 2% Elastano</td>
                                        </tr>
                                        <tr>
                                            <th>Género</th>
                                            <td>Mujer</td>
                                        </tr>
                                    </tbody>
                                </table>

                            </div>
                        </div>
                    </div>

                    <!-- INFORMACIÓN EXTRA -->
                    <div class="accordion-item">
                        <h2 class="accordion-header">
                            <button class="accordion-button collapsed" data-bs-toggle="collapse" data-bs-target="#infoExtra">
                                Información adicional
                            </button>
                        </h2>

                        <div id="infoExtra" class="accordion-collapse collapse">
                            <div class="accordion-body">
                                Producto de alta calidad, diseñado para brindar comodidad y estilo en cualquier ocasión.
                            </div>
                        </div>
                    </div>

                </div>

            </div>
            <!-- fin -->

            <!-- PRODUCTOS RELACIONADOSL -->
            <h3 class="mt-5">Productos relacionados</h3>

            <div class="row">

                <!-- PRODUCTO -->
                <div class="col-md-3">
                    <div class="card producto">

                        <img src="../../assets/img/nina5.png" class="card-img-top">

                        <div class="card-body text-center">
                            <h6>Polera Casual Infant Niña Celeste</h6>

                            <div class="text-warning mb-2">
                                ★★★★★
                            </div>

                            <p class="fw-bold">S/ 59.40</p>

                            <button class="btn btn-dark btn-sm">
                                <i class="bi bi-cart-plus"></i>
                            </button>

                        </div>
                    </div>
                </div>

                <!-- PRODUCTO -->
                <div class="col-md-3">
                    <div class="card producto">

                        <img src="../../assets/img/nina2.png" class="card-img-top">

                        <div class="card-body text-center">
                            <h6>Polo Niña Manga Larga Algodón Barbie</h6>

                            <div class="text-warning mb-2">
                                ★★★★☆
                            </div>

                            <p class="fw-bold">S/ 19.00</p>

                            <button class="btn btn-dark btn-sm">
                                <i class="bi bi-cart-plus"></i>
                            </button>

                        </div>
                    </div>
                </div>

                <!-- PRODUCTO -->
                <div class="col-md-3">
                    <div class="card producto">

                        <img src="../../assets/img/nina6.png" class="card-img-top">

                        <div class="card-body text-center">
                            <h6>Polera Niña Polar Yamp</h6>

                            <div class="text-warning mb-2">
                                ★★★★★
                            </div>

                            <p class="fw-bold">S/ 24.90</p>

                            <button class="btn btn-dark btn-sm">
                                <i class="bi bi-cart-plus"></i>
                            </button>

                        </div>
                    </div>
                </div>

                <!-- PRODUCTO -->
                <div class="col-md-3">
                    <div class="card producto">

                        <img src="../../assets/img/nina11.png" class="card-img-top">

                        <div class="card-body text-center">
                            <h6>Chaleco Niña Eleven</h6>

                            <div class="text-warning mb-2">
                                ★★★★☆
                            </div>

                            <p class="fw-bold">S/ 48.93</p>

                            <button class="btn btn-dark btn-sm">
                                <i class="bi bi-cart-plus"></i>
                            </button>

                        </div>
                    </div>
                </div>

            </div>
            <!--  fin -->

            <h4 class="mt-5 mb-3">Productos relacionados</h4>

            <div id="relacionadosCarousel" class="carousel slide" data-bs-ride="carousel">

                <div class="carousel-inner">

                    <!-- SLIDE 1 -->
                    <div class="carousel-item active">
                        <div class="row">

                            <!-- PRODUCTO -->
                            <div class="col-md-3">
                                <div class="card producto position-relative">

                                    <!-- ETIQUETA -->
                                    <span class="badge bg-danger etiqueta">OFERTA</span>

                                    <img src="../../assets/img/nino1-2.png" class="card-img-top">

                                    <div class="card-body text-center">
                                        <h6>Polera Niño Dinosaurio Yansus</h6>

                                        <p>
                                            <span class="text-muted text-decoration-line-through">S/110</span><br>
                                            <span class="fw-bold text-dark">S/ 48</span>
                                        </p>

                                        <button class="btn btn-dark btn-sm">
                                            <i class="bi bi-cart-plus"></i>
                                        </button>
                                    </div>
                                </div>
                            </div>

                            <!-- PRODUCTO -->
                            <div class="col-md-3">
                                <div class="card producto position-relative">

                                    <span class="badge bg-success etiqueta">NUEVO</span>

                                    <img src="../../assets/img/nino8.png" class="card-img-top">

                                    <div class="card-body text-center">
                                        <h6>Camisa Niño</h6>
                                        <p class="fw-bold">S/ 54.50</p>

                                        <button class="btn btn-dark btn-sm">
                                            <i class="bi bi-cart-plus"></i>
                                        </button>
                                    </div>
                                </div>
                            </div>

                            <!-- DUPLICA MÁS PRODUCTOS -->
                            <div class="col-md-3">
                                <div class="card producto position-relative">
                                    <span class="badge bg-warning text-dark etiqueta">-30%</span>

                                    <img src="../../assets/img/nino7.png" class="card-img-top">

                                    <div class="card-body text-center">
                                        <h6>Jogger Vasco Franela Negro</h6>
                                        <p class="fw-bold text-dark">S/ 40</p>

                                        <button class="btn btn-dark btn-sm">
                                            <i class="bi bi-cart-plus"></i>
                                        </button>
                                    </div>
                                </div>
                            </div>

                            <div class="col-md-3">
                                <div class="card producto position-relative">

                                    <img src="../../assets/img/nino10.png" class="card-img-top">

                                    <div class="card-body text-center">
                                        <h6>Short Tencel Cargo Celeste</h6>
                                        <p class="fw-bold">S/ 49</p>

                                        <button class="btn btn-dark btn-sm">
                                            <i class="bi bi-cart-plus"></i>
                                        </button>
                                    </div>
                                </div>
                            </div>

                        </div>
                    </div>
                </div>

                <!-- CONTROLES -->
                <button class="carousel-control-prev" type="button" data-bs-target="#relacionadosCarousel" data-bs-slide="prev">
                    <span class="carousel-control-prev-icon bg-dark rounded-circle p-3"></span>
                </button>

                <button class="carousel-control-next" type="button" data-bs-target="#relacionadosCarousel" data-bs-slide="next">
                    <span class="carousel-control-next-icon bg-dark rounded-circle p-3"></span>
                </button>

            </div>
            <!--  FIN -->

        </div>

        <jsp:include page="../includes/footer.jsp"/>



        <script>
// CAMBIAR IMAGEN
            document.querySelectorAll(".thumb").forEach(img => {
                img.addEventListener("click", () => {
                    document.getElementById("imagenPrincipal").src = img.src;
                });
            });

// SELECCIONAR TALLA
            document.querySelectorAll(".talla").forEach(btn => {
                btn.addEventListener("click", () => {
                    document.querySelectorAll(".talla").forEach(b => b.classList.remove("activo"));
                    btn.classList.add("activo");
                });
            });

// SELECCIONAR COLOR
            document.querySelectorAll(".color-box").forEach(color => {
                color.addEventListener("click", () => {
                    document.querySelectorAll(".color-box").forEach(c => c.classList.remove("activo"));
                    color.classList.add("activo");
                });
            });

// CANTIDAD
            function cambiarCantidad(valor) {
                let input = document.getElementById("cantidad");
                let cantidad = parseInt(input.value);

                cantidad += valor;

                if (cantidad < 1)
                    cantidad = 1;

                input.value = cantidad;
            }
        </script>

    </body>
</html>--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core"%>
<%@taglib prefix="fmt" uri="jakarta.tags.fmt"%>

<!DOCTYPE html>

<html>

    <head>
         <!--  PARA ADAPTAR A CUALQUIER DISPOSITIVO-->
        <meta name="viewport" content="width=device-width, initial-scale=1.0">

        <title>${producto.nombre}</title>

        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
              rel="stylesheet">
        <link href="../../assets/css/detalle.css" rel="stylesheet" type="text/css"/>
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

                    <button
                        id="btnAgregar"
                        class="btn btn-warning btn-lg"
                        disabled>

                        <i class="bi bi-cart-plus"></i>

                        Agregar al carrito

                    </button>
                    <input
                        type="hidden"
                        id="idVariante"
                        value="">


                    <%--<button
                        type="button"
                        id="btnAgregar"
                        class="btn btn-warning btn-lg">

                        <i class="bi bi-cart-plus"></i>

                        Agregar al carrito

                    </button>--%>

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

                /* document.getElementById("idVariante").value =
                 data.idVariante;*/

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

                                /*document.getElementById("stockProducto")
                                 
                                 .innerHTML = data.stock + " disponibles";*/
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

            /* AGREGAR AL CARRITO */
            document.getElementById("btnAgregar")
                    .addEventListener("click", function (event) {

                        // Evita que el formulario se envíe
                        event.preventDefault();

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

            /*****/
            function agregarAlCarrito() {

                const idVariante =
                        document.getElementById("idVariante").value;

                const cantidad =
                        document.getElementById("cantidad").value;

                fetch(
                        "${pageContext.request.contextPath}/CarritoServlet",
                        {

                            method: "POST",

                            headers: {
                                "Content-Type":
                                        "application/x-www-form-urlencoded"
                            },

                            body:
                                    "accion=agregar"
                                    + "&idVariante=" + idVariante
                                    + "&cantidad=" + cantidad

                        })

                        .then(r => r.json())
                        .then(data => {

                            if (data.ok) {

                                actualizarTopbar(
                                        data.cantidad,
                                        data.total
                                        );

                                mostrarMensaje();

                            } else {

                                alert(data.mensaje);

                            }

                        });

            }


           
            function actualizarTopbar(cantidad, total) {

                const badge =
                        document.getElementById("cantidadCarrito");

                const totalCarrito =
                        document.getElementById("totalCarrito");

                if (badge) {

                    badge.innerHTML = cantidad;

                }

                if (totalCarrito) {

                    totalCarrito.innerHTML =
                            "S/ " + Number(total).toFixed(2);

                }

                animarCarrito();

            }


            function animarCarrito() {

                const badge =
                        document.getElementById("cantidadCarrito");

                badge.classList.add("animar");

                setTimeout(function () {

                    badge.classList.remove("animar");

                }, 300);

            }


            function mostrarMensaje() {

                alert("Producto agregado al carrito.");

            }

        </script>


        <!--  FOOTER PRINCIPAL -->            
        <jsp:include page="../includes/footer.jsp"/>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
       


    </body>

</html>