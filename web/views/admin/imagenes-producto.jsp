<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>
            Imágenes del Producto
        </title>
        <!-- Bootstrap -->
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
              rel="stylesheet">

        <link rel="stylesheet"
              href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css">

        <link rel="stylesheet"
              href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">

        <!-- Layout -->
        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/nav.css">

        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/topbar.css">

        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/dashboard1.css">


        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/imagenes_producto.css">

    </head>
    <body>
        <jsp:include page="../includes/nav.jsp"/>

        <main class="main-content">
            <!-- TOPBAR -->
            <jsp:include page="../includes/top.jsp">

                <jsp:param
                    name="titulo"
                    value="Gestión de Imágenes del Producto"/>

                <jsp:param
                    name="modulo"
                    value="Imágenes"/>

            </jsp:include>

            <!-- CONTENIDO -->
            <div class="content-section">
                <div class="content-card">

                    <div class="card-header-custom">
                        <div>

                            <h5 class="card-title">
                                Imágenes del Producto
                            </h5>
                            <div class="card-subtitle">
                                Administración de imágenes del producto
                            </div>
                        </div>

                    </div>

                    <div class="marca-toolbar">
                        <a
                            href="${pageContext.request.contextPath}/ImagenProductoServlet?accion=nuevo&idProducto=${idProducto}"
                            class="action-btn">

                            Agregar Imagen

                        </a>


                        <div class="search-container">

                            <form
                                action="${pageContext.request.contextPath}/ImagenProductoServlet"
                                method="get">

                                <input
                                    type="hidden"
                                    name="accion"
                                    value="buscar">

                                <input
                                    type="text"
                                    name="nombre"
                                    placeholder="Buscar...">

                                <button
                                    type="submit"
                                    class="btn-buscar">

                                    <i class="fas fa-search"></i>

                                </button>

                                <a
                                    href="${pageContext.request.contextPath}/ImagenProductoServlet?accion=listar"
                                    class="btn-limpiar">

                                    Mostrar Todas

                                </a>


                                <a
                                    href="${pageContext.request.contextPath}/ProductoServlet?accion=listar"
                                    class="action-btn">

                                    Regresar
                                </a>

                            </form>

                        </div>
                    </div>

                    <div class="table-responsive">
                        <table class="table table-hover align-middle">
                            <thead>
                                <tr>
                                    <th>ID</th>
                                    <th>Imagen</th>
                                    <th>Ruta</th>
                                    <th>Acciones</th>

                                </tr>
                            </thead>

                            <tbody>
                                <c:forEach
                                    items="${listaImagenes}"
                                    var="img">

                                    <tr>

                                        <td>
                                            ${img.idImagen}
                                        </td>

                                        <td>

                                            <img
                                                src="${pageContext.request.contextPath}/uploads/${img.rutaImagen}"
                                                width="120">

                                        </td>

                                        <td>

                                            ${img.rutaImagen}

                                        </td>

                                        <td>
                                            <div class="acciones">

                                                <a
                                                    href="${pageContext.request.contextPath}/ImagenProductoServlet?accion=eliminar&idImagen=${img.idImagen}&idProducto=${idProducto}"
                                                    class="btn-eliminar"
                                                    onclick="return confirm('¿Desea eliminar la imagen?');">
                                                    <i class="fas fa-trash"></i>



                                                </a>
                                            </div>

                                        </td>

                                    </tr>

                                </c:forEach>

                            </tbody>

                        </table>

                    </div>
                </div>

            </div>
        </main>


        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

        <script src="${pageContext.request.contextPath}/assets/js/admin.js"></script>

    </body>
</html>
