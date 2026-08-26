
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">

        <!--  PARA ADAPTAR A CUALQUIER DISPOSITIVO-->
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Mis Pedidos</title>




        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/cliente.css">

        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/mystilo.css">

        <link rel="stylesheet"
              href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css">



        <!-- Bootstrap -->
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

        <!-- Bootstrap Icons -->
        <link rel="stylesheet"
              href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">

    </head>
    <body>
        <jsp:include page="../includes/header.jsp"/>
        <jsp:include page="../includes/topbar.jsp"/>
        <jsp:include page="../includes/navbar.jsp"/>

        <!--  CONTENIDO -->




        <div class="container">

            <!-- PANEL CLIENTE -->

            <div class="cuenta-header">

                <div class="row align-items-center">

                    <div class="col-md-2 text-center">
                        <div class="avatar">
                            <i class="bi bi-person-fill"></i>
                        </div>
                    </div>

                    <div class="col-md-10">
                        <h2>Bienvenido:
                            ${cliente.nombres}
                        </h2>
                            <h3>${cliente.apellidos}</h3>
                            <h3>${cliente.dni}</h3>
                            <h3>${cliente.telefono}</h3>
                            <h3>${cliente.direccion}</h3>
                            <h3>${cliente.email}</h3>
                            

                        <p class="mb-0">
                            Bienvenido a tu panel de cliente.
                            Aquí puedes revisar tus pedidos,
                            compras y estado de envíos.
                        </p>
                    </div>

                </div>

            </div>

            <%-- CARRITO--%>   

            <div class="container mt-5">

                <h3 class="mb-4"><i class="bi bi-cart"></i> Carrito de compras</h3>

                <div class="row">

                    <!--  TABLA -->
                    <div class="col-md-8">

                        <div class="table-responsive">
                            <table class="table align-middle">

                                <thead class="table-dark">
                                    <tr>
                                        <th>Producto</th>
                                        <th>Precio</th>
                                        <th>Cantidad</th>
                                        <th>Subtotal</th>
                                        <th></th>
                                    </tr>
                                </thead>

                                <tbody>

                                    <!-- PRODUCTO -->
                                    <tr>
                                        <td class="d-flex align-items-center">
                                            <img src="../../assets/img/cart1.png" class="me-3">
                                            <span>Casaca Niña Eleven</span>
                                        </td>

                                        <td>S/ 48.93</td>

                                        <td>
                                            <input type="number" class="form-control w-50" value="1">
                                        </td>

                                        <td>S/ 48.93</td>

                                        <td>
                                            <button class="btn btn-danger btn-sm" onclick="eliminarFila(this)">
                                                <i class="bi bi-trash"></i>
                                            </button>
                                        </td>
                                    </tr>

                                    <tr>
                                        <td class="d-flex align-items-center">
                                            <img src="../../assets/img/cart2.png" class="me-3">
                                            <span>Polera Casual Infant Niña Celeste</span>
                                        </td>

                                        <td>S/ 59.40</td>

                                        <td>
                                            <input type="number" class="form-control w-50" value="2">
                                        </td>

                                        <td>S/ 118.00</td>

                                        <td>
                                            <button class="btn btn-danger btn-sm" onclick="eliminarFila(this)">
                                                <i class="bi bi-trash"></i>
                                            </button>
                                        </td>
                                    </tr>

                                </tbody>

                            </table>
                        </div>

                        <!-- BOTONES -->
                        <div class="d-flex justify-content-between">
                            <a href="${pageContext.request.contextPath}/index.jsp" class="btn btn-outline-dark">
                                <i class="bi bi-arrow-left"></i> Seguir comprando
                            </a>

                            <button class="btn btn-secondary">
                                <i class="bi bi-arrow-clockwise"></i> Actualizar
                            </button>
                        </div>

                    </div>

                    <!--  RESUMEN -->
                    <div class="col-md-4">

                        <div class="card p-3 shadow-sm">

                            <h5>Resumen de compra</h5>
                            <hr>

                            <p>Subtotal: <span class="float-end" id="subtotal">S/ 166.93</span></p>
                            <p>Envío: <span class="float-end">S/ 10.00</span></p>

                            <hr>

                            <h5>Total: <span class="float-end text-dark" id="total">S/ 176.93</span></h5>

                            <button class="btn btn-success w-100 mt-3">
                                <i class="bi bi-credit-card"></i> Finalizar compra
                            </button>

                        </div>

                    </div>

                </div>

            </div>




            <!-- RESUMEN -->

            <div class="row mt-4 g-4">

                <div class="col-md-3">

                    <div class="card resumen-card p-4 text-center">

                        <i class="bi bi-bag-check-fill icono"></i>

                        <h3 class="mt-3">18</h3>

                        <p>Pedidos Realizados</p>

                    </div>

                </div>

                <div class="col-md-3">

                    <div class="card resumen-card p-4 text-center">

                        <i class="bi bi-truck icono"></i>

                        <h3 class="mt-3">2</h3>

                        <p>En Camino</p>

                    </div>

                </div>

                <div class="col-md-3">

                    <div class="card resumen-card p-4 text-center">

                        <i class="bi bi-heart-fill icono"></i>

                        <h3 class="mt-3">12</h3>

                        <p>Favoritos</p>

                    </div>

                </div>

                <div class="col-md-3">

                    <div class="card resumen-card p-4 text-center">

                        <i class="bi bi-award-fill icono"></i>

                        <h3 class="mt-3">580</h3>

                        <p>Puntos</p>

                    </div>

                </div>

            </div>

            <!-- PEDIDOS -->

            <div class="card border-0 shadow-sm mt-5">

                <div class="card-header bg-white">

                    <h4>
                        <i class="bi bi-receipt-cutoff"></i>
                        Historial de Pedidos
                    </h4>

                </div>

                <div class="card-body">

                    <table class="table table-hover align-middle">

                        <thead>

                            <tr>
                                <th># Pedido</th>
                                <th>Fecha</th>
                                <th>Producto</th>
                                <th>Total</th>
                                <th>Estado</th>
                                <th></th>
                            </tr>

                        </thead>

                        <tbody>

                            <tr>

                                <td>GK-1025</td>
                                <td>20/05/2026</td>
                                <td>Vestido Floral Niña</td>
                                <td>S/ 79.90</td>

                                <td>
                                    <span class="estado entregado">
                                        Entregado
                                    </span>
                                </td>

                                <td>
                                    <button class="btn btn-outline-primary btn-sm">
                                        <i class="bi bi-eye"></i>
                                        Ver
                                    </button>
                                </td>

                            </tr>

                            <tr>

                                <td>GK-1026</td>
                                <td>15/06/2026</td>
                                <td>Conjunto Niño Deportivo</td>
                                <td>S/ 89.90</td>

                                <td>
                                    <span class="estado proceso">
                                        En preparación
                                    </span>
                                </td>

                                <td>
                                    <button class="btn btn-outline-primary btn-sm">
                                        <i class="bi bi-eye"></i>
                                        Ver
                                    </button>
                                </td>

                            </tr>

                        </tbody>

                    </table>

                </div>

            </div>

        </div>
        <jsp:include page="../includes/footer.jsp"/>



        <script>
            function eliminarFila(btn) {
                if (confirm("¿Deseas eliminar este producto?")) {
                    btn.closest("tr").remove();
                    //actualizarTotal();
                }
            }

            /* function actualizarTotal() {
             let subtotales = document.querySelectorAll(".subtotal");
             let suma = 0;
                 
             subtotales.forEach(td => {
             let valor = td.textContent.replace("S/", "").trim();
             suma += parseFloat(valor);
             });
                 
             // actualizar subtotal
             document.getElementById("subtotal").textContent = "S/ " + suma;
                 
             // envío fijo
             let envio = 10;
                 
             // total final
             document.getElementById("total").textContent = "S/ " + (suma + envio);
             } */
        </script> 
    </body>
</html>










