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

        <title>

            Resultados de búsqueda

        </title>

        <meta name="viewport"
              content="width=device-width, initial-scale=1">

        <!-- Bootstrap -->

        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
              rel="stylesheet">

        <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css"
              rel="stylesheet">

        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/dropdown-usuario.css">

        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/mystilo.css">

        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/catalogo.css">

    </head>

    <body>

        <jsp:include page="../includes/header.jsp"/>

        <jsp:include page="../includes/topbar.jsp"/>

        <jsp:include page="../includes/navbar.jsp"/>

        <div class="container my-5">

            <!-- BREADCRUMB -->

            <nav class="mb-4">

                <ol class="breadcrumb">

                    <li class="breadcrumb-item">

                        <a href="${pageContext.request.contextPath}/InicioServlet">

                            Inicio

                        </a>

                    </li>

                    <li class="breadcrumb-item active">

                        Resultados

                    </li>

                </ol>

            </nav>

            <div class="row">

                <!-- FILTROS -->

                <%--<div class="col-lg-3 mb-4">

                    <div class="card shadow-sm">

                        <div class="card-body">

                            <h5 class="fw-bold mb-3">

                                <i class="bi bi-funnel"></i>

                                Filtros

                            </h5>

                            <hr>

                            <!-- Categorías -->

                            <h6 class="fw-bold">

                                Categorías

                            </h6>

                            <div class="mb-4">

                                <div class="form-check">

                                    <input class="form-check-input"
                                           type="radio"
                                           checked>

                                    <label class="form-check-label">

                                        Todas

                                    </label>

                                </div>

                                <c:forEach items="${categorias}"
                                           var="cat">

                                    <div class="form-check">

                                        <input class="form-check-input"
                                               type="radio">

                                        <label class="form-check-label">

                                            ${cat.nombre}

                                        </label>

                                    </div>

                                </c:forEach>

                            </div>

                            <!-- Marcas -->

                            <h6 class="fw-bold">

                                Marcas

                            </h6>

                            <div class="mb-4">

                                <c:forEach items="${marcas}"
                                           var="m">

                                    <div class="form-check">

                                        <input class="form-check-input"
                                               type="checkbox">

                                        <label class="form-check-label">

                                            ${m.nombre}

                                        </label>

                                    </div>

                                </c:forEach>

                            </div>

                            <!-- Precio -->

                            <h6 class="fw-bold">

                                Precio

                            </h6>

                            <input type="range"
                                   class="form-range">

                            <!-- Edad -->

                            <h6 class="fw-bold mt-4">

                                Edad

                            </h6>

                            <div class="form-check">

                                <input class="form-check-input"
                                       type="checkbox">

                                <label class="form-check-label">

                                    0 - 2 años

                                </label>

                            </div>

                            <div class="form-check">

                                <input class="form-check-input"
                                       type="checkbox">

                                <label class="form-check-label">

                                    3 - 5 años

                                </label>

                            </div>

                            <div class="form-check">

                                <input class="form-check-input"
                                       type="checkbox">

                                <label class="form-check-label">

                                    6 - 8 años

                                </label>

                            </div>

                        </div>

                    </div>

                </div>--%>
                <div class="col-lg-3 mb-4">

                    <%--<form action="${pageContext.request.contextPath}/InicioServlet"
                          method="GET">--%>
                    <form id="formFiltros"
                          action="${pageContext.request.contextPath}/InicioServlet"
                          method="GET">

                        <input type="hidden"
                               name="accion"
                               value="buscar">

                        <!-- Mantener el texto buscado -->
                        <input type="hidden"
                               name="texto"
                               value="${textoBusqueda}">

                        <div class="card shadow-sm">

                            <div class="card-body">

                                <h5 class="fw-bold mb-3">

                                    <i class="bi bi-funnel"></i>

                                    Filtros

                                </h5>

                                <hr>

                                <!-- ====================== -->
                                <!-- CATEGORIAS -->
                                <!-- ====================== -->

                                <h6 class="fw-bold">

                                    Categorías

                                </h6>

                                <div class="mb-4">

                                    <div class="form-check">

                                        <input
                                            class="form-check-input"
                                            type="radio"
                                            name="categoria"
                                            value="0"
                                            ${categoriaSeleccionada==0?'checked':''}>

                                        <label class="form-check-label">

                                            Todas

                                        </label>

                                    </div>

                                    <c:forEach
                                        items="${categorias}"
                                        var="cat">

                                        <div class="form-check">

                                            <input
                                                class="form-check-input"
                                                type="radio"
                                                name="categoria"
                                                value="${cat.idCategoria}"

                                                <c:if test="${categoriaSeleccionada==cat.idCategoria}">
                                                    checked
                                                </c:if>
                                                >

                                            <label class="form-check-label">

                                                ${cat.nombre}

                                            </label>

                                        </div>

                                    </c:forEach>

                                </div>

                                <!-- ====================== -->
                                <!-- MARCAS -->
                                <!-- ====================== -->

                                <h6 class="fw-bold">

                                    Marcas

                                </h6>

                                <div class="mb-4">

                                    <div class="form-check">

                                        <input
                                            class="form-check-input"
                                            type="radio"
                                            name="marca"
                                            value="0"
                                            ${marcaSeleccionada==0?'checked':''}>

                                        <label class="form-check-label">

                                            Todas

                                        </label>

                                    </div>

                                    <c:forEach
                                        items="${marcas}"
                                        var="m">

                                        <div class="form-check">

                                            <input
                                                class="form-check-input"
                                                type="radio"
                                                name="marca"
                                                value="${m.idMarca}"

                                                <c:if test="${marcaSeleccionada==m.idMarca}">
                                                    checked
                                                </c:if>
                                                >

                                            <label class="form-check-label">

                                                ${m.nombre}

                                            </label>

                                        </div>

                                    </c:forEach>

                                </div>

                                <%--<button
                                    class="btn btn-warning w-100">

                                    <i class="bi bi-search"></i>

                                    Aplicar filtros

                                </button>--%>

                                <div class="d-grid mt-3">

                                    <a href="${pageContext.request.contextPath}/InicioServlet?accion=buscar"
                                       class="btn btn-outline-secondary">

                                        <i class="bi bi-arrow-clockwise"></i>

                                        Limpiar filtros

                                    </a>

                                </div>
                                       
                                       

                            </div>

                        </div>

                    </form>

                </div>

                <!-- PRODUCTOS -->

                <div class="col-lg-9">

                    <div class="d-flex justify-content-between align-items-center mb-4">

                        <div>

                            <%--<h4 class="fw-bold">

                                Resultados

                            </h4>

                            <small class="text-muted">

                                ${productos.size()} productos encontrados

                            </small>--%>
                            <h3 class="titulo-resultados">

                                Resultados de búsqueda

                            </h3>

                            <p class="text-muted mb-0">

                                Búsqueda:

                                <strong>

                                    ${textoBusqueda}

                                </strong>

                            </p>

                            <p class="text-muted">

                                Se encontraron

                                <strong>

                                    ${productos.size()}

                                </strong>

                                producto(s).

                            </p>

                        </div>

                        <select class="form-select w-auto">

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

                    <div class="row">

                        <c:forEach items="${productos}"
                                   var="p">

                            <div class="col-lg-4 col-md-6 mb-4">

                                <div class="card producto-card h-100 shadow-sm">

                                    <img
                                        src="${pageContext.request.contextPath}/assets/img/${p.imagenPrincipal}"
                                        class="card-img-top producto-img">

                                    <div class="card-body d-flex flex-column">

                                        <small class="text-muted">

                                            ${p.categoria.nombre}

                                        </small>

                                        <h6 class="mt-2">

                                            ${p.nombre}

                                        </h6>

                                        <div class="mt-auto">

                                            <h4 class="precio">

                                                S/

                                                <fmt:formatNumber
                                                    value="${p.precioVenta}"
                                                    minFractionDigits="2"/>

                                            </h4>

                                            <a href="${pageContext.request.contextPath}/ProductoServlet?accion=detalle&id=${p.idProducto}"
                                               class="btn btn-warning w-100">

                                                Ver producto

                                            </a>

                                        </div>

                                    </div>

                                </div>

                            </div>

                        </c:forEach>

                    </div>

                </div>

            </div>

        </div>

        <jsp:include page="../includes/footer.jsp"/>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

        <script>

            document.addEventListener("DOMContentLoaded", function () {

                const formulario =
                        document.getElementById("formFiltros");

                // Todos los radios y checkboxes
                document.querySelectorAll(
                        "#formFiltros input[type=radio], #formFiltros input[type=checkbox]"
                        ).forEach(function (control) {

                    control.addEventListener(
                            "change",
                            function () {

                                formulario.submit();

                            });

                });

            });

        </script>

    </body>

</html>
