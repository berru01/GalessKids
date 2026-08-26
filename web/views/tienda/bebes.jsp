<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <!--  PARA ADAPTAR A CUALQUIER DISPOSITIVO-->
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Bebés</title>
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
                            <li class="list-group-item">Género</li>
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
                                <span class="badge bg-warning position-absolute top-0 start-0 m-2">-30%</span>

                                <!-- IMAGEN -->
                                <div class="img-container">
                                    <a href="detalle4.html">

                                        <img src="../../assets/img/bebe2.png" class="card-img-top">
                                    </a>
                                </div>

                                <div class="card-body text-center">
                                    <h6 class="mb-1">Conjunto Osito ML Niño 5489</h6>

                                    <!-- RATING -->
                                    <div class="text-warning mb-2 small">
                                        ★★★★☆
                                    </div>

                                    <!-- PRECIO -->
                                    <p class="mb-1">
                                        <span class="text-muted text-decoration-line-through">S/ 99</span>
                                    </p>
                                    <p class="fw-bold text-dark fs-5">S/ 29.70</p>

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
                                    <a href="detalle.html">
                                        <img src="img/item18.png" class="card-img-top">
                                    </a>
                                </div>

                                <div class="card-body text-center">
                                    <h6 class="mb-1">Blusa Manga Larga</h6>

                                    <!-- RATING -->
                                    <div class="text-warning mb-2 small">
                                        ★★★★☆
                                    </div>

                                    <!-- PRECIO -->
                                    <p class="mb-1">
                                        <span class="text-muted text-decoration-line-through">S/ 170</span>
                                    </p>
                                    <p class="fw-bold text-dark fs-5">S/ 120</p>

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
                                    <img src="img/item17.png" class="card-img-top">
                                </div>

                                <div class="card-body text-center">
                                    <h6 class="mb-1">Pantalón Tailored Ancho Pliegues - Perla</h6>

                                    <!-- RATING -->
                                    <div class="text-warning mb-2 small">
                                        ★★★★☆
                                    </div>

                                    <!-- PRECIO -->
                                    <p class="mb-1">
                                        <span class="text-muted text-decoration-line-through">S/ 150</span>
                                    </p>
                                    <p class="fw-bold text-dark fs-5">S/ 130</p>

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
                                    <img src="img/item19.png" class="card-img-top">
                                </div>

                                <div class="card-body text-center">
                                    <h6 class="mb-1">Chaleco con Tirantes - Negro</h6>

                                    <!-- RATING -->
                                    <div class="text-warning mb-2 small">
                                        ★★★★☆
                                    </div>

                                    <!-- PRECIO -->
                                    <p class="mb-1">
                                        <span class="text-muted text-decoration-line-through">S/ 170</span>
                                    </p>
                                    <p class="fw-bold text-dark fs-5">S/ 120</p>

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
                                    <img src="img/item20.png" class="card-img-top">
                                </div>

                                <div class="card-body text-center">
                                    <h6 class="mb-1">Top Tirantes - Perla</h6>

                                    <!-- RATING -->
                                    <div class="text-warning mb-2 small">
                                        ★★★★☆
                                    </div>

                                    <!-- PRECIO -->
                                    <p class="mb-1">
                                        <span class="text-muted text-decoration-line-through">S/ 170</span>
                                    </p>
                                    <p class="fw-bold text-dark fs-5">S/ 59</p>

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
                                <span class="badge bg-warning position-absolute top-0 start-0 m-2">-50%</span>

                                <!-- IMAGEN -->
                                <div class="img-container">
                                    <img src="img/item21.png" class="card-img-top">
                                </div>

                                <div class="card-body text-center">
                                    <h6 class="mb-1">Camisa 100% Algodón Regular Fit Hombre Bearcliff</h6>

                                    <!-- RATING -->
                                    <div class="text-warning mb-2 small">
                                        ★★★★☆
                                    </div>

                                    <!-- PRECIO -->
                                    <p class="mb-1">
                                        <span class="text-muted text-decoration-line-through">S/ 69.90</span>
                                    </p>
                                    <p class="fw-bold text-dark fs-5">S/ 34.90</p>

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
                                    <img src="img/item22.png" class="card-img-top">
                                </div>

                                <div class="card-body text-center">
                                    <h6 class="mb-1">Jogger Algodón Jogger Fit Hombre Doo Australia</h6>

                                    <!-- RATING -->
                                    <div class="text-warning mb-2 small">
                                        ★★★★☆
                                    </div>

                                    <!-- PRECIO -->
                                    <p class="mb-1">
                                        <span class="text-muted text-decoration-line-through">S/ 99.90</span>
                                    </p>
                                    <p class="fw-bold text-dark fs-5">S/ 59.90</p>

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
                                <span class="badge bg-warning position-absolute top-0 start-0 m-2">-60%</span>

                                <!-- IMAGEN -->
                                <div class="img-container">
                                    <img src="img/item23.png" class="card-img-top">
                                </div>

                                <div class="card-body text-center">
                                    <h6 class="mb-1">Mini Falda Lentejuelas - Negro</h6>

                                    <!-- RATING -->
                                    <div class="text-warning mb-2 small">
                                        ★★★★☆
                                    </div>

                                    <!-- PRECIO -->
                                    <p class="mb-1">
                                        <span class="text-muted text-decoration-line-through">S/ 170</span>
                                    </p>
                                    <p class="fw-bold text-dark fs-5">S/ 119</p>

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
                                <span class="badge bg-warning position-absolute top-0 start-0 m-2">-50%</span>

                                <!-- IMAGEN -->
                                <div class="img-container">
                                    <img src="img/item24.png" class="card-img-top">
                                </div>

                                <div class="card-body text-center">
                                    <h6 class="mb-1">Blusa Niña Algodón Eleven</h6>

                                    <!-- RATING -->
                                    <div class="text-warning mb-2 small">
                                        ★★★★☆
                                    </div>

                                    <!-- PRECIO -->
                                    <p class="mb-1">
                                        <span class="text-muted text-decoration-line-through">S/ 69.90</span>
                                    </p>
                                    <p class="fw-bold text-dark fs-5">S/ 34.95</p>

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
                                <img src="img/item10-2.png" class="img-fluid rounded">
                            </div>

                            <!-- INFO -->
                            <div class="col-md-6">

                                <h4>Blusa Manga Larga</h4>

                                <!-- RATING -->
                                <div class="text-warning mb-2">
                                    ★★★★☆
                                </div>

                                <!-- PRECIO -->
                                <p class="mb-1">
                                    <span class="text-muted text-decoration-line-through">S/170</span>
                                </p>
                                <h4 class="text-dark">S/120</h4>

                                <!-- DESCRIPCIÓN -->
                                <p class="text-muted">
                                    Casaca urbana moderna, ideal para cualquier ocasión.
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
                                <img src="img/item16-2.png" class="img-fluid rounded">
                            </div>

                            <!-- INFO -->
                            <div class="col-md-6">

                                <h4>Top Asimétrico Fular Incluido - Acero</h4>

                                <!-- RATING -->
                                <div class="text-warning mb-2">
                                    ★★★★☆
                                </div>

                                <!-- PRECIO -->
                                <p class="mb-1">
                                    <span class="text-muted text-decoration-line-through">S/99</span>
                                </p>
                                <h4 class="text-dark">S/29.70</h4>

                                <!-- DESCRIPCIÓN -->
                                <p class="text-muted">
                                    Top con piezas delanteras asimetricas y fular. Fit. Regular fit.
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
