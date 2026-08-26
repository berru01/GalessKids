<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <meta name="viewport"
              content="width=device-width, initial-scale=1">
        <title>Galess Kids</title>

        <link href="https://fonts.googleapis.com/css2?family=Nunito:wght@400;700;800;900&display=swap" rel="stylesheet">


        <style>
            :root{
                --blue:#aec8e5;
                --orange:#ff9f5a;
                --yellow:#ffd166;
                --pink:#ffb5c2;
                --dark:#334155;
            }

            *{
                margin:0;
                padding:0;
                box-sizing:border-box;
            }

            body{
                font-family:'Nunito',sans-serif;
                min-height:100vh;
                display:flex;
                justify-content:center;
                align-items:center;
                overflow:hidden;
                background:linear-gradient(
                    135deg,
                    #aec8e5 0%,
                    #d6e8f8 50%,
                    #fff8f2 100%
                    );
                position:relative;
            }

            /* BURBUJAS */

            .bubble{
                position:absolute;
                border-radius:50%;
                background:rgba(255,255,255,.35);
                backdrop-filter:blur(8px);
                animation:float linear infinite;
                bottom:-150px;
            }

            .bubble::after{
                content:'';
                position:absolute;
                width:25%;
                height:25%;
                background:rgba(255,255,255,.8);
                border-radius:50%;
                top:20%;
                left:20%;
            }

            @keyframes float{
                from{
                    transform:translateY(0) rotate(0deg);
                }
                to{
                    transform:translateY(-120vh) rotate(360deg);
                }
            }

            .b1{
                width:80px;
                height:80px;
                left:5%;
                animation-duration:16s;
            }

            .b2{
                width:140px;
                height:140px;
                left:15%;
                animation-duration:22s;
            }

            .b3{
                width:60px;
                height:60px;
                left:35%;
                animation-duration:18s;
            }

            .b4{
                width:180px;
                height:180px;
                left:55%;
                animation-duration:26s;
            }

            .b5{
                width:90px;
                height:90px;
                left:75%;
                animation-duration:17s;
            }

            .b6{
                width:130px;
                height:130px;
                left:90%;
                animation-duration:24s;
            }

            /* FORMAS DECORATIVAS */

            .shape{
                position:absolute;
                border-radius:50%;
                filter:blur(20px);
                opacity:.4;
            }

            .shape1{
                width:250px;
                height:250px;
                background:var(--orange);
                top:-80px;
                left:-80px;
            }

            .shape2{
                width:300px;
                height:300px;
                background:var(--pink);
                bottom:-120px;
                right:-100px;
            }

            /* TARJETA */

            .card{
                width:min(90%,650px);
                text-align:center;
                background:rgba(255,255,255,.75);
                backdrop-filter:blur(18px);
                padding:60px 40px;
                border-radius:35px;
                box-shadow:0 20px 50px rgba(0,0,0,.08);
                z-index:10;
                animation:appear .8s ease;
            }

            @keyframes appear{
                from{
                    opacity:0;
                    transform:translateY(30px);
                }
                to{
                    opacity:1;
                    transform:translateY(0);
                }
            }

            .brand{
                font-size:2.4rem;
                font-weight:900;
                color:var(--dark);
            }

            .brand span{
                color:var(--orange);
            }

            .emoji{
                font-size:4rem;
                margin:15px 0;
                animation:bounce 2s infinite;
            }

            @keyframes bounce{
                50%{
                    transform:translateY(-12px);
                }
            }

            .code{
                font-size:8rem;
                font-weight:900;
                line-height:1;
                background:linear-gradient(
                    45deg,
                    var(--orange),
                    #ffb347
                    );
                -webkit-background-clip:text;
                color:transparent;
            }

            h1{
                color:var(--dark);
                margin:15px 0;
                font-size:2rem;
            }

            p{
                color:#64748b;
                font-size:1.1rem;
                line-height:1.6;
                max-width:450px;
                margin:auto;
            }

            .btn{
                display:inline-block;
                margin-top:30px;
                text-decoration:none;
                background:var(--orange);
                color:white;
                padding:15px 32px;
                border-radius:50px;
                font-weight:800;
                transition:.3s;
            }

            .btn:hover{
                transform:translateY(-4px) scale(1.05);
                box-shadow:0 12px 25px rgba(255,159,90,.4);
            }
        </style>


    </head>
    <body>
        <div class="shape shape1"></div>
        <div class="shape shape2"></div>

        <div class="bubble b1"></div>
        <div class="bubble b2"></div>
        <div class="bubble b3"></div>
        <div class="bubble b4"></div>
        <div class="bubble b5"></div>
        <div class="bubble b6"></div>

        <div class="card">

            <div class="brand">
                Galess <span>Kids</span>
            </div>

            <div class="emoji">🧸</div>

            <div class="code">404</div>

            <h1>¡Estamos preparando algo increíble!</h1>

            <p>
                Nuestra nueva colección para niños y niñas está en camino.
                Muy pronto encontrarás ropa llena de color, diversión y estilo.
            </p>

            <a href="${pageContext.request.contextPath}/InicioServlet" class="btn">
                Volver al inicio
            </a>

        </div>

    </body>
</html>
