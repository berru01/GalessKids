<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <!--  PARA ADAPTAR A CUALQUIER DISPOSITIVO-->
        <meta name="viewport" content="width=device-width, initial-scale=1.0"> 
        <title>Iniciar Sesión</title>
        
        <link rel="preconnect" href="https://fonts.googleapis.com">
        <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
        <link href="https://fonts.googleapis.com/css2?family=Montserrat:wght@300;400;500;600;700&display=swap" rel="stylesheet">
        <link href='https://unpkg.com/boxicons@2.1.4/css/boxicons.min.css' rel='stylesheet'>

        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">

        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/login.css">

    </head>
    <body>
        <div class="container-form register
             <%= request.getAttribute("mostrarLogin") != null ? "hide" : ""%>">

            <div class="information">
                <div class="info-childs">
                    <h2>Bienvenido</h2>
                    <p>Para acceder a nuestros servicios y continuar con el proceso, por favor debe crear una cuenta.</p>
                    <input type="button" value="Iniciar Sesión" id="sign-in">
                </div>
            </div>
            <div class="form-information">
                <div class="form-information-childs">
                    <h2>Crear una Cuenta</h2>

                    <form class="form form-register"
                          action="${pageContext.request.contextPath}/ClienteServlet"
                          method="post">

                        <input type="hidden"
                               name="accion"
                               value="registrar">

                        <label>
                            <i class='bx bx-user'></i>
                            <input type="text"
                                   name="nombres"
                                   placeholder="Nombres"
                                   required>
                        </label>

                        <label>
                            <i class='bx bx-user'></i>
                            <input type="text"
                                   name="apellidos"
                                   placeholder="Apellidos"
                                   required>
                        </label>

                        <label>
                            <i class='bx bx-id-card'></i>
                            <input type="text"
                                   name="dni"
                                   maxlength="8"
                                   placeholder="DNI">
                        </label>

                        <label>
                            <i class='bx bx-envelope'></i>
                            <input type="email"
                                   name="email"
                                   placeholder="Correo Electrónico"
                                   required>
                        </label>

                        <label>
                            <i class='bx bx-lock-alt'></i>
                            <input type="password"
                                   name="password"
                                   placeholder="Contraseña"
                                   required>
                        </label>

                        <label>
                            <i class='bx bx-phone'></i>
                            <input type="text"
                                   name="telefono"
                                   placeholder="Teléfono">
                        </label>


                        <label>
                            <i class='bx bx-lock-alt'></i>
                            <input type="text"
                                   name="direccion"
                                   placeholder="Av Javier Prado 234"
                                   required>
                        </label>

                        <button type="submit">
                            Registrarme
                        </button>

                        <%
                            String mensajeRegistro
                                    = (String) request.getAttribute("mensajeRegistro");

                            if (mensajeRegistro != null) {
                        %>

                        <div class="alert-error">
                            <%= mensajeRegistro%>
                        </div>

                        <%
                            }
                        %>

                    </form>
                </div>
            </div>
        </div>

        <div class="container-form login
             <%= request.getAttribute("mostrarLogin") != null ? "" : "hide"%>">
            <div class="information">
                <div class="info-childs">
                    <h2>¡¡Bienvenido nuevamente!!</h2>
                    <p>Para garantizar un acceso seguro a nuestros servicios y recursos, le solicitamos iniciar sesión con sus credenciales.</p>
                    <input type="button" value="Registrarse" id="sign-up">
                </div>
            </div>
            <div class="form-information">
                <div class="form-information-childs">
                    <h2>Iniciar Sesión</h2>

                    <div class="icons">
                        <i class="fa-brands fa-google"></i>
                        <i class="fa-brands fa-facebook"></i>
                        <i class="fa-brands fa-tiktok"></i>
                    </div>
                    <p>o Iniciar Sesión con una cuenta</p>

                    <form class="form form-login"
                          action="${pageContext.request.contextPath}/LoginServlet"
                          method="post">

                        <label>

                            <i class='bx bx-user'></i>

                            <input type="text"
                                   name="credencial"
                                   placeholder="Usuario o Correo"
                                   required>

                        </label>

                        <label>

                            <i class='bx bx-lock-alt'></i>

                            <input type="password"
                                   name="password"
                                   placeholder="Contraseña"
                                   required>

                        </label>

                        <button type="submit">
                            Iniciar Sesión
                        </button>

                        <%
                            String mensajeLogin
                                    = (String) request.getAttribute("mensajeLogin");

                            if (mensajeLogin != null) {
                        %>

                        <div class="alert-error">
                            <%= mensajeLogin%>
                        </div>

                        <%
                            }
                        %>

                    </form>

                </div>
            </div>
        </div>

        <script src="${pageContext.request.contextPath}/assets/js/login.js"></script>

        <script
            type="module"
            src="https://unpkg.com/ionicons@7.1.0/dist/ionicons/ionicons.esm.js"
        ></script>
        <script
            nomodule
            src="https://unpkg.com/ionicons@7.1.0/dist/ionicons/ionicons.js"
        ></script>

    </body>
</html>
