<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core"%>

<c:set
    var="editar"
    value="${cupon != null}" />

<!DOCTYPE html>
<html>
    <head>

        <meta http-equiv="Content-Type"
              content="text/html; charset=UTF-8">

        <title>
            ${editar ? 'Editar Cupón' : 'Nuevo Cupón'}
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

        <!-- Vista -->
        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/cupon_form.css">

    </head>

    <body>

        <jsp:include page="../includes/nav.jsp"/>

        <main class="main-content">

            <c:set var="esEdicion"
                   value="${editar != null}" />

            <jsp:include page="../includes/top.jsp">

                <jsp:param
                    name="titulo"
                    value="${esEdicion ? 'Editar Cupón' : 'Registrar Cupón'}"/>

                <jsp:param
                    name="modulo"
                    value="Cupones"/>

            </jsp:include>



            <div class="content-section">
                <div class="content-card">

                    <div class="card-header-custom">
                        <div>

                            <%--<h1>

                    <c:choose>

                        <c:when test="${editar}">
                            Editar Cupón
                        </c:when>

                        <c:otherwise>
                            Nuevo Cupón
                        </c:otherwise>

                    </c:choose>

                </h1>--%>

                            <h5 class="card-title">
                                Administración de cupones
                            </h5>

                            <div>
                            </div>

                            <div class="form-container">

                                <form
                                    action="${pageContext.request.contextPath}/CuponServlet"
                                    method="post">

                                    <input
                                        type="hidden"
                                        name="accion"
                                        value="${editar ? 'actualizar' : 'registrar'}">

                                    <c:if test="${editar}">

                                        <input
                                            type="hidden"
                                            name="idCupon"
                                            value="${cupon.idCupon}">

                                    </c:if>

                                    <div class="form-grid">

                                        <div class="form-group">

                                            <label>
                                                Código
                                            </label>

                                            <input
                                                type="text"
                                                name="codigo"
                                                value="${cupon.codigo}"
                                                required>

                                        </div>

                                        <div class="form-group">

                                            <label>
                                                Tipo de Descuento
                                            </label>

                                            <select
                                                name="tipoDescuento"
                                                required>

                                                <option value="">
                                                    Seleccionar
                                                </option>

                                                <option
                                                    value="PORCENTAJE"
                                                    ${cupon.tipoDescuento == 'PORCENTAJE' ? 'selected' : ''}>

                                                    PORCENTAJE

                                                </option>

                                                <option
                                                    value="MONTO"
                                                    ${cupon.tipoDescuento == 'MONTO' ? 'selected' : ''}>

                                                    MONTO

                                                </option>

                                            </select>

                                        </div>

                                        <div class="form-group">

                                            <label>
                                                Valor Descuento
                                            </label>

                                            <input
                                                type="number"
                                                step="0.01"
                                                min="0"
                                                name="valorDescuento"
                                                value="${cupon.valorDescuento}"
                                                required>

                                        </div>

                                        <div class="form-group">

                                            <label>
                                                Cantidad de Usos
                                            </label>

                                            <input
                                                type="number"
                                                min="1"
                                                name="cantidadUsos"
                                                value="${cupon.cantidadUsos}"
                                                required>

                                        </div>

                                        <div class="form-group">

                                            <label>
                                                Fecha Inicio
                                            </label>

                                            <input
                                                type="date"
                                                name="fechaInicio"
                                                value="${cupon.fechaInicio}"
                                                required>

                                        </div>

                                        <div class="form-group">

                                            <label>
                                                Fecha Fin
                                            </label>

                                            <input
                                                type="date"
                                                name="fechaFin"
                                                value="${cupon.fechaFin}"
                                                required>

                                        </div>

                                        <div class="form-group full-width">

                                            <label>
                                                Descripción
                                            </label>

                                            <textarea
                                                name="descripcion"
                                                rows="4">${cupon.descripcion}</textarea>

                                        </div>

                                        <c:if test="${editar}">

                                            <div class="form-group">

                                                <label>
                                                    Estado
                                                </label>

                                                <select
                                                    name="activo">

                                                    <option
                                                        value="true"
                                                        ${cupon.activo ? 'selected' : ''}>

                                                        Activo

                                                    </option>

                                                    <option
                                                        value="false"
                                                        ${!cupon.activo ? 'selected' : ''}>

                                                        Inactivo

                                                    </option>

                                                </select>

                                            </div>

                                            <div class="form-group">

                                                <label>
                                                    Usos Realizados
                                                </label>

                                                <input
                                                    type="number"
                                                    value="${cupon.usosRealizados}"
                                                    readonly>

                                            </div>

                                        </c:if>

                                    </div>

                                    <div class="form-buttons">

                                        <button
                                            type="submit"
                                            class="action-btn">

                                            <i class="fas fa-save"></i>

                                            Guardar

                                        </button>

                                        <a
                                            href="${pageContext.request.contextPath}/CuponServlet?accion=listar"
                                            class="action-btn">

                                            <i class="fas fa-arrow-left"></i>

                                            Volver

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