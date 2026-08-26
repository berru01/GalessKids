<%@ page contentType="text/html;charset=UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core"%>
<%@taglib prefix="fmt" uri="jakarta.tags.fmt"%>
<!DOCTYPE html>
<html>

    <head>
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Galess KiDs</title>

        <!-- Bootstrap -->
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">

        <!-- ICONOS -->
        <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons/font/bootstrap-icons.css" rel="stylesheet">

        <!-- CSS -->
        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/mystilo.css">
        
         <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/dropdown-usuario.css">
        
    </head>

    <body>
        <jsp:include page="views/includes/header.jsp"/>
        <jsp:include page="views/includes/topbar.jsp"/>
        <jsp:include page="views/includes/navbar.jsp"/>

        <!--  CONTENIDO -->
        <div class="container mt-4">
            <div class="row">

                <!--  CATEGORÍAS -->
                <div class="col-md-3">

                    <!-- BOTÓN SOLO EN MÓVIL -->
                    <button class="btn btn-outline-dark w-100 d-md-none mb-3" data-bs-toggle="collapse"
                            data-bs-target="#menuCategorias">
                        <i class="bi bi-funnel"></i> Filtrar
                    </button>

                    <!-- MENÚ -->
                    <div id="menuCategorias" class="collapse show d-md-block">

                        <div class="bg-light p-3 rounded shadow-sm">

                            <h5 class="text-warning mb-3">
                                <i class="bi bi-grid me-2"></i> Categorías
                            </h5>

                            <ul class="list-group categorias-lista">

                                <c:forEach var="categoria" items="${categorias}">

                                    <li class="list-group-item categoria">

                                        <div class="d-flex justify-content-between align-items-center">

                                            <span>

                                                <i class="bi bi-grid me-2"></i>

                                                ${categoria.nombre}

                                            </span>

                                        </div>

                                    </li>

                                </c:forEach>

                            </ul>


                        </div>
                    </div>
                </div>

                <!--  BANNER CON IMAGEN -->
                <div class="col-md-9">
                    <div class="banner rounded d-flex align-items-center">
                        <div class="text-white p-5">
                            <h2>Nueva Colección Infantil 2026</h2>
                            <p>Moda divertida y cómoda para niños y niñas</p>
                            <a href="views/tienda/ninos.jsp"><button class="btn btn-warning">Comprar ahora</button></a>
                        </div>
                    </div>
                </div>
            </div>

            <!--  CATEGORIAS DESTACADAS -->
            <h3 class="mt-5">Categorías destacadas</h3>

            <ul class="nav nav-pills mb-4">
                <li class="nav-item"><a class="nav-link active" href="#">Niñas</a></li>
                <li class="nav-item"><a class="nav-link" href="#">Niños</a></li>
                <li class="nav-item"><a class="nav-link" href="#">Bebés</a></li>
                <li class="nav-item"><a class="nav-link" href="#">Temporada</a></li>
            </ul>

            <div class="row">

                <c:forEach var="producto" items="${destacados}">

                    <div class="col-md-3">

                        <div class="card producto">

                            <a href="${pageContext.request.contextPath}/ProductoServlet?accion=detalle&id=${producto.idProducto}">

                                <img
                                    src="${pageContext.request.contextPath}/assets/img/${producto.imagenPrincipal}"
                                    class="card-img-top"
                                    alt="${producto.nombre}">

                            </a>

                            <div class="card-body text-center">

                                <h6>${producto.nombre}</h6>

                                <div class="text-warning mb-2">
                                    <i class="bi bi-star-fill"></i>
                                    <i class="bi bi-star-fill"></i>
                                    <i class="bi bi-star-fill"></i>
                                    <i class="bi bi-star-fill"></i>
                                    <i class="bi bi-star-fill"></i>
                                </div>

                                <p class="fw-bold">
                                    S/ ${producto.precioVenta}
                                </p>

                                <div class="d-flex justify-content-center align-items-center gap-2">

                                    <button class="btn btn-dark btn-sm px-3">
                                        <i class="bi bi-cart-plus"></i>
                                    </button>

                                    <button class="btn btn-outline-secondary btn-sm icon-btn">
                                        <i class="bi bi-heart"></i>
                                    </button>

                                    <button class="btn btn-outline-secondary btn-sm icon-btn">
                                        <i class="bi bi-arrow-repeat"></i>
                                    </button>

                                </div>

                            </div>

                        </div>

                    </div>

                </c:forEach>

            </div>
            
            <!--  NUEVOS PRODUCTOS -->
            <h3 class="mt-5">Nuevos productos</h3>

           
            <div class="row">

                <c:forEach var="producto" items="${nuevos}">

                    <div class="col-md-3">

                        <div class="card producto">

                            <a href="${pageContext.request.contextPath}/ProductoServlet?accion=detalle&id=${producto.idProducto}">

                                <img
                                    src="${pageContext.request.contextPath}/assets/img/${producto.imagenPrincipal}"
                                    class="card-img-top"
                                    alt="${producto.nombre}">

                            </a>

                            <div class="card-body text-center">

                                <h6>${producto.nombre}</h6>

                                <!-- ESTRELLAS -->
                                <div class="text-warning mb-2">
                                    <i class="bi bi-star-fill"></i>
                                    <i class="bi bi-star-fill"></i>
                                    <i class="bi bi-star-fill"></i>
                                    <i class="bi bi-star-fill"></i>
                                    <i class="bi bi-star-fill"></i>
                                </div>

                                <p class="fw-bold">
                                    S/ ${producto.precioVenta}
                                </p>

                                <!-- BOTONES -->
                                <div class="d-flex justify-content-center gap-2">

                                    <button class="btn btn-dark btn-sm px-3">
                                        <i class="bi bi-cart-plus"></i>
                                    </button>

                                    <button class="btn btn-outline-secondary btn-sm icon-btn">
                                        <i class="bi bi-heart"></i>
                                    </button>

                                    <button class="btn btn-outline-secondary btn-sm icon-btn">
                                        <i class="bi bi-arrow-repeat"></i>
                                    </button>

                                </div>

                            </div>

                        </div>

                    </div>

                </c:forEach>

            </div>

           

            <!--  OFERTAS -->
            <h3 class="mt-5">Ofertas</h3>

           
            <div class="row">

                <c:forEach var="producto" items="${ofertas}">

                    <div class="col-md-3">

                        <div class="card producto">

                            <a href="${pageContext.request.contextPath}/ProductoServlet?accion=detalle&id=${producto.idProducto}">

                                <img
                                    src="${pageContext.request.contextPath}/assets/img/${producto.imagenPrincipal}"
                                    class="card-img-top"
                                    alt="${producto.nombre}">

                            </a>

                            <div class="card-body text-center">

                                <h6>${producto.nombre}</h6>

                                <!-- ESTRELLAS -->
                                <div class="text-warning mb-2">
                                    <i class="bi bi-star-fill"></i>
                                    <i class="bi bi-star-fill"></i>
                                    <i class="bi bi-star-fill"></i>
                                    <i class="bi bi-star-fill"></i>
                                    <i class="bi bi-star-fill"></i>
                                </div>

                                <!-- PRECIO -->
                                <p class="fw-bold text-warning">
                                    S/
                                    <fmt:formatNumber
                                        value="${producto.precioVenta}"
                                        minFractionDigits="2"
                                        maxFractionDigits="2"/>
                                </p>

                                <!-- BOTONES -->
                                <div class="d-flex justify-content-center gap-2">

                                    <button class="btn btn-dark btn-sm px-3">
                                        <i class="bi bi-cart-plus"></i>
                                    </button>

                                    <button class="btn btn-outline-secondary btn-sm icon-btn">
                                        <i class="bi bi-heart"></i>
                                    </button>

                                    <button class="btn btn-outline-secondary btn-sm icon-btn">
                                        <i class="bi bi-arrow-repeat"></i>
                                    </button>

                                </div>

                            </div>

                        </div>

                    </div>

                </c:forEach>

            </div>

          
            <!--  FOOTER PRINCIPAL -->            
            <jsp:include page="views/includes/footer.jsp"/>

            <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
            <script>
                document.querySelectorAll(".categorias-lista .list-group-item")
                        .forEach(item => {
                            item.addEventListener("click", () => {

                                // quitar activo anterior
                                document.querySelectorAll(".categorias-lista .list-group-item")
                                        .forEach(i => i.classList.remove("activo"));

                                // agregar activo
                                item.classList.add("activo");

                            });
                        });

                // Activar despliegue (proxima version)
                document.querySelectorAll(".categoria").forEach(item => {
                    item.addEventListener("click", () => {
                        item.classList.toggle("active");
                    });
                });

            </script>
    </body>
</html>
