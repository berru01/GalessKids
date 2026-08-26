<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <!--  PARA ADAPTAR A CUALQUIER DISPOSITIVO-->
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Dashboard</title>
        <link rel="stylesheet"
              href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css">
        <link href="../../assets/css/dashboard.css" rel="stylesheet" type="text/css"/>

        <link rel="stylesheet"
              href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">

        <link href="../../assets/css/sidebar.css" rel="stylesheet" type="text/css"/>
    </head>
    <body>

        <jsp:include page="../includes/sidebar.jsp"/>

        <div class="main-content">
            <div class="dashboard-container">

                <div class="dashboard-header">
                    <h1>Panel Administrativo</h1>
                    <p>Bienvenido al sistema de gestión de GALESS KIDS</p>

                    <p>
                        Usuario:
                        ${usuario.nombres}
                    </p>

                    <p>
                        Rol:
                        ${usuario.rol.nombre}
                    </p>
                </div> 

                <!-- Estadísticas -->
                <div class="stats">

                    <div class="stat-card">
                        <i class="fas fa-box"></i>
                        <h3>Productos</h3>
                        <p>125</p>
                    </div>

                    <div class="stat-card">
                        <i class="fas fa-tags"></i>
                        <h3>Categorías</h3>
                        <p>8</p>
                    </div>

                    <div class="stat-card">
                        <i class="fas fa-users"></i>
                        <h3>Clientes</h3>
                        <p>56</p>
                    </div>

                    <div class="stat-card">
                        <i class="fas fa-shopping-cart"></i>
                        <h3>Pedidos</h3>
                        <p>23</p>
                    </div>

                </div>

                <!-- Accesos rápidos -->
                <div class="quick-actions">

                    <%--<a href="producto.jsp" class="action-btn">--%>
                    <a
                        href="${pageContext.request.contextPath}/ProductoServlet?accion=listar"
                        class="action-btn">
                        <i class="fas fa-box"></i>
                        Productos
                    </a>

                    <a
                        href="${pageContext.request.contextPath}/ClienteServlet?accion=listar"
                        class="action-btn">
                        <i class="fas fa-address-card"></i>
                        Clientes
                    </a>

                    <a
                        href="${pageContext.request.contextPath}/ProveedorServlet?accion=listar"
                        class="action-btn">
                        <i class="bi bi-people-fill"></i>
                        Proveedores
                    </a>
                        
                        
                        <a
                        href="${pageContext.request.contextPath}/PagoServlet?accion=listar"
                        class="action-btn">
                        <i class="bi bi-people-fill"></i>
                        Pagos
                    </a>
                        
                        <a href="${pageContext.request.contextPath}/index.jsp" class="action-btn">
                        
                        <i class="bi bi-shop"></i>
                        Tienda
                    </a>
    
                </div>

                <!-- Contenido -->
                <div class="dashboard-grid">

                    <div class="dashboard-card">
                        <h3>Últimos Productos</h3>

                        <table>
                            <thead>
                                <tr>
                                    <th>Producto</th>
                                    <th>Categoría</th>
                                    <th>Precio</th>
                                </tr>
                            </thead>

                            <tbody>
                                <tr>
                                    <td>Vestido Floral</td>
                                    <td>Niñas</td>
                                    <td>S/ 59.90</td>
                                </tr>

                                <tr>
                                    <td>Polo Adventure</td>
                                    <td>Niños</td>
                                    <td>S/ 39.90</td>
                                </tr>

                                <tr>
                                    <td>Conjunto Bebé</td>
                                    <td>Bebés</td>
                                    <td>S/ 49.90</td>
                                </tr>
                            </tbody>
                        </table>
                    </div>

                    <div class="dashboard-card">
                        <h3>Clientes Recientes</h3>

                        <ul class="client-list">
                            <li>María Pérez</li>
                            <li>Carlos Gómez</li>
                            <li>Lucía Torres</li>
                            <li>José Ramos</li>
                            <li>Andrea Flores</li>
                        </ul>
                    </div>

                </div>

            </div>


            <div class="dashboard-sections">

                <div class="stat-card">
                    <i class="fas fa-dollar-sign"></i>
                    <h3>Ventas del Mes</h3>
                    <p>S/ 3,250</p>
                </div>

                <div class="dashboard-card">
                    <h3>⚠ Productos con Stock Bajo</h3>

                    <table>
                        <tr>
                            <th>Producto</th>
                            <th>Stock</th>
                        </tr>

                        <tr>
                            <td>Zapatillas Infantiles</td>
                            <td style="color:red;">3</td>
                        </tr>

                        <tr>
                            <td>Polo Kids</td>
                            <td style="color:red;">2</td>
                        </tr>
                    </table>
                </div>

                <div class="dashboard-card">
                    <h3>📦 Pedidos Recientes</h3>

                    <table>
                        <tr>
                            <th>N°</th>
                            <th>Cliente</th>
                            <th>Total</th>
                        </tr>

                        <tr>
                            <td>001</td>
                            <td>María Pérez</td>
                            <td>S/ 129.90</td>
                        </tr>

                        <tr>
                            <td>002</td>
                            <td>Carlos Gómez</td>
                            <td>S/ 89.90</td>
                        </tr>
                    </table>
                </div>

            </div>

        </div>



    </body>
</html>
