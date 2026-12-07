<%@page contentType="text/html" pageEncoding="UTF-8"%>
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

        <!--  FOOTER PRINCIPAL -->
        <footer class="footer-full mt-5 pt-5">

            <div class="container">
                <div class="row">

                    <!--  LOGO + CONTACTO -->
                    <div class="col-md-3">
                        <h3 class="text-dark fw-bold">Galess Kids</h3>

                        <p><i class="bi bi-geo-alt"></i> Dirección: Lima, Perú</p>
                        <p><i class="bi bi-telephone"></i> Teléfono: +51 999 999 999</p>
                        <p><i class="bi bi-envelope"></i> Email: info@galesskids.com</p>

                        <!-- REDES -->
                        <div class="d-flex gap-2 mt-3">
                            <div class="social fb"><i class="bi bi-facebook"></i></div>
                            <div class="social tw"><i class="bi bi-twitter"></i></div>
                            <div class="social ig"><i class="bi bi-instagram"></i></div>
                            <div class="social yt"><i class="bi bi-youtube"></i></div>
                        </div>
                    </div>

                    <!--  SERVICIO -->
                    <div class="col-md-3">
                        <h5>SERVICIO AL CLIENTE</h5>
                        <ul class="list-unstyled">
                            <li>Envíos y devoluciones</li>
                            <li>Compras seguras</li>
                            <li>Afiliados</li>
                            <li>Contacto</li>
                            <li>Ayuda</li>
                        </ul>
                    </div>

                    <!--  INFORMACIÓN -->
                    <div class="col-md-3">
                        <h5>INFORMACIÓN</h5>
                        <ul class="list-unstyled">
                            <li>Sobre nosotros</li>
                            <li>Política de privacidad</li>
                            <li>Términos y condiciones</li>
                            <li>Blog</li>
                            <li>Preguntas frecuentes</li>
                        </ul>
                    </div>

                    <!--  BLOG / POSTS -->
                    <div class="col-md-3">
                        <h5>ÚLTIMAS PUBLICACIONES</h5>

                        <div class="d-flex mb-3">
                            <img src="${pageContext.request.contextPath}/assets/img/cart1.png" class="me-2">
                            <div>
                                <p class="mb-1 small">Tendencias de moda 2026</p>
                                <small><i class="bi bi-calendar"></i> 10 Noviembre 2026</small>
                            </div>
                        </div>

                        <div class="d-flex mb-3">
                            <img src="${pageContext.request.contextPath}/assets/img/cart2.png" class="me-2">
                            <div>
                                <p class="mb-1 small">Cómo combinar ropa</p>
                                    <small><i class="bi bi-calendar"></i> 05 Diciembre 2026</small>
                            </div>
                        </div>

                    </div>

                </div>

                <!--  CATEGORÍAS EXTRA -->
                <hr>
                <div class="row small">
                    <div class="col-md-6">
                        <strong>ROPA:</strong> Niños | Niñas | Temporada
                    </div>
                    <div class="col-md-6 text-end">
                        <strong>PRODUCTOS:</strong> Polos | Casacas | Vestidos
                    </div>
                </div>

            </div>

            <!--  COPYRIGHT -->
            <div class="bg-dark text-white text-center py-3 mt-4">
                © 2026 Galess Kids  - Todos los derechos reservados

                <!-- MÉTODOS DE PAGO -->
                <div class="mt-2">
                    <i class="bi bi-credit-card"></i>
                    <i class="bi bi-paypal"></i>
                    <i class="bi bi-cash"></i>
                </div>
            </div>

        </footer>

        <!--  BOTÓN SUBIR -->
        
        <button onclick="window.scrollTo({top: 0, behavior: 'smooth'})" class="btn btn-warning btn-lg subir">
            <i class="bi bi-arrow-up"></i>
        </button>
        
    </body>
</html>
