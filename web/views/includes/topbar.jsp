<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c"
          uri="jakarta.tags.core"%>

<%@taglib prefix="fmt"
          uri="jakarta.tags.fmt"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Galess KiDs</title>

        <!-- Bootstrap -->
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">

        <!-- ICONOS -->
        <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons/font/bootstrap-icons.css" rel="stylesheet">

        <!-- CSS -->
        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/mystilo.css">
    </head>
    <body>
        <!--  HEADER -->
        <div class="container py-3 d-flex justify-content-between align-items-center">

            <!-- LOGO -->
            <h2 class="text-dark fw-bold">Galess KiDs</h2>

            <!--  BUSCADOR CON CATEGORÍAS -->
            <div class="buscador mx-4">

                <form action="${pageContext.request.contextPath}/InicioServlet"
                      method="get">

                    <input type="hidden"
                           name="accion"
                           value="buscar">

                    <div class="input-group">

                        <select name="categoria"
                                class="form-select categoria">

                            <option value="Todas">

                                Todas

                            </option>

                            <c:forEach items="${categorias}"
                                       var="cat">

                                <%--<option value="${cat.nombre}">

                                    ${cat.nombre}

                                </option>--%>
                                <option value="${cat.idCategoria}">
                                    ${cat.nombre}
                                </option>

                            </c:forEach>

                        </select>

                        <input type="text"
                               name="texto"
                               class="form-control buscador-input"
                               placeholder="Buscar productos...">

                        <button type="submit"
                                class="btn btn-warning px-4">

                            <i class="bi bi-search"></i>

                        </button>

                    </div>

                </form>

            </div>


            <!--  CARRITO -->
            <div class="d-flex align-items-center gap-2" onclick="location.href = '${pageContext.request.contextPath}/CarritoServlet'" style="cursor: pointer;">

                <c:set var="carrito"
                       value="${sessionScope.carrito}" />

                <div class="position-relative">

                    <i class="bi bi-cart fs-4"></i>

                    <span
                        id="cantidadCarrito"
                        class="badge bg-dark carrito-badge">

                        <c:choose>

                            <c:when test="${carrito != null}">

                                ${carrito.cantidadItems}

                            </c:when>

                            <c:otherwise>

                                0

                            </c:otherwise>

                        </c:choose>

                    </span>

                </div>

                <span
                    id="totalCarrito"
                    class="fw-bold">

                    S/

                    <c:choose>

                        <c:when test="${carrito != null}">

                            <fmt:formatNumber
                                value="${carrito.total}"
                                minFractionDigits="2"/>

                        </c:when>

                        <c:otherwise>

                            0.00

                        </c:otherwise>

                    </c:choose>

                </span>


            </div>

        </div>
    </body>
</html>
