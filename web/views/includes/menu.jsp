<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
        <!-- CSS -->
        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/mystilo.css">
    </head>
    <body>
        <header class="main-header">

            <div class="container">

                <!-- Logo -->

                <div class="logo">
                    <a href="home">
                        GALESS <span>KIDS</span>
                    </a>
                </div>

                <!-- Categorias -->
                <div class="search-category">

                    <select>
                        <option>Todas</option>
                        <option>Niñas</option>
                        <option>Niños</option>
                        <option>Bebés</option>
                        <option>Calzado</option>
                    </select>

                </div>

                <!-- Busqueda -->
                <div class="search-box">

                    <input
                        type="text"
                        placeholder="Buscar productos...">

                    <button>
                        <i class="fas fa-search"></i>
                    </button>

                </div>

                <!-- Carrito -->
                <div class="cart">

                    <i class="fas fa-shopping-cart"></i>

                    <span class="badge-cart">2</span>

                    <strong>S/120</strong>

                </div>

            </div>

        </header>
    </body>
</html>
