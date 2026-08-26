<%--<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
      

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
    </body>
</html>--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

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
