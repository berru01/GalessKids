<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Contacto</title>

        <!-- Bootstrap -->
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">

        <!-- ICONOS -->
        <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons/font/bootstrap-icons.css" rel="stylesheet">
        <link href="" rel="stylesheet">
        <!-- CSS -->
        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/mystilo.css">

    </head>
    <body>
        <jsp:include page="../includes/header.jsp"/>
        <jsp:include page="../includes/topbar.jsp"/>
        <jsp:include page="../includes/navbar.jsp"/>
        <!--  HEADER -->
        <div class="bg-light text-dark text-center py-5">
            <h2>Contáctanos</h2>
            <p>Estamos aquí para ayudarte</p>
        </div>

        <!--  CONTENIDO -->
        <div class="container my-5">

            <div class="row g-4">

                <!--  FORMULARIO -->
                <div class="col-md-7">

                    <div class="card shadow p-4 border-0">

                        <h4 class="mb-4">Envíanos un mensaje</h4>

                        <form>

                            <div class="row">
                                <div class="col-md-6 mb-3">
                                    <label class="form-label">Nombre</label>
                                    <input type="text" class="form-control custom-input" placeholder="Tu nombre" required>
                                </div>

                                <div class="col-md-6 mb-3">
                                    <label class="form-label">Correo</label>
                                    <input type="email" class="form-control custom-input" placeholder="correo@email.com" required>
                                </div>
                            </div>

                            <!-- NUEVO: CELULAR -->
                            <div class="mb-3">
                                <label class="form-label">Celular</label>
                                <input type="tel" class="form-control custom-input" placeholder="+51 999 999 999" required pattern="[0-9]{9}">
                            </div>

                            <div class="mb-3">
                                <label class="form-label">Asunto</label>
                                <input type="text" class="form-control custom-input" placeholder="Asunto" required>
                            </div>

                            <div class="mb-3">
                                <label class="form-label">Mensaje</label>
                                <textarea class="form-control custom-input" rows="5" placeholder="Escribe tu mensaje..." required></textarea>
                            </div>

                            <button class="btn btn-warning w-100 py-2">
                                <i class="bi bi-send"></i> Enviar mensaje
                            </button>

                        </form>

                    </div>

                </div>

                <!--  INFO DE CONTACTO -->
                <div class="col-md-5">

                    <div class="card shadow p-4 border-0 mb-4">

                        <h4>Información</h4>
                        <hr>

                        <p><i class="bi bi-geo-alt text-success"></i> Lima, Perú</p>
                        <p><i class="bi bi-telephone text-success"></i> +51 999 999 999</p>
                        <p><i class="bi bi-envelope text-success"></i> info@galesskids.com</p>

                    </div>

                    <!-- REDES -->
                    <div class="card shadow p-4 border-0">

                        <h5>Síguenos</h5>

                        <div class="d-flex gap-3 mt-3 fs-4">
                            <i class="bi bi-facebook text-primary"></i>
                            <i class="bi bi-instagram text-danger"></i>
                            <i class="bi bi-whatsapp text-success"></i>
                        </div>

                    </div>

                </div>

            </div>

        </div>

        <!--  MAPA -->
        <div class="container mb-5">
            <iframe 
                src="https://www.google.com/maps?q=Lima,Peru&output=embed"
                width="100%" 
                height="300"
                style="border:0; border-radius:15px; box-shadow:0 5px 15px rgba(0,0,0,0.2);">
            </iframe>
        </div>
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
        <jsp:include page="../includes/footer.jsp"/>
    </body>
</html>
