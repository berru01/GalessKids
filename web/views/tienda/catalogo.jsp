<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core"%>
<%@taglib prefix="fmt" uri="jakarta.tags.fmt"%>

<!DOCTYPE html>
<html>

    <head>

        <meta charset="UTF-8">

        <title>Catálogo | Galess KiDs</title>

        <meta name="viewport"
              content="width=device-width, initial-scale=1">

        <!-- Bootstrap -->

        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
              rel="stylesheet">

        <link rel="stylesheet"
              href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css">

        <!-- CSS -->

        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/index.css">

        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/catalogo-producto.css">

    </head>

    <body>

        <jsp:include page="../includes/header.jsp"/>

        <jsp:include page="../includes/topbar.jsp"/>

        <jsp:include page="../includes/navbar.jsp"/>

        <!-- CABECERA -->

        <section class="catalogo-banner">

            <div class="container">

                <h1>

                    Catálogo

                </h1>

                <p>

                    Descubre nuestra colección para niños y bebés.

                </p>

            </div>

        </section>

        <!-- CONTENIDO -->

        <section class="container py-5">

            <div class="row">

                <!-- FILTROS -->

                <aside class="col-lg-3 mb-4">

                    <!-- aquí irán los filtros -->
                    <div class="card filtro-card">

                        <div class="card-body">

                            <h5 class="fw-bold">

                                <i class="bi bi-funnel"></i>

                                Filtros

                            </h5>

                            <hr>

                            <!-- Categorías -->

                            <!-- Marcas -->

                            <!-- Precio -->

                            <!-- Edad -->

                            <!-- Color -->

                            <!-- Talla -->

                        </div>

                    </div>

                </aside>

                <!-- PRODUCTOS -->

                <main class="col-lg-9">

                    <!-- aquí irán los productos -->
                    <div class="productos-header">

                        <div>

                            <h3 class="mb-0">

                                Productos

                            </h3>

                            <small class="text-muted">

                                ${productos.size()} productos encontrados

                            </small>

                        </div>

                        <div>

                            <select class="form-select">

                                <option>

                                    Más recientes

                                </option>

                                <option>

                                    Precio menor

                                </option>

                                <option>

                                    Precio mayor

                                </option>

                                <option>

                                    Nombre A-Z

                                </option>

                            </select>

                        </div>

                    </div>

                    <div class="productos-grid">

                        <!-- tarjetas -->
                        <c:forEach
                            items="${productos}"
                            var="p">

                            <!-- tarjeta -->
                            <c:choose>

                                <c:when test="${not empty productos}">

                                    <c:forEach items="${productos}"
                                               var="p">

                                        <div class="producto-card">

                                            <div class="card h-100 shadow-sm border-0">

                                                <!-- Imagen -->

                                                <a href="${pageContext.request.contextPath}/ProductoServlet?accion=detalle&id=${p.idProducto}">

                                                    <img
                                                        src="${pageContext.request.contextPath}/assets/img/${p.imagenPrincipal}"
                                                        class="card-img-top producto-imagen"
                                                        alt="${p.nombre}">
                                                    
                                                    
                                                    

                                                </a>

                                                <div class="card-body d-flex flex-column">

                                                    <!-- Marca -->

                                                    <small class="text-muted">

                                                        ${p.marca.nombre}

                                                    </small>

                                                    <!-- Nombre -->

                                                    <h6 class="mt-2">

                                                        ${p.nombre}

                                                    </h6>

                                                    <!-- Edad -->

                                                    <small class="text-secondary mb-3">

                                                        ${p.edadRecomendada}

                                                    </small>

                                                    <!-- Precio -->

                                                    <h5 class="text-warning fw-bold mt-auto">

                                                        S/

                                                        <fmt:formatNumber
                                                            value="${p.precioVenta}"
                                                            minFractionDigits="2"/>

                                                    </h5>

                                                    <!-- Botón -->

                                                    <a href="${pageContext.request.contextPath}/ProductoServlet?accion=detalle&id=${p.idProducto}"
                                                       class="btn btn-warning mt-3">

                                                        <i class="bi bi-eye"></i>

                                                        Ver detalle

                                                    </a>

                                                </div>

                                            </div>

                                        </div>

                                    </c:forEach>

                                </c:when>

                                <c:otherwise>

                                    <div class="col-12">

                                        <div class="alert alert-warning">

                                            <i class="bi bi-exclamation-circle"></i>

                                            No se encontraron productos.

                                        </div>

                                    </div>

                                </c:otherwise>

                            </c:choose>




                        </c:forEach>

                    </div>

                </main>

            </div>

        </section>

        <jsp:include page="../includes/footer.jsp"/>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

    </body>

</html>