<%-- 
    Document   : mis-pedidos
    Created on : 12 jul. 2026, 10:35:49 p. m.
    Author     : joebe


<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>Hello World!</h1>
    </body>
</html>--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>

<html>

    <head>

        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <!--  PARA ADAPTAR A CUALQUIER DISPOSITIVO-->
        <meta name="viewport" content="width=device-width, initial-scale=1.0">

        <title>Mis pedidos</title>

        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
              rel="stylesheet">

        <link rel="stylesheet"
              href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css">

        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/index.css">

        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/mi-cuenta.css">

    </head>

    <body>

        <jsp:include page="../includes/header.jsp"/>

        <jsp:include page="../includes/topbar.jsp"/>

        <jsp:include page="../includes/navbar.jsp"/>

        <section class="container my-5">

            <div class="row">

                <!-- MENU -->
                  <!-- MENU -->

            <div class="col-lg-3">

                <div class="card shadow-sm border-0 rounded-4">

                    <div class="card-body">

                        <div class="text-center mb-4">

                            <i class="bi bi-person-circle fs-1 text-warning"></i>

                            <h5 class="mt-2">

                                ${cliente.nombres}

                            </h5>

                        </div>

                        <div class="list-group menu-cuenta">

                            <a href="${pageContext.request.contextPath}/MiCuentaServlet?accion=perfil"
                               class="list-group-item list-group-item-action active">

                                <i class="bi bi-person me-2"></i>

                                Mi Perfil

                            </a>

                            <a href="${pageContext.request.contextPath}/MiCuentaServlet?accion=pedidos"
                               class="list-group-item list-group-item-action">

                                <i class="bi bi-bag-check me-2"></i>

                                Mis Pedidos

                            </a>

                            <a href="${pageContext.request.contextPath}/MiCuentaServlet?accion=cambiarPassword"
                               class="list-group-item list-group-item-action">

                                <i class="bi bi-key me-2"></i>

                                Cambiar contraseña

                            </a>

                            <a href="${pageContext.request.contextPath}/MiCuentaServlet?accion=logout"
                               class="list-group-item list-group-item-action text-danger">

                                <i class="bi bi-box-arrow-right me-2"></i>

                                Cerrar sesión

                            </a>

                        </div>

                    </div>

                </div>

            </div>

                <%--<div class="col-lg-3">

                    <div class="card shadow-sm border-0 rounded-4">

                        <div class="card-body">

                            <div class="text-center mb-4">

                                <i class="bi bi-person-circle fs-1 text-warning"></i>

                                <h5>${cliente.nombres}</h5>

                            </div>

                            <div class="list-group menu-cuenta">

                                <a href="${pageContext.request.contextPath}/MiCuentaServlet?accion=perfil"
                                   class="list-group-item">

                                    Mi Perfil

                                </a>

                                <a href="${pageContext.request.contextPath}/MiCuentaServlet?accion=pedidos"
                                   class="list-group-item active">

                                    Mis Pedidos

                                </a>

                                <a href="${pageContext.request.contextPath}/MiCuentaServlet?accion=password"
                                   class="list-group-item">

                                    Cambiar contraseña

                                </a>

                                <a href="${pageContext.request.contextPath}/MiCuentaServlet?accion=logout"
                                   class="list-group-item text-danger">

                                    Cerrar sesión

                                </a>

                            </div>

                        </div>

                    </div>

                </div>--%>

                <!-- CONTENIDO -->

                <div class="col-lg-9">

                    <h2 class="fw-bold mb-4">

                        Mis pedidos

                    </h2>

                    <c:if test="${empty listaPedidos}">

                        <div class="alert alert-info">

                            Todavía no has realizado ninguna compra.

                        </div>

                    </c:if>

                    <c:forEach
                        items="${listaPedidos}"
                        var="p">

                        <div class="pedido-card">

                            <div>

                                <h5>

                                    Pedido #${p.idVenta}

                                </h5>

                                <small>

                                    ${p.fechaVenta}

                                </small>

                            </div>

                            <div>

                                <strong>

                                    S/. ${p.total}

                                </strong>

                            </div>

                            <div>

                                <span class="estado ${p.estadoPedido}">

                                    ${p.estadoPedido}

                                </span>

                            </div>

                            <div>

                                <a
                                    class="btn btn-warning"

                                    href="${pageContext.request.contextPath}/MiCuentaServlet?accion=pedido&id=${p.idVenta}">

                                    Ver detalle

                                </a>

                            </div>

                        </div>

                    </c:forEach>

                </div>

            </div>

        </section>

        <!--  FOOTER PRINCIPAL -->  

        <jsp:include page="../includes/footer.jsp"/>


        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>

    </body>

</html>