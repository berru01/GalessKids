<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <!--  PARA ADAPTAR A CUALQUIER DISPOSITIVO-->
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Niños</title>
    </head>
    <body>

        <jsp:include page="../includes/header.jsp"/>
        <jsp:include page="../includes/topbar.jsp"/>
        <jsp:include page="../includes/navbar.jsp"/>

        <!--  CONTENIDO -->
        <div class="container mt-4">
            <div class="row">

                <!--  FILTROS -->
                <div class="col-md-3">

                    <h5><i class="bi bi-funnel"></i> Filtros</h5>

                    <!-- CATEGORÍAS -->
                    <div class="mb-4">
                        <h6>Categorías</h6>
                        <ul class="list-group">
                            <li class="list-group-item">Temporada</li>
                            <li class="list-group-item">Tipo de Artículo</li>
                            <li class="list-group-item">Edad</li>
                        </ul>
                    </div>

                    <!-- PRECIO -->
                    <div class="mb-4">
                        <h6>Precio</h6>
                        <input type="range" class="form-range">
                        <div class="d-flex justify-content-between">
                            <small>S/0</small>
                            <small>S/200</small>
                        </div>
                    </div>

                    <!-- TALLA -->
                    <div class="mb-4">
                        <h6>Talla</h6>
                        <div class="d-flex flex-wrap gap-2">
                            <button class="btn btn-outline-dark btn-sm">S</button>
                            <button class="btn btn-outline-dark btn-sm">M</button>
                            <button class="btn btn-outline-dark btn-sm">L</button>
                            <button class="btn btn-outline-dark btn-sm">XL</button>
                        </div>
                    </div>

                    <!-- COLOR (NUEVO) -->
                    <div class="mb-4">
                        <h6>Color</h6>
                        <div class="d-flex gap-2">
                            <span class="color-dot bg-dark"></span>
                            <span class="color-dot bg-warning"></span>
                            <span class="color-dot bg-primary"></span>
                        </div>
                    </div>

                </div>

                <!--  PRODUCTOS -->
                <div class="col-md-9">

                    <!-- ORDENAR -->
                    <div class="d-flex justify-content-between align-items-center mb-3">

                        <h5 class="fw-bold">Resultados (12 productos)</h5>

                        <div class="d-flex gap-2">
                            <select class="form-select">
                                <option>Ordenar por</option>
                                <option>Precio menor</option>
                                <option>Precio mayor</option>
                                <option>Más vendidos</option>
                            </select>
                        </div>

                    </div>

                    <div class="row">
                        <!-- PRODUCTO -->
                        <div class="col-md-4 mb-4">
                            <div class="card producto position-relative">

                                <!-- BADGE -->
                                <span class="badge bg-warning position-absolute top-0 start-0 m-2">-56%</span>

                                <!-- IMAGEN -->
                                <div class="img-container">
                                    <a href="detalle4.html">

                                        <img src="../../assets/img/nino1-1.png" class="card-img-top">
                                    </a>
                                </div>

                                <div class="card-body text-center">
                                    <h6 class="mb-1">Polera Niño Dinosaurio Yansus</h6>

                                    <!-- RATING -->
                                    <div class="text-warning mb-2 small">
                                        ★★★★☆
                                    </div>

                                    <!-- PRECIO -->
                                    <p class="mb-1">
                                        <span class="text-muted text-decoration-line-through">S/ 110</span>
                                    </p>
                                    <p class="fw-bold text-dark fs-5">S/ S/ 48</p>

                                    <!-- BOTONES -->
                                    <div class="acciones">

                                        <button class="btn btn-dark btn-sm">
                                            <i class="bi bi-cart-plus"></i>
                                        </button>
                                        <button class="btn btn-light btn-sm icon-btn">
                                            <i class="bi bi-heart"></i>
                                        </button>
                                        <button class="btn btn-light btn-sm icon-btn" data-bs-toggle="modal" data-bs-target="#modalProducto1">
                                            <i class="bi bi-eye"></i>
                                        </button>

                                    </div>

                                </div>
                            </div>
                        </div>

                        <!-- PRODUCTO -->
                        <div class="col-md-4 mb-4">
                            <div class="card producto position-relative">

                                <!-- BADGE -->
                                <span class="badge bg-success position-absolute top-0 start-0 m-2">NUEVO</span>

                                <!-- IMAGEN -->
                                <div class="img-container">
                                    <a href="../tienda/detalle.jsp">
                                        <img src="../../assets/img/nino5.png" class="card-img-top">
                                    </a>
                                </div>

                                <div class="card-body text-center">
                                    <h6 class="mb-1">Polo Niño</h6>

                                    <!-- RATING -->
                                    <div class="text-warning mb-2 small">
                                        ★★★★☆
                                    </div>

                                    <!-- PRECIO -->
                                    <p class="mb-1">
                                        <span class="text-muted text-decoration-line-through">S/ 59</span>
                                    </p>
                                    <p class="fw-bold text-dark fs-5">S/ 17.70</p>

                                    <!-- BOTONES -->
                                    <div class="acciones">

                                        <button class="btn btn-dark btn-sm">
                                            <i class="bi bi-cart-plus"></i>
                                        </button>
                                        <button class="btn btn-light btn-sm icon-btn">
                                            <i class="bi bi-heart"></i>
                                        </button>
                                        <button class="btn btn-light btn-sm icon-btn" data-bs-toggle="modal" data-bs-target="#modalProducto">
                                            <i class="bi bi-eye"></i>
                                        </button>

                                    </div>

                                </div>
                            </div>
                        </div>

                        <!-- PRODUCTO -->
                        <div class="col-md-4 mb-4">
                            <div class="card producto position-relative">

                                <!-- BADGE -->
                                <span class="badge bg-dark position-absolute top-0 start-0 m-2">🔥HOT</span>

                                <!-- IMAGEN -->
                                <div class="img-container">
                                    <img src="../../assets/img/nino6.png" class="card-img-top">
                                </div>

                                <div class="card-body text-center">
                                    <h6 class="mb-1">Camiseta Live Beige</h6>

                                    <!-- RATING -->
                                    <div class="text-warning mb-2 small">
                                        ★★★★☆
                                    </div>

                                    <!-- PRECIO -->
                                    <p class="mb-1">
                                        <span class="text-muted text-decoration-line-through">S/ 45.00</span>
                                    </p>
                                    <p class="fw-bold text-dark fs-5">S/ 35.90</p>

                                    <!-- BOTONES -->
                                    <div class="acciones">

                                        <button class="btn btn-dark btn-sm">
                                            <i class="bi bi-cart-plus"></i>
                                        </button>
                                        <button class="btn btn-light btn-sm icon-btn">
                                            <i class="bi bi-heart"></i>
                                        </button>
                                        <button class="btn btn-light btn-sm icon-btn" data-bs-toggle="modal" data-bs-target="#modalProducto">
                                            <i class="bi bi-eye"></i>
                                        </button>

                                    </div>

                                </div>
                            </div>
                        </div>

                        <!-- PRODUCTO -->
                        <div class="col-md-4 mb-4">
                            <div class="card producto position-relative">

                                <!-- BADGE -->
                                <span class="badge bg-warning position-absolute top-0 start-0 m-2">-30%</span>

                                <!-- IMAGEN -->
                                <div class="img-container">
                                    <img src="../../assets/img/nino7.png" class="card-img-top">
                                </div>

                                <div class="card-body text-center">
                                    <h6 class="mb-1">Jogger Vasco Franela Negro</h6>

                                    <!-- RATING -->
                                    <div class="text-warning mb-2 small">
                                        ★★★★☆
                                    </div>

                                    <!-- PRECIO -->
                                    <p class="mb-1">
                                        <span class="text-muted text-decoration-line-through">S/ 75</span>
                                    </p>
                                    <p class="fw-bold text-dark fs-5">S/ 40</p>

                                    <!-- BOTONES -->
                                    <div class="acciones">

                                        <button class="btn btn-dark btn-sm">
                                            <i class="bi bi-cart-plus"></i>
                                        </button>
                                        <button class="btn btn-light btn-sm icon-btn">
                                            <i class="bi bi-heart"></i>
                                        </button>
                                        <button class="btn btn-light btn-sm icon-btn" data-bs-toggle="modal" data-bs-target="#modalProducto">
                                            <i class="bi bi-eye"></i>
                                        </button>

                                    </div>

                                </div>
                            </div>
                        </div>

                        <!-- PRODUCTO -->
                        <div class="col-md-4 mb-4">
                            <div class="card producto position-relative">

                                <!-- BADGE -->
                                <span class="badge bg-dark position-absolute top-0 start-0 m-2">🔥HOT</span>

                                <!-- IMAGEN -->
                                <div class="img-container">
                                    <img src="../../assets/img/nino8.png" class="card-img-top">
                                </div>

                                <div class="card-body text-center">
                                    <h6 class="mb-1">Camisa Niño</h6>

                                    <!-- RATING -->
                                    <div class="text-warning mb-2 small">
                                        ★★★★☆
                                    </div>

                                    <!-- PRECIO -->
                                    <p class="mb-1">
                                        <span class="text-muted text-decoration-line-through">S/ 109.00</span>
                                    </p>
                                    <p class="fw-bold text-dark fs-5">S/ 54.50</p>

                                    <!-- BOTONES -->
                                    <div class="acciones">

                                        <button class="btn btn-dark btn-sm">
                                            <i class="bi bi-cart-plus"></i>
                                        </button>
                                        <button class="btn btn-light btn-sm icon-btn">
                                            <i class="bi bi-heart"></i>
                                        </button>
                                        <button class="btn btn-light btn-sm icon-btn" data-bs-toggle="modal" data-bs-target="#modalProducto">
                                            <i class="bi bi-eye"></i>
                                        </button>

                                    </div>

                                </div>
                            </div>
                        </div>

                        <!-- PRODUCTO -->
                        <div class="col-md-4 mb-4">
                            <div class="card producto position-relative">

                                <!-- BADGE -->
                                <span class="badge bg-warning position-absolute top-0 start-0 m-2">-40%</span>

                                <!-- IMAGEN -->
                                <div class="img-container">
                                    <img src="../../assets/img/nino9.png" class="card-img-top">
                                </div>

                                <div class="card-body text-center">
                                    <h6 class="mb-1">Gorro Niño</h6>

                                    <!-- RATING -->
                                    <div class="text-warning mb-2 small">
                                        ★★★★☆
                                    </div>

                                    <!-- PRECIO -->
                                    <p class="mb-1">
                                        <span class="text-muted text-decoration-line-through">S/ 59.00</span>
                                    </p>
                                    <p class="fw-bold text-dark fs-5">S/ 35.40</p>

                                    <!-- BOTONES -->
                                    <div class="acciones">

                                        <button class="btn btn-dark btn-sm">
                                            <i class="bi bi-cart-plus"></i>
                                        </button>
                                        <button class="btn btn-light btn-sm icon-btn">
                                            <i class="bi bi-heart"></i>
                                        </button>
                                        <button class="btn btn-light btn-sm icon-btn" data-bs-toggle="modal" data-bs-target="#modalProducto">
                                            <i class="bi bi-eye"></i>
                                        </button>

                                    </div>

                                </div>
                            </div>
                        </div>
                        <!-- PRODUCTO -->
                        <div class="col-md-4 mb-4">
                            <div class="card producto position-relative">

                                <!-- BADGE -->
                                <span class="badge bg-success position-absolute top-0 start-0 m-2">New</span>

                                <!-- IMAGEN -->
                                <div class="img-container">
                                    <img src="../../assets/img/nino2.png" class="card-img-top">
                                </div>

                                <div class="card-body text-center">
                                    <h6 class="mb-1">Polo Niño Manga Corta Algodón Yamp</h6>

                                    <!-- RATING -->
                                    <div class="text-warning mb-2 small">
                                        ★★★★☆
                                    </div>

                                    <!-- PRECIO -->
                                    <p class="mb-1">
                                        <span class="text-muted text-decoration-line-through">S/ 20.90</span>
                                    </p>
                                    <p class="fw-bold text-dark fs-5">S/ 17.90</p>

                                    <!-- BOTONES -->
                                    <div class="acciones">

                                        <button class="btn btn-dark btn-sm">
                                            <i class="bi bi-cart-plus"></i>
                                        </button>
                                        <button class="btn btn-light btn-sm icon-btn">
                                            <i class="bi bi-heart"></i>
                                        </button>
                                        <button class="btn btn-light btn-sm icon-btn" data-bs-toggle="modal" data-bs-target="#modalProducto">
                                            <i class="bi bi-eye"></i>
                                        </button>

                                    </div>

                                </div>
                            </div>
                        </div>
                        <!-- PRODUCTO -->
                        <div class="col-md-4 mb-4">
                            <div class="card producto position-relative">

                                <!-- BADGE -->
                                <span class="badge bg-warning position-absolute top-0 start-0 m-2">-20%</span>

                                <!-- IMAGEN -->
                                <div class="img-container">
                                    <img src="../../assets/img/nino4.png" class="card-img-top">
                                </div>

                                <div class="card-body text-center">
                                    <h6 class="mb-1">Pantalón Buzo Niño Pack X2 Algodón Yamp</h6>

                                    <!-- RATING -->
                                    <div class="text-warning mb-2 small">
                                        ★★★★☆
                                    </div>

                                    <!-- PRECIO -->
                                    <p class="mb-1">
                                        <span class="text-muted text-decoration-line-through">S/ 49</span>
                                    </p>
                                    <p class="fw-bold text-dark fs-5">S/ 39.20</p>

                                    <!-- BOTONES -->
                                    <div class="acciones">

                                        <button class="btn btn-dark btn-sm">
                                            <i class="bi bi-cart-plus"></i>
                                        </button>
                                        <button class="btn btn-light btn-sm icon-btn">
                                            <i class="bi bi-heart"></i>
                                        </button>
                                        <button class="btn btn-light btn-sm icon-btn" data-bs-toggle="modal" data-bs-target="#modalProducto">
                                            <i class="bi bi-eye"></i>
                                        </button>

                                    </div>

                                </div>
                            </div>
                        </div>
                        <!-- PRODUCTO -->
                        <div class="col-md-4 mb-4">
                            <div class="card producto position-relative">

                                <!-- BADGE -->
                                <span class="badge bg-warning position-absolute top-0 start-0 m-2">-24%</span>

                                <!-- IMAGEN -->
                                <div class="img-container">
                                    <img src="../../assets/img/nino10.png" class="card-img-top">
                                </div>

                                <div class="card-body text-center">
                                    <h6 class="mb-1">Short Tencel Cargo Celeste</h6>

                                    <!-- RATING -->
                                    <div class="text-warning mb-2 small">
                                        ★★★★☆
                                    </div>

                                    <!-- PRECIO -->
                                    <p class="mb-1">
                                        <span class="text-muted text-decoration-line-through">S/ 65.00</span>
                                    </p>
                                    <p class="fw-bold text-dark fs-5">S/ 49.00</p>

                                    <!-- BOTONES -->
                                    <div class="acciones">

                                        <button class="btn btn-dark btn-sm">
                                            <i class="bi bi-cart-plus"></i>
                                        </button>
                                        <button class="btn btn-light btn-sm icon-btn">
                                            <i class="bi bi-heart"></i>
                                        </button>
                                        <button class="btn btn-light btn-sm icon-btn" data-bs-toggle="modal" data-bs-target="#modalProducto">
                                            <i class="bi bi-eye"></i>
                                        </button>

                                    </div>

                                </div>
                            </div>
                        </div>

                    </div>

                </div>

            </div>
        </div>

        <!-- VENTA MODAL-->
        <div class="modal fade" id="modalProducto" tabindex="-1">
            <div class="modal-dialog modal-lg modal-dialog-centered">
                <div class="modal-content">

                    <!-- agregado -->
                    <div class="modal-header border-0">

                        <button type="button" class="btn-close" data-bs-dismiss="modal"></button>

                    </div>
                    <!-- fin -->

                    <div class="modal-body p-4">

                        <div class="row">

                            <!-- IMAGEN -->
                            <div class="col-md-6">
                                <img src="../../assets/img/nino5.png" class="img-fluid rounded">
                            </div>

                            <!-- INFO -->
                            <div class="col-md-6">

                                <h4>Polo Niño</h4>

                                <!-- RATING -->
                                <div class="text-warning mb-2">
                                    ★★★★☆
                                </div>

                                <!-- PRECIO -->
                                <p class="mb-1">
                                    <span class="text-muted text-decoration-line-through">S/59</span>
                                </p>
                                <h4 class="text-dark">S/17.70</h4>

                                <!-- DESCRIPCIÓN -->
                                <p class="text-muted">
                                    Fue diseñada para acompañar el crecimiento de tu niño(a).
                                </p>

                                <!-- TALLAS -->
                                <div class="mb-3">
                                    <strong>Talla:</strong><br>
                                    <button class="btn btn-outline-dark btn-sm">2</button>
                                    <button class="btn btn-outline-dark btn-sm">4</button>
                                    <button class="btn btn-outline-dark btn-sm">6</button>
                                </div>

                                <!-- CANTIDAD -->
                                <div class="mb-3">
                                    <strong>Cantidad:</strong>
                                    <input type="number" value="1" min="1" class="form-control w-25">
                                </div>

                                <!-- BOTONES -->
                                <div class="d-flex gap-2">

                                    <a href="../tienda/carrito.jsp"><button class="btn btn-dark flex-grow-1">
                                            <i class="bi bi-cart-plus"></i> Agregar al carrito
                                        </button></a>

                                    <button class="btn btn-outline-secondary">
                                        <i class="bi bi-heart"></i>
                                    </button>

                                </div>

                            </div>

                        </div>

                    </div>

                </div>
            </div>
        </div>


        <!-- VENTA MODAL1-->
        <div class="modal fade" id="modalProducto1" tabindex="-1">
            <div class="modal-dialog modal-lg modal-dialog-centered">
                <div class="modal-content">

                    <!-- agregado -->
                    <div class="modal-header border-0">

                        <button type="button" class="btn-close" data-bs-dismiss="modal"></button>

                    </div>
                    <!-- fin -->

                    <div class="modal-body p-4">

                        <div class="row">

                            <!-- IMAGEN -->
                            <div class="col-md-6">
                                <img src="../../assets/img/nino1.png" class="img-fluid rounded">
                            </div>

                            <!-- INFO -->
                            <div class="col-md-6">

                                <h4>Polera Niño Dinosaurio Yansus</h4>

                                <!-- RATING -->
                                <div class="text-warning mb-2">
                                    ★★★★☆
                                </div>

                                <!-- PRECIO -->
                                <p class="mb-1">
                                    <span class="text-muted text-decoration-line-through">S/110</span>
                                </p>
                                <h4 class="text-dark">S/48</h4>

                                <!-- DESCRIPCIÓN -->
                                <p class="text-muted">
                                    Look moderno y versátil.
                                </p>

                                <!-- TALLAS -->
                                <div class="mb-3">
                                    <strong>Talla:</strong><br>
                                    <button class="btn btn-outline-dark btn-sm">S</button>
                                    <button class="btn btn-outline-dark btn-sm">M</button>
                                    <button class="btn btn-outline-dark btn-sm">L</button>
                                </div>

                                <!-- CANTIDAD -->
                                <div class="mb-3">
                                    <strong>Cantidad:</strong>
                                    <input type="number" value="1" min="1" class="form-control w-25">
                                </div>

                                <!-- BOTONES -->
                                <div class="d-flex gap-2">

                                    <button class="btn btn-dark flex-grow-1">
                                        <i class="bi bi-cart-plus"></i> Agregar al carrito
                                    </button>

                                    <button class="btn btn-outline-secondary">
                                        <i class="bi bi-heart"></i>
                                    </button>

                                </div>

                            </div>

                        </div>

                    </div>

                </div>
            </div>
        </div>

        <jsp:include page="../includes/footer.jsp"/>

    </body>
</html>
