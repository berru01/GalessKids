<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="model.Usuario"%>

<!-- SIDEBAR -->
    <nav class="sidebar" id="sidebar">
        <div class="sidebar-brand">
            <div style="width: 40px; height: 40px; background: var(--primary-gradient); border-radius: 10px; display: flex; align-items: center; justify-content: center; color: white; font-size: 1.3rem;">
                <i class="bi bi-shop"></i>
            </div>
            <!--<h4>KidsStore</h4>-->
            <h4>Galess Kids</h4>
        </div>
        
        <div class="sidebar-profile">
            <img src="${pageContext.request.contextPath}/assets/img/6.jpg" alt="Admin">
            <%--<img src="../../assets/img/6.jpg" alt="Admin">
            <h6>María García</h6>
            <p>Administrador</p>--%>
             <h6>${usuario.nombres}</h6>
            <p>${usuario.rol.nombre}</p>
            <div class="profile-actions">
                <a href="${pageContext.request.contextPath}/PagoServlet?accion=listar"><button><i class="bi bi-gear"></i></button></a>
                
                <a href="https://workspace.google.com/intl/es/gmail/" target="_blank" rel="noopener noreferrer"><button><i class="bi bi-envelope"></i></button></a>
                
                <a href="${pageContext.request.contextPath}/UsuarioServlet?accion=listar"><button><i class="bi bi-person"></i></button></a>
                
                <a href="${pageContext.request.contextPath}/views/admin/login.jsp"><button><i class="bi bi-power"></i></button></a>
            </div>
        </div>
        
        <ul class="nav-menu">
            <!-- Dashboard -->
            <li class="nav-item">
                <a href="${pageContext.request.contextPath}//views/admin/dash.jsp" class="nav-link active">
                    <div class="nav-link-content">
                        <i class="bi bi-speedometer2"></i>
                        <span>Dashboard</span>
                    </div>
                </a>
            </li>
            
            <!-- Productos con Submenú -->
            <li class="nav-item">
                <a class="nav-link" onclick="toggleSubmenu(this)">
                    <div class="nav-link-content">
                        <i class="bi bi-box-seam"></i>
                        <span>Productos</span>
                    </div>
                    <i class="bi bi-chevron-right chevron"></i>
                </a>
                <ul class="submenu">
                    <li><a href="${pageContext.request.contextPath}/ProductoServlet?accion=listar" class="nav-link"><span>Todos los Productos</span></a></li>
                    <li><a href="${pageContext.request.contextPath}/CategoriaServlet?accion=listar" class="nav-link"><span>Categorías</span></a></li>
                    <li><a href="${pageContext.request.contextPath}/MarcaServlet?accion=listar" class="nav-link"><span>Marcas</span></a></li>
                    <li><a href="${pageContext.request.contextPath}/TallaServlet?accion=listar" class="nav-link"><span>Tallas</span></a></li>
                    <li><a href="${pageContext.request.contextPath}/ColorServlet?accion=listar" class="nav-link"><span>Colores</span></a></li>
                </ul>
            </li>
            
            <!-- Pedidos con Submenú -->
            <li class="nav-item">
                <a class="nav-link" onclick="toggleSubmenu(this)">
                    <div class="nav-link-content">
                        <i class="bi bi-cart3"></i>
                        <span>Pedidos</span>
                    </div>
                    <i class="bi bi-chevron-right chevron"></i>
                </a>
                <ul class="submenu">
                    <li><a href="${pageContext.request.contextPath}/PedidoServlet?accion=listar" class="nav-link"><span>Todos los Pedidos</span></a></li>
                    <%--<li><a href="../admin/pedido-ver.jsp" class="nav-link"><span>Pendientes</span></a></li>
                    <li><a href="#" class="nav-link"><span>En Proceso</span></a></li>
                    <li><a href="#" class="nav-link"><span>Completados</span></a></li>
                    <li><a href="#" class="nav-link"><span>Cancelados</span></a></li>--%>
                </ul>
            </li>
            
            <!-- Clientes -->
            <li class="nav-item">
                <a class="nav-link" onclick="toggleSubmenu(this)">
                    <div class="nav-link-content">
                        <i class="bi bi-people"></i>
                        <span>Clientes</span>
                    </div>
                    <i class="bi bi-chevron-right chevron"></i>
                </a>
                <ul class="submenu">
                    <li><a href="${pageContext.request.contextPath}/ClienteServlet?accion=listar" class="nav-link"><span>Todos los Clientes</span></a></li>
                    <%--<li><a href="#" class="nav-link"><span>Grupos de Clientes</span></a></li>
                    <li><a href="#" class="nav-link"><span>Reseñas</span></a></li>--%>
                </ul>
            </li>
            
            <!-- Ventas -->
            <li class="nav-item">
                <a class="nav-link" onclick="toggleSubmenu(this)">
                    <div class="nav-link-content">
                        <i class="bi bi-graph-up"></i>
                        <span>Ventas</span>
                    </div>
                    <i class="bi bi-chevron-right chevron"></i>
                </a>
                <ul class="submenu">
                    <li><a href="${pageContext.request.contextPath}/VentaServlet?accion=listar" class="nav-link"><span>Ventas</span></a></li>
                    <%--<li><a href="#" class="nav-link"><span>Facturas</span></a></li>
                    <li><a href="#" class="nav-link"><span>Reembolsos</span></a></li>--%>
                    <li><a href="${pageContext.request.contextPath}/CuponServlet?accion=listar" class="nav-link"><span>Cupones</span></a></li>
                    <%--<li><a href="#" class="nav-link"><span>Reporte de Ventas</span></a></li>--%>
                </ul>
            </li>
            
            <!-- Compras -->
            <li class="nav-item">
                <a class="nav-link" onclick="toggleSubmenu(this)">
                    <div class="nav-link-content">
                        <i class="bi bi-megaphone"></i>
                        <span>Compras</span>
                    </div>
                    <i class="bi bi-chevron-right chevron"></i>
                </a>
                <ul class="submenu">
                    <li><a href="${pageContext.request.contextPath}/CompraServlet?accion=listar" class="nav-link"><span>Compras</span></a></li>
                    <li><a href="${pageContext.request.contextPath}/ProveedorServlet?accion=listar" class="nav-link"><span>Proveedores</span></a></li>
                    <%--<li><a href="#" class="nav-link"><span>Reporte de Compras</span></a></li>--%>
                </ul>
            </li>
            
            <!-- Inventario -->
            <li class="nav-item">
                <a class="nav-link" onclick="toggleSubmenu(this)">
                    <div class="nav-link-content">
                        <i class="bi bi-clipboard2-data"></i>
                        <span>Inventario</span>
                    </div>
                    <i class="bi bi-chevron-right chevron"></i>
                </a>
                <ul class="submenu">
                    <li><a href="${pageContext.request.contextPath}/MovimientoInventarioServlet?accion=listar" class="nav-link"><span>Inventario</span></a></li>
                    <%--<li><a href="#" class="nav-link"><span>Reportes</span></a></li>--%>
                </ul>
            </li>
            
            <!-- Configuración -->
            <li class="nav-item">
                <a class="nav-link" onclick="toggleSubmenu(this)">
                    <div class="nav-link-content">
                        <i class="bi bi-gear"></i>
                        <span>Configuración</span>
                    </div>
                    <i class="bi bi-chevron-right chevron"></i>
                </a>
                <ul class="submenu">
                    <li><a href="#" class="nav-link"><span>General</span></a></li>
                    <li><a href="${pageContext.request.contextPath}/PagoServlet?accion=listar" class="nav-link"><span>Pagos</span></a></li>
                    <%--<li><a href="#" class="nav-link"><span>Envíos</span></a></li>--%>
                    <li><a href="${pageContext.request.contextPath}/UsuarioServlet?accion=listar" class="nav-link"><span>Usuarios</span></a></li>
                </ul>
            </li>
        </ul>
    </nav>
