<%-- 
    Document   : destacados
    Created on : 9 jul. 2026, 11:34:26 p. m.
    Author     : joebe
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <%--<section class="container mt-5">

    <h2 class="text-center mb-4">

        Productos Destacados

    </h2>

    <div class="row">

        <!-- Después este bloque se reemplazará por un c:forEach -->

    </div>

</section>--%>
        <section class="container mt-5">

    <h2 class="text-center mb-4">

        Productos Destacados

    </h2>

    <div class="row">

        <c:forEach
            items="${productosDestacados}"
            var="p">

            <div class="col-lg-3 col-md-4 col-sm-6 mb-4">

                <div class="card h-100 shadow-sm">

                    <img
                        src="${pageContext.request.contextPath}/${p.imagenPrincipal}"
                        class="card-img-top"
                        alt="${p.nombre}"
                        style="
                        height:250px;
                        object-fit:cover;">

                    <div class="card-body">

                        <small class="text-muted">

                            ${p.categoria.nombre}

                        </small>

                        <h5 class="card-title mt-2">

                            ${p.nombre}

                        </h5>

                        <h4 class="text-primary">

                            S/. ${p.precioVenta}

                        </h4>

                    </div>

                    <div class="card-footer bg-white border-0">

                        <a
                            href="${pageContext.request.contextPath}/ProductoWebServlet?accion=detalle&id=${p.idProducto}"
                            class="btn btn-primary w-100">

                            Ver producto

                        </a>

                    </div>

                </div>

            </div>

        </c:forEach>

    </div>

</section>
    </body>
</html>
