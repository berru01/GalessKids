<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>
            Nueva Imagen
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
              href="${pageContext.request.contextPath}/assets/css/imagenes_form.css">
    </head>
    <body>
        <jsp:include page="../includes/nav.jsp"/>

        <main class="main-content">
            <!-- TOPBAR -->
            <jsp:include page="../includes/top.jsp">

                <jsp:param
                    name="titulo"
                    value="Gestión de Imágenes"/>

                <jsp:param
                    name="modulo"
                    value="Imágenes"/>

            </jsp:include>

            <!-- CONTENIDO -->

            <div class="content-section">
                <div class="content-card">

                    <div class="card-header-custom">

                        <h5 class="card-title">
                            Nueva Imágen
                        </h5>

                    </div>

                    <div class="form-container">

                        <form
                            action="${pageContext.request.contextPath}/ImagenProductoServlet"
                            method="post"
                            enctype="multipart/form-data">

                            <input
                                type="hidden"
                                name="accion"
                                value="registrar">

                            <input
                                type="hidden"
                                name="idProducto"
                                value="${idProducto}">

                            <div class="form-group">

                                <label>
                                    Imagen
                                </label>

                                <input
                                    type="file"
                                    name="imagen"
                                    required>

                            </div>
                            <div class="form-buttons">

                                <button
                                    type="submit"
                                    class="action-btn">

                                    Guardar

                                </button>

                                <a
                                    href="${pageContext.request.contextPath}/ImagenProductoServlet?accion=listar&idProducto=${idProducto}"
                                    class="action-btn">

                                    Regresar

                                </a>
                            </div>

                        </form>
                    </div>

                </div>

            </div>
        </main>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

        <script src="${pageContext.request.contextPath}/assets/js/admin.js"></script>
    </body>
</html>
