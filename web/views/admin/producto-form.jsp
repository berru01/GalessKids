<%--<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core"%>
<%@page isELIgnored="false"%>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">

        <title>Producto</title>

        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/dashboard.css">

        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/productos_form.css">

        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/sidebar.css">

        <link rel="stylesheet"
              href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
    </head>

    <body>

        <jsp:include page="../includes/sidebar.jsp"/>

        <c:set
            var="esEdicion"
            value="${productoEditar != null}" />

        <div class="main-content">

            <div class="dashboard-header">

                <h1>
                    ${esEdicion ? 'Editar Producto' : 'Registrar Producto'}
                </h1>

                <p>
                    Complete los datos del producto
                </p>

            </div>

            <div class="dashboard-card">

                <c:set var="esEdicion"
                       value="${productoEditar != null}" />

<%--validar dubplicados --%>
<%--<c:if test="${not empty mensajeError}">

                    <div class="mensaje-error">

                        ${mensajeError}

                    </div>

                </c:if>

                <form
                    action="${pageContext.request.contextPath}/ProductoServlet"
                    method="post"
                    enctype="multipart/form-data">

                    <input
                        type="hidden"
                        name="accion"
                        value="${esEdicion ? 'actualizar' : 'registrar'}">

                    <c:if test="${esEdicion}">
                        <input
                            type="hidden"
                            name="idProducto"
                            value="${productoEditar.idProducto}">
                    </c:if>

                    <!-- FILA 1 -->

                    <div class="form-row">

                        <div class="form-group">

                            <label>Código</label>

                            <input
                                type="text"
                                name="codigo"
                                value="${productoEditar.codigo}"
                                required>

                        </div>

                        <div class="form-group">

                            <label>Nombre</label>

                            <input
                                type="text"
                                name="nombre"
                                value="${productoEditar.nombre}"
                                required>

                        </div>

                    </div>

                    <!-- FILA 2 -->

                    <div class="form-row">

                        <div class="form-group">

                            <label>Categoría</label>

                            <select
                                name="idCategoria"
                                required>

                                <option value="">
                                    Seleccione
                                </option>

                                <c:forEach
                                    items="${listaCategorias}"
                                    var="cat">

                                    <option
                                        value="${cat.idCategoria}"
                                        ${esEdicion && productoEditar.categoria.idCategoria == cat.idCategoria ? 'selected' : ''}>

                                        ${cat.nombre}

                                    </option>

                                </c:forEach>

                            </select>

                        </div>

                        <div class="form-group">

                            <label>Marca</label>

                            <select
                                name="idMarca"
                                required>

                                <option value="">
                                    Seleccione
                                </option>

                                <c:forEach
                                    items="${listaMarcas}"
                                    var="marca">

                                    <option
                                        value="${marca.idMarca}"
                                        ${esEdicion && productoEditar.marca.idMarca == marca.idMarca ? 'selected' : ''}>

                                        ${marca.nombre}

                                    </option>

                                </c:forEach>

                            </select>

                        </div>

                    </div>

                    <!-- FILA 3 -->

                    <div class="form-row">

                        <div class="form-group">

                            <label>Peso (Kg)</label>

                            <input
                                type="number"
                                step="0.01"
                                name="peso"
                                value="${productoEditar.peso}">

                        </div>

                        <div class="form-group">

                            <label>Edad Recomendada</label>

                            <input
                                type="text"
                                name="edadRecomendada"
                                placeholder="2-4 años"
                                value="${productoEditar.edadRecomendada}">

                        </div>

                    </div>

                    <!-- FILA 4 -->

                    <div class="form-row">

                        <div class="form-group">

                            <label>Precio Compra</label>

                            <input
                                type="number"
                                step="0.01"
                                name="precioCompra"
                                value="${productoEditar.precioCompra}"
                                required>

                        </div>

                        <div class="form-group">

                            <label>Precio Venta</label>

                            <input
                                type="number"
                                step="0.01"
                                name="precioVenta"
                                value="${productoEditar.precioVenta}"
                                required>

                        </div>

                    </div>

                    <!-- DESCRIPCIÓN -->

                    <div class="form-group">

                        <label>Descripción</label>

                        <textarea
                            name="descripcion"
                            rows="5">${productoEditar.descripcion}</textarea>

                    </div>

                    <!-- IMAGEN -->

                    <div class="form-group">

                        <label>Imagen Principal</label>

<%--<input NUEVO IMAGENES ABAJO
    type="text"
    name="imagenPrincipal"
    value="${productoEditar.imagenPrincipal}"
    placeholder="nombre-imagen.jpg"> --%>
<%--<input
    type="file"
    name="imagenPrincipal"
    accept="image/*">

                    </div>

                    <button
                        type="submit"
                        class="action-btn">

                        <i class="fas fa-save"></i>
                        Guardar Producto

                    </button>

                    <a
                        href="${pageContext.request.contextPath}/ProductoServlet?accion=listar"
                        class="action-btn">

                        Regresar

                    </a>

                </form>

            </div>

        </div>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
        <script src="${pageContext.request.contextPath}/assets/js/admin.js"></script>

    </body>
</html>--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core"%>
<%@page isELIgnored="false"%>

<!DOCTYPE html>
<html>

    <head>

        <meta charset="UTF-8">

        <title>Producto</title>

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

        <!-- Vista -->
        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/productos_form_1.css">

    </head>

    <body>

        <jsp:include page="../includes/nav.jsp"/>

        <main class="main-content">

            <c:set var="esEdicion"
                   value="${productoEditar != null}" />

            <jsp:include page="../includes/top.jsp">

                <jsp:param
                    name="titulo"
                    value="${esEdicion ? 'Editar Producto' : 'Registrar Producto'}"/>

                <jsp:param
                    name="modulo"
                    value="Productos"/>

            </jsp:include>

            <div class="content-section">

                <div class="content-card">

                    <div class="card-header-custom">

                        <div>

                            <h5 class="card-title">

                                ${esEdicion ? 'Editar Producto' : 'Registrar Producto'}

                            </h5>

                            <div class="card-subtitle">

                                Complete los datos del producto

                            </div>

                        </div>

                    </div>

                    <div class="form-container">

                        <c:if test="${not empty mensajeError}">

                            <div class="mensaje-error">

                                ${mensajeError}

                            </div>

                        </c:if>
                        <form
                            action="${pageContext.request.contextPath}/ProductoServlet"
                            method="post"
                            enctype="multipart/form-data">
                            

                    <input
                        type="hidden"
                        name="accion"
                        value="${esEdicion ? 'actualizar' : 'registrar'}">

                    <c:if test="${esEdicion}">
                        <input
                            type="hidden"
                            name="idProducto"
                            value="${productoEditar.idProducto}">
                    </c:if>

                    <!-- FILA 1 -->

                    <div class="form-row">

                        <div class="form-group">

                            <label>Código</label>

                            <input
                                type="text"
                                name="codigo"
                                value="${productoEditar.codigo}"
                                required>

                        </div>

                        <div class="form-group">

                            <label>Nombre</label>

                            <input
                                type="text"
                                name="nombre"
                                value="${productoEditar.nombre}"
                                required>

                        </div>

                    </div>

                    <!-- FILA 2 -->

                    <div class="form-row">

                        <div class="form-group">

                            <label>Categoría</label>

                            <select
                                name="idCategoria"
                                required>

                                <option value="">
                                    Seleccione
                                </option>

                                <c:forEach
                                    items="${listaCategorias}"
                                    var="cat">

                                    <option
                                        value="${cat.idCategoria}"
                                        ${esEdicion && productoEditar.categoria.idCategoria == cat.idCategoria ? 'selected' : ''}>

                                        ${cat.nombre}

                                    </option>

                                </c:forEach>

                            </select>

                        </div>

                        <div class="form-group">

                            <label>Marca</label>

                            <select
                                name="idMarca"
                                required>

                                <option value="">
                                    Seleccione
                                </option>

                                <c:forEach
                                    items="${listaMarcas}"
                                    var="marca">

                                    <option
                                        value="${marca.idMarca}"
                                        ${esEdicion && productoEditar.marca.idMarca == marca.idMarca ? 'selected' : ''}>

                                        ${marca.nombre}

                                    </option>

                                </c:forEach>

                            </select>

                        </div>

                    </div>

                    <!-- FILA 3 -->

                    <div class="form-row">

                        <div class="form-group">

                            <label>Peso (Kg)</label>

                            <input
                                type="number"
                                step="0.01"
                                name="peso"
                                value="${productoEditar.peso}">

                        </div>

                        <div class="form-group">

                            <label>Edad Recomendada</label>

                            <input
                                type="text"
                                name="edadRecomendada"
                                placeholder="2-4 años"
                                value="${productoEditar.edadRecomendada}">

                        </div>

                    </div>

                    <!-- FILA 4 -->

                    <div class="form-row">

                        <div class="form-group">

                            <label>Precio Compra</label>

                            <input
                                type="number"
                                step="0.01"
                                name="precioCompra"
                                value="${productoEditar.precioCompra}"
                                required>

                        </div>

                        <div class="form-group">

                            <label>Precio Venta</label>

                            <input
                                type="number"
                                step="0.01"
                                name="precioVenta"
                                value="${productoEditar.precioVenta}"
                                required>

                        </div>

                    </div>

                    <!-- DESCRIPCIÓN -->

                    <div class="form-group">

                        <label>Descripción</label>

                        <textarea
                            name="descripcion"
                            rows="5">${productoEditar.descripcion}</textarea>

                    </div>

                    <!-- IMAGEN -->

                    <div class="form-group">

                        <label>Imagen Principal</label>

                        <%--<input NUEVO IMAGENES ABAJO
                            type="text"
                            name="imagenPrincipal"
                            value="${productoEditar.imagenPrincipal}"
                            placeholder="nombre-imagen.jpg"> --%>
                        <input
                            type="file"
                            name="imagenPrincipal"
                            accept="image/*">

                    </div>

                    <div class="form-buttons">

                                <button
                                    type="submit"
                                    class="action-btn">

                                    <i class="fas fa-save"></i>
                                    Guardar Producto

                                </button>

                                <a
                                    href="${pageContext.request.contextPath}/ProductoServlet?accion=listar"
                                    class="btn-cancelar">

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
        <script src="${pageContext.request.contextPath}/assets/js/fullscreen.js"></script>

    </body>

</html>