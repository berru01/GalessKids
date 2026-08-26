<%-- 
    Document   : pedido-ver
    Created on : 12 jul. 2026, 1:20:11 a. m.
    Author     : joebe
--%>

<%--<%@page contentType="text/html" pageEncoding="UTF-8"%>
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

        <meta charset="UTF-8">
        <!--  PARA ADAPTAR A CUALQUIER DISPOSITIVO-->
        <meta name="viewport" content="width=device-width, initial-scale=1.0">

        <title>Detalle del Pedido</title>

        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
              rel="stylesheet">

        <link rel="stylesheet"
              href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css">

        <link rel="stylesheet"
              href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">

        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/nav.css">

        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/topbar.css">

        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/dashboard1.css">

        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/pedido_ver.css">
        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/p.css">

    </head>

    <body>

        <jsp:include page="../includes/nav.jsp"/>






        <main class="main-content">

            <jsp:include page="../includes/top.jsp">

                <jsp:param
                    name="titulo"
                    value="Detalle del Pedido"/>

                <jsp:param
                    name="modulo"
                    value="Pedidos"/>

            </jsp:include>


            <%-- NUEVO--%>
            <c:if test="${param.ok==1}">

                <div class="alert alert-success">

                    Estado actualizado correctamente.

                </div>

            </c:if>

            <c:if test="${param.error==1}">

                <div class="alert alert-danger">

                    No fue posible actualizar el estado.

                </div>

            </c:if>
            <%-- FIN NUEVO--%>


            <div class="content-section">

                <div class="content-card">

                    <div class="card-header-custom">

                        <div>

                            <h5 class="card-title">

                                Pedido Web #${pedido.idVenta}

                            </h5>

                            <div class="card-subtitle">

                                Seguimiento y administración del pedido

                            </div>

                        </div>

                    </div>


                    <div class="row">

                        <div class="col-lg-6">

                            <div class="info-card">

                                <h5>

                                    <i class="bi bi-person-circle"></i>

                                    Cliente

                                </h5>

                                <hr>

                                <%--<p>

                                    <strong>Nombre:</strong>

                                    ${pedido.cliente.nombres}
                                    ${pedido.cliente.apellidos}

                                </p>

                                <p>

                                    <strong>Correo:</strong>

                                    ${pedido.cliente.email}

                                </p>

                                <p>

                                    <strong>Teléfono:</strong>

                                    ${pedido.cliente.telefono}

                                </p>

                                <p>

                                    <strong>Dirección:</strong>

                                    ${pedido.cliente.direccion}

                                </p>--%>
                                <p>
                                    <i class="bi bi-person-fill"></i>
                                    <strong>Nombre:</strong>
                                    ${pedido.cliente.nombres}
                                    ${pedido.cliente.apellidos}
                                </p>

                                <p>
                                    <i class="bi bi-envelope-fill"></i>
                                    <strong>Correo:</strong>
                                    ${pedido.cliente.email}
                                </p>

                                <p>
                                    <i class="bi bi-telephone-fill"></i>
                                    <strong>Teléfono:</strong>
                                    ${pedido.cliente.telefono}
                                </p>

                                <p>
                                    <i class="bi bi-geo-alt-fill"></i>
                                    <strong>Dirección:</strong>
                                    ${pedido.cliente.direccion}
                                </p>

                            </div>

                        </div>



                        <div class="col-lg-6">

                            <div class="info-card">

                                <h5>

                                    <i class="bi bi-receipt"></i>

                                    Pedido

                                </h5>

                                <hr>

                                <p>

                                    <strong>N° Pedido:</strong>

                                    ${pedido.idVenta}

                                </p>

                                <p>

                                    <strong>Fecha:</strong>

                                    ${pedido.fechaVenta}

                                </p>

                                <p>

                                    <strong>Comprobante:</strong>

                                    ${pedido.tipoComprobante}

                                    ${pedido.numeroComprobante}

                                </p>

                                <p>

                                    <strong>Método Pago:</strong>

                                    ${pedido.metodoPago.nombre}

                                </p>

                                <p>

                                    <strong>Estado Pago:</strong>

                                    ${pedido.estado}

                                </p>

                            </div>

                        </div>

                    </div>


                    <%--<div class="timeline-card">

                        <h5>

                            <i class="bi bi-truck"></i>

                            Seguimiento del pedido

                        </h5>

                        <hr>

                        <div class="pedido-timeline">

                            <div class="timeline-item ${pedido.estadoPedido=='PENDIENTE' ? 'active' : ''}">

                                <div class="circle"></div>

                                <span>Pendiente</span>

                            </div>

                            <div class="line"></div>

                            <div class="timeline-item ${pedido.estadoPedido=='CONFIRMADO' ? 'active' : ''}">

                                <div class="circle"></div>

                                <span>Confirmado</span>

                            </div>

                            <div class="line"></div>

                            <div class="timeline-item ${pedido.estadoPedido=='PREPARANDO' ? 'active' : ''}">

                                <div class="circle"></div>

                                <span>Preparando</span>

                            </div>

                            <div class="line"></div>

                            <div class="timeline-item ${pedido.estadoPedido=='ENVIADO' ? 'active' : ''}">

                                <div class="circle"></div>

                                <span>Enviado</span>

                            </div>

                            <div class="line"></div>

                            <div class="timeline-item ${pedido.estadoPedido=='ENTREGADO' ? 'active' : ''}">

                                <div class="circle"></div>

                                <span>Entregado</span>

                            </div>

                        </div>

                    </div>--%>
                    <div class="timeline-card">

                        <h5>
                            <i class="bi bi-truck"></i>
                            Seguimiento del pedido
                        </h5>

                        <hr>

                        <div class="pedido-timeline">

                            <div class="timeline-item ${pedido.estadoPedido=='PENDIENTE' ? 'active' : ''}">
                                <div class="circle">
                                    <i class="bi bi-cart-check"></i>
                                </div>

                                <h6>Pendiente</h6>

                                <small>
                                    Pedido recibido
                                </small>
                            </div>

                            <div class="line"></div>

                            <div class="timeline-item ${pedido.estadoPedido=='CONFIRMADO' ? 'active' : ''}">
                                <div class="circle">
                                    <i class="bi bi-check-circle"></i>
                                </div>

                                <h6>Confirmado</h6>

                                <small>
                                    Pago confirmado
                                </small>
                            </div>

                            <div class="line"></div>

                            <div class="timeline-item ${pedido.estadoPedido=='PREPARANDO' ? 'active' : ''}">
                                <div class="circle">
                                    <i class="bi bi-box-seam"></i>
                                </div>

                                <h6>Preparando</h6>

                                <small>
                                    Empacando pedido
                                </small>
                            </div>

                            <div class="line"></div>

                            <div class="timeline-item ${pedido.estadoPedido=='ENVIADO' ? 'active' : ''}">
                                <div class="circle">
                                    <i class="bi bi-truck"></i>
                                </div>

                                <h6>Enviado</h6>

                                <small>
                                    En camino
                                </small>
                            </div>

                            <div class="line"></div>

                            <div class="timeline-item ${pedido.estadoPedido=='ENTREGADO' ? 'active' : ''}">
                                <div class="circle">
                                    <i class="bi bi-house-check"></i>
                                </div>

                                <h6>Entregado</h6>

                                <small>
                                    Pedido recibido
                                </small>
                            </div>

                        </div>

                    </div>

                    <%--NUEVO--%>        




                    <div class="admin-card">

                        <h5>

                            <i class="bi bi-gear-fill"></i>

                            Administración del pedido

                        </h5>

                        <hr>

                        <form
                            action="${pageContext.request.contextPath}/PedidoServlet"
                            method="post">

                            <input
                                type="hidden"
                                name="accion"
                                value="cambiarEstado">

                            <input
                                type="hidden"
                                name="idVenta"
                                value="${pedido.idVenta}">

                            <div class="row">

                                <div class="col-md-6">

                                    <label class="form-label">

                                        Estado del pedido

                                    </label>

                                    <select
                                        class="form-select"
                                        name="estadoPedido">

                                        <option value="PENDIENTE"
                                                ${pedido.estadoPedido=='PENDIENTE'?'selected':''}>

                                            Pendiente

                                        </option>

                                        <option value="CONFIRMADO"
                                                ${pedido.estadoPedido=='CONFIRMADO'?'selected':''}>

                                            Confirmado

                                        </option>

                                        <option value="PREPARANDO"
                                                ${pedido.estadoPedido=='PREPARANDO'?'selected':''}>

                                            Preparando

                                        </option>

                                        <option value="ENVIADO"
                                                ${pedido.estadoPedido=='ENVIADO'?'selected':''}>

                                            Enviado

                                        </option>

                                        <option value="ENTREGADO"
                                                ${pedido.estadoPedido=='ENTREGADO'?'selected':''}>

                                            Entregado

                                        </option>

                                        <option value="CANCELADO"
                                                ${pedido.estadoPedido=='CANCELADO'?'selected':''}>

                                            Cancelado

                                        </option>

                                    </select>

                                </div>

                                <div class="col-md-6">

                                    <label class="form-label">

                                        Observación

                                    </label>

                                    <textarea
                                        class="form-control"
                                        rows="3"
                                        placeholder="Observación del pedido..."></textarea>

                                </div>

                            </div>

                            <div class="mt-4 text-end">

                                <button
                                    class="btn btn-warning">

                                    <i class="bi bi-arrow-repeat"></i>

                                    Actualizar Estado

                                </button>
                                
                                <a
                                    href="${pageContext.request.contextPath}/PedidoServlet"
                                    class="action-btn">

                                    <i class="fas fa-arrow-left"></i>

                                    Volver

                                </a>

                            </div>
                                                
                                                

                        </form>

                    </div></div>
            </div>
        </main>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

        <script src="${pageContext.request.contextPath}/assets/js/admin.js"></script>

        <script src="${pageContext.request.contextPath}/assets/js/fullscreen.js"></script>
    </body>
</html>     
