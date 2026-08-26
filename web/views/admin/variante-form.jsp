<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core"%>
<%@page isELIgnored="false"%>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Variante de Producto</title>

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
              href="${pageContext.request.contextPath}/assets/css/variantes_form_1.css">


    </head>
    <body>


        <jsp:include page="../includes/nav.jsp"/>
        <main class="main-content">
            <jsp:include page="../includes/top.jsp">

                <jsp:param
                    name="titulo"
                    value="Gestión de Variantes de Productos"/>

                <jsp:param
                    name="modulo"
                    value="Variantes"/>

            </jsp:include>

            <%--<c:set var="esEdicion"
                   value="${varianteEditar != null}" />

            <jsp:include page="../includes/top.jsp">

                <jsp:param
                    name="titulo"
                    value="${esEdicion ? 'Editar Variante' : 'Registrar Variante'}"/>

                <jsp:param
                    name="modulo"
                    value="Variantes"/>

            </jsp:include>--%>

            <c:choose>

                <c:when test="${varianteEditar != null}">
                    Editar Variante
                </c:when>

                <c:otherwise>
                    Nueva Variante
                </c:otherwise>

            </c:choose>


            <div class="content-section">
                <div class="content-card">

                    <div class="card-header-custom">

                        <div>

                            <h5 class="card-title">

                                ${esEdicion ? 'Editar Variante' : 'Registrar Variante'}

                            </h5>

                            <div class="card-subtitle">

                                Complete los datos del producto

                            </div>

                        </div>


                    </div>

                    <div class="form-container">

                        <c:if test="${mensajeError != null}">

                            <div class="alert-error">

                                ${mensajeError}

                            </div>

                        </c:if>



                        <%--<form
                        action="${pageContext.request.contextPath}/ProductoVarianteServlet"
                        method="post"
                        enctype="multipart/form-data">--%>
                        <form
                            action="${pageContext.request.contextPath}/ProductoVarianteServlet"
                            method="post">


                            <c:choose>

                                <c:when test="${varianteEditar != null}">

                                    <input
                                        type="hidden"
                                        name="accion"
                                        value="actualizar">

                                    <input
                                        type="hidden"
                                        name="idVariante"
                                        value="${varianteEditar.idVariante}">

                                </c:when>

                                <c:otherwise>

                                    <input
                                        type="hidden"
                                        name="accion"
                                        value="registrar">

                                </c:otherwise>

                            </c:choose>

                            <!-- PRODUCTO -->

                            <div class="form-group">

                                <label>Producto</label>

                                <select
                                    name="idProducto"
                                    required>

                                    <option value="">
                                        Seleccione
                                    </option>

                                    <c:forEach
                                        items="${listaProductos}"
                                        var="p">

                                        <option
                                            value="${p.idProducto}"
                                            ${varianteEditar.producto.idProducto == p.idProducto ? 'selected' : ''}>

                                            ${p.nombre}

                                        </option>

                                    </c:forEach>

                                </select>

                            </div>

                            <!-- TALLA -->

                            <div class="form-group">

                                <label>Talla</label>

                                <select
                                    name="idTalla"
                                    required>

                                    <option value="">
                                        Seleccione
                                    </option>

                                    <c:forEach
                                        items="${listaTallas}"
                                        var="t">

                                        <option
                                            value="${t.idTalla}"
                                            ${varianteEditar.talla.idTalla == t.idTalla ? 'selected' : ''}>

                                            ${t.nombre}

                                        </option>

                                    </c:forEach>

                                </select>

                            </div>

                            <!-- COLOR -->

                            <div class="form-group">

                                <label>Color</label>

                                <select
                                    name="idColor"
                                    required>

                                    <option value="">
                                        Seleccione
                                    </option>

                                    <c:forEach
                                        items="${listaColores}"
                                        var="c">

                                        <option
                                            value="${c.idColor}"
                                            ${varianteEditar.color.idColor == c.idColor ? 'selected' : ''}>

                                            ${c.nombre}

                                        </option>

                                    </c:forEach>

                                </select>

                            </div>

                            <!-- STOCK -->

                            <div class="form-group">

                                <label>Stock</label>

                                <input
                                    type="number"
                                    name="stock"
                                    min="0"
                                    value="${varianteEditar.stock}"
                                    required>

                            </div>


                            <div class="form-buttons">

                                <button
                                    type="submit"
                                    class="action-btn">

                                    <i class="fas fa-save"></i>
                                    Guardar

                                </button>

                                <a
                                    href="${pageContext.request.contextPath}/ProductoVarianteServlet?accion=listar"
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

    </body>
</html>
