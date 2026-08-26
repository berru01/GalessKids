<%--<%@ page contentType="text/html;charset=UTF-8"%>
<!DOCTYPE html>
<html>

    <head>
        <title>GALESS KIDS</title>
        <link href="../assets/css/estilos.css" rel="stylesheet" type="text/css"/>
        <link href="../assets/css/style.css" rel="stylesheet" type="text/css"/>

        <link rel="stylesheet"
              href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css">

    </head>
    <body>

        <jsp:include page="includes/header.jsp"/>
        <jsp:include page="includes/menu.jsp"/>
        <jsp:include page="includes/topbar.jsp"/>

        <section class="hero">
            <div class="container-home">

                <!-- Categorias -->
                <aside class="sidebar">
                    <h3>Categorías</h3>
                    <ul>
                        <li>👧 Niñas</li>
                        <li>👦 Niños</li>
                        <li>👶 Bebés</li>
                        <li>👟 Calzado</li>
                        <li>🎒 Accesorios</li>
                        <li>🆕 Nueva Temporada</li>
                        <li>🏷 Ofertas</li>
                    </ul>
                </aside>

                <!-- Banner -->
                <div class="banner">
                    <img src="../assets/img/banner-kids1.png" alt=""/>
                    <div class="banner-content">
                        <h1>Nueva Colección Infantil 2026</h1>
                        <p>
                            Moda divertida y cómoda para niños y niñas
                        </p>
                        <button>
                            Comprar Ahora
                        </button>
                    </div>
                </div>
            </div>
        </section>

        <section class="featured-products">
            <div class="container">
                <h2>Categorías Destacadas</h2>
                <div class="tabs">
                    <button class="active">Niñas</button>
                    <button>Niños</button>
                    <button>Bebés</button>
                    <button>Calzado</button>
                    <button>Accesorios</button>
                </div>
                <div class="product-grid">

                    <div class="product-card">
                        <img src="../assets/img/1.png" alt="">
                        <h3>Vestido Floral Niña</h3>
                        <div class="stars">
                            ★★★★★
                        </div>
                        <p class="price">S/ 59.90</p>
                        <div class="actions">
                            <button><i class="fas fa-cart-plus"></i></button>
                            <button><i class="far fa-heart"></i></button>
                        </div>
                    </div>

                    <div class="product-card">
                        <img src="../assets/img/1.png" alt="">
                        <h3>Polo Niño Adventure</h3>
                        <div class="stars">★★★★★</div>
                        <p class="price">S/ 39.90</p>
                        <div class="actions">
                            <button><i class="fas fa-cart-plus"></i></button>
                            <button><i class="far fa-heart"></i></button>
                        </div>
                    </div>

                    <div class="product-card">
                        <img src="../assets/img/1.png" alt="">
                        <h3>Conjunto Bebé</h3>
                        <div class="stars">★★★★★</div>
                        <p class="price">S/ 45.90</p>
                        <div class="actions">
                            <button><i class="fas fa-cart-plus"></i></button>
                            <button><i class="far fa-heart"></i></button>
                        </div>
                    </div>

                    <div class="product-card">
                        <img src="../assets/img/1.png" alt="">
                        <h3>Zapatillas Infantiles</h3>
                        <div class="stars">★★★★★</div>
                        <p class="price">S/ 69.90</p>
                        <div class="actions">
                            <button><i class="fas fa-cart-plus"></i></button>
                            <button><i class="far fa-heart"></i></button>
                        </div>
                    </div>

                </div>
            </div>
        </section>

        <section class="new-products">
            <div class="container">
                <h2>Nuevos Productos</h2>
                <div class="product-grid">

                    <div class="product-card">
                        <img src="../assets/img/1.png" alt="">
                        <h3>Casaca Infantil</h3>
                        <p class="price">S/ 79.90</p>
                    </div>

                    <div class="product-card">
                        <img src="../assets/img/1.png" alt="">
                        <h3>Jeans Kids</h3>
                        <p class="price">S/ 54.90</p>
                    </div>

                    <div class="product-card">
                        <img src="../assets/img/1.png" alt="">
                        <h3>Polo Deportivo</h3>
                        <p class="price">S/ 34.90</p>
                    </div>

                    <div class="product-card">
                        <img src="../assets/img/1.png" alt="">
                        <h3>Sudadera Infantil</h3>
                        <p class="price">S/ 64.90</p>
                    </div>
                </div>
            </div>
        </section>

        <section class="benefits">
            <div class="container benefits-grid">
                <div class="benefit">
                    <i class="fas fa-truck"></i>
                    <h4>Envío Gratis</h4>
                    <p>Compras mayores a S/150</p>
                </div>

                <div class="benefit">
                    <i class="fas fa-shield-alt"></i>
                    <h4>Compra Segura</h4>
                    <p>Pagos protegidos</p>
                </div>

                <div class="benefit">
                    <i class="fas fa-undo"></i>
                    <h4>Devoluciones</h4>
                    <p>Hasta 7 días</p>
                </div>

                <div class="benefit">
                    <i class="fas fa-headset"></i>
                    <h4>Soporte</h4>
                    <p>Atención personalizada</p>
                </div>

            </div>
        </section>

        <section class="promo-strip">
            <div class="container">
                🎉 Hasta 30% de descuento en la nueva colección infantil
            </div>
        </section>

        <jsp:include page="includes/footer.jsp"/>

    </body>
</html>--%>
<%-- 
    Document   : d
    Created on : 17 jul. 2026, 1:04:45 a. m.
    Author     : joebe
--%>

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
</html>
