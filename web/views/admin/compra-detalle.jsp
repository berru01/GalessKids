<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c"
uri="jakarta.tags.core"%>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Detalle compra</title>
        
        <link rel="stylesheet"
              href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
         <link rel="stylesheet"
              href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">

        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/dashboard.css">

        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/clientes.css">

        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/sidebar.css">
        
    </head>
    <body>
        <jsp:include page="../includes/sidebar.jsp"/>
        <div class="contenido">

    <h2>

        Compra N°
        ${compra.idCompra}

    </h2>

    <div class="datos-compra">

        <p>

            <strong>
                Proveedor:
            </strong>

            ${compra.proveedor.razonSocial}

        </p>

        <p>

            <strong>
                Comprobante:
            </strong>

            ${compra.tipoComprobante}

        </p>

        <p>

            <strong>
                Número:
            </strong>

            ${compra.numeroComprobante}

        </p>

        <p>

            <strong>
                Fecha:
            </strong>

            ${compra.fechaCompra}

        </p>

    </div>

    <table>

        <thead>

            <tr>

                <th>Producto</th>

                <th>Talla</th>

                <th>Color</th>

                <th>Cantidad</th>

                <th>Precio</th>

                <th>Subtotal</th>

            </tr>

        </thead>

        <tbody>

            <c:forEach
                items="${detalleCompra}"
                var="d">

                <tr>

                    <td>
                        ${d.variante.producto.nombre}
                    </td>

                    <td>
                        ${d.variante.talla.nombre}
                    </td>

                    <td>
                        ${d.variante.color.nombre}
                    </td>

                    <td>
                        ${d.cantidad}
                    </td>

                    <td>
                        S/ ${d.precio}
                    </td>

                    <td>
                        S/ ${d.subtotal}
                    </td>

                </tr>

            </c:forEach>

        </tbody>

    </table>

    <div class="totales">

        <h4>

            Subtotal:

            S/ ${compra.subtotal}

        </h4>

        <h4>

            IGV:

            S/ ${compra.igv}

        </h4>

        <h3>

            Total:

            S/ ${compra.total}

        </h3>

    </div>

    <br>

    <a
        href="${pageContext.request.contextPath}/CompraServlet?accion=listar"
        class="btn-nuevo">

        Volver

    </a>

</div>
    </body>
</html>
