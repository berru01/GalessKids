package controller;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import model.Carrito;
import dao.ProductoVarianteDAO;
import model.ProductoVariante;
import model.CarritoItem;

import dao.CuponDAO;
import model.Cupon;

import dao.CarritoDAO;
import dao.MetodoPagoDAO;
import dao.VentaDAO;
import java.util.ArrayList;
import java.util.List;
import model.Cliente;
import model.DetalleVenta;
import model.Venta;

@WebServlet(name = "CarritoServlet", urlPatterns = {"/CarritoServlet"})
public class CarritoServlet extends HttpServlet {

    private ProductoVarianteDAO varianteDAO
            = new ProductoVarianteDAO();

    /*atributo*/
    private CuponDAO cuponDAO = new CuponDAO();

    private CarritoDAO carritoDAO
            = new CarritoDAO();

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet CarritoServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet CarritoServlet at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion
                = request.getParameter("accion");

        if (accion == null) {

            accion = "listar";

        }

        switch (accion) {

            case "listar":

                listar(request, response);

                break;

            case "eliminar":

                eliminar(request, response);

                break;

            case "vaciar":

                vaciar(request, response);

                break;

            default:

                listar(request, response);

            //
            case "checkout":
                checkout(request, response);
                break;

        }

    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        /*String accion
                = request.getParameter("accion");

        if (accion == null) {

            return;

        }

        switch (accion) {

            case "agregar":

                agregar(request, response);

                break;

            case "actualizar":

                actualizar(request, response);

                break;

        }*/
        String accion
                = request.getParameter("accion");

        if (accion == null) {
            return;
        }

        switch (accion) {

            case "agregar":

                agregar(request, response);
                break;

            case "actualizar":

                actualizar(request, response);
                break;

            case "aplicarCupon":
                aplicarCupon(request, response);
                break;

            //
            case "quitarCupon":
                quitarCupon(request, response);
                break;

            case "confirmarCompra":
                confirmarCompra(request, response);
                break;

        }

    }

    //////////////////////////
    private void confirmarCompra(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session
                = request.getSession();

        Cliente cliente
                = (Cliente) session.getAttribute("cliente");

        if (cliente == null) {

            response.sendRedirect(
                    request.getContextPath()
                    + "/views/admin/login.jsp");

            return;

        }

        Carrito carrito
                = obtenerCarrito(session);

        if (carrito == null
                || carrito.getItems().isEmpty()) {

            response.sendRedirect(
                    request.getContextPath()
                    + "/CarritoServlet");

            return;

        }

        // ============================
        // Verificar stock nuevamente
        // ============================
        ProductoVarianteDAO varianteDAO
                = new ProductoVarianteDAO();

        for (CarritoItem item : carrito.getItems()) {

            ProductoVariante variante
                    = varianteDAO.buscarParaCarrito(
                            item.getIdVariante());

            if (variante == null
                    || variante.getStock()
                    < item.getCantidad()) {

                request.setAttribute(
                        "mensaje",
                        "El producto "
                        + item.getNombreProducto()
                        + " ya no tiene stock suficiente.");

                request.getRequestDispatcher(
                        "/views/tienda/carrito.jsp")
                        .forward(request, response);

                return;

            }

        }

        // ============================
        // Construir Venta
        // ============================
        Venta venta
                = new Venta();

        venta.setIdCliente(
                cliente.getIdCliente());

        // Usuario WEB
        venta.setIdUsuario(7);

        venta.setOrigenVenta(
                "TIENDA_WEB");

        venta.setIdMetodoPago(
                Integer.parseInt(
                        request.getParameter("idPago")));

        venta.setTipoComprobante(
                request.getParameter("tipoComprobante"));

        /*venta.setSerie("B001");

        venta.setCorrelativo("000001");

        venta.setNumeroComprobante(
                venta.getSerie()
                + "-"
                + venta.getCorrelativo());*/
        VentaDAO ventaDAO
                = new VentaDAO();

        String serie = "WEB001";

        String correlativo
                = ventaDAO.generarCorrelativo(
                        serie);

        venta.setSerie(
                serie);

        venta.setCorrelativo(
                correlativo);

        venta.setNumeroComprobante(
                serie
                + "-"
                + correlativo);

        /*venta.setSubtotal(
                carrito.getSubtotal());

        venta.setDescuento(
                carrito.getDescuento());

        double igv
                = carrito.getSubtotal() * 0.18;

        venta.setIgv(igv);

        venta.setTotal(
                carrito.getTotal());*/
        // ============================
// Totales
// ============================
        /*double subtotal = carrito.getSubtotal();

        double descuento = carrito.getDescuento();

// Total que realmente pagará el cliente
        double total = subtotal - descuento;

        if (total < 0) {

            total = 0;

        }

// El precio ya incluye IGV
        double valorVenta = total / 1.18;

        double igv = total - valorVenta;

        venta.setSubtotal(subtotal);

        venta.setDescuento(descuento);

        venta.setIgv(igv);

        venta.setTotal(total);*/
        double subtotal = carrito.getSubtotal();

        double descuento = carrito.getDescuento();

        double total = carrito.getTotal();

        double valorVenta = total / 1.18;

        double igv = total - valorVenta;

        venta.setSubtotal(subtotal);
        venta.setDescuento(descuento);
        venta.setIgv(igv);
        venta.setTotal(total);

        // ============================
        // Cupón
        // ============================
        if (carrito.getCupon() != null) {

            venta.setIdCupon(
                    carrito.getCupon().getIdCupon());

        }

        // ============================
        // Detalle de Venta
        // ============================
        List<DetalleVenta> detalles
                = new ArrayList<>();

        for (CarritoItem item : carrito.getItems()) {

            DetalleVenta detalle
                    = new DetalleVenta();

            detalle.setIdVariante(
                    item.getIdVariante());

            detalle.setCantidad(
                    item.getCantidad());

            detalle.setPrecio(
                    item.getPrecio());

            detalle.setSubtotal(
                    item.getSubtotal());

            detalles.add(
                    detalle);

        }

        venta.setDetalles(
                detalles);

        // ============================
        // Registrar Venta
        // ============================
        /*VentaDAO ventaDAO
                = new VentaDAO();*/
        String resultado
                = ventaDAO.registrar(
                        venta);

        if (!"OK".equals(resultado)) {

            request.setAttribute(
                    "mensaje",
                    "No fue posible registrar la compra.");

            request.getRequestDispatcher(
                    "/views/tienda/checkout.jsp")
                    .forward(request, response);

            return;

        }

        // ============================
        // Registrar uso del cupón
        // ============================
        if (carrito.getCupon() != null) {

            CuponDAO cuponDAO
                    = new CuponDAO();

            cuponDAO.registrarUso(
                    carrito.getCupon().getIdCupon());

        }

        // ============================
        // Marcar carrito como comprado
        // ============================
        CarritoDAO carritoDAO
                = new CarritoDAO();

        carritoDAO.marcarComoComprado(
                cliente.getIdCliente());

        // ============================
// Información para el voucher
// ============================
        MetodoPagoDAO metodoPagoDAO
                = new MetodoPagoDAO();

        venta.setMetodoPago(
                metodoPagoDAO.buscarPorId(
                        venta.getIdMetodoPago()));

        venta.setCliente(cliente);

        session.setAttribute(
                "ultimaVenta",
                venta);

        // ============================
        // Limpiar sesión
        // ============================
        session.removeAttribute(
                "carrito");

        // ============================
        // Redireccionar
        // ============================
        response.sendRedirect(
                request.getContextPath()
                + "/views/tienda/compra-exitosa.jsp");

    }

    ///nuevo
    /*private void checkout(
        HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException, IOException {

    HttpSession session =
            request.getSession();

    Cliente cliente =
            (Cliente) session.getAttribute("cliente");

    if (cliente == null) {

        response.sendRedirect(
                request.getContextPath()
                + "/views/admin/login.jsp");

        return;

    }

    Carrito carrito =
            obtenerCarrito(session);

    if (carrito == null
            || carrito.getItems().isEmpty()) {

        response.sendRedirect(
                request.getContextPath()
                + "/views/tienda/carrito.jsp");

        return;

    }

    request.getRequestDispatcher(
            "/views/tienda/checkout.jsp")
            .forward(request, response);

}*/
    private void checkout(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        Cliente cliente
                = (Cliente) session.getAttribute("cliente");

        if (cliente == null) {

            response.sendRedirect(
                    request.getContextPath()
                    + "/views/admin/login.jsp");

            return;
        }

        Carrito carrito = obtenerCarrito(session);

        if (carrito == null
                || carrito.getItems().isEmpty()) {

            response.sendRedirect(
                    request.getContextPath()
                    + "/views/tienda/carrito.jsp");

            return;
        }

        MetodoPagoDAO metodoPagoDAO
                = new MetodoPagoDAO();

        request.setAttribute(
                "metodosPago",
                metodoPagoDAO.listar());

        ProductoVarianteDAO varianteDAO
                = new ProductoVarianteDAO();

        for (CarritoItem item : carrito.getItems()) {

            ProductoVariante variante
                    = varianteDAO.buscarParaCarrito(
                            item.getIdVariante());

            if (variante == null) {

                request.setAttribute(
                        "mensaje",
                        "Uno de los productos ya no existe.");

                request.getRequestDispatcher(
                        "/views/tienda/carrito.jsp")
                        .forward(request, response);

                return;
            }

            if (item.getCantidad()
                    > variante.getStock()) {

                request.setAttribute(
                        "mensaje",
                        "El producto "
                        + item.getNombreProducto()
                        + " solo tiene "
                        + variante.getStock()
                        + " unidades disponibles.");

                request.getRequestDispatcher(
                        "/views/tienda/carrito.jsp")
                        .forward(request, response);

                return;
            }

        }

        request.setAttribute(
                "cliente",
                cliente);

        request.setAttribute(
                "carrito",
                carrito);

        request.getRequestDispatcher(
                "/views/tienda/checkout.jsp")
                .forward(request, response);

    }

    /*private void checkout(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session
                = request.getSession();

        Cliente cliente
                = (Cliente) session.getAttribute("cliente");

        if (cliente == null) {

            response.sendRedirect(
                    request.getContextPath()
                    + "/views/admin/login.jsp");

            return;

        }

        Carrito carrito
                = obtenerCarrito(session);

        if (carrito == null
                || carrito.getItems().isEmpty()) {

            response.sendRedirect(
                    request.getContextPath()
                    + "/views/tienda/carrito.jsp");

            return;

        }

        //nuevo
        MetodoPagoDAO metodoPagoDAO
                = new MetodoPagoDAO();

        request.setAttribute(
                "metodosPago",
                metodoPagoDAO.listar()
        );

        // VALIDAR STOCK NUEVAMENTE
        for (CarritoItem item : carrito.getItems()) {

            ProductoVariante variante
                    = varianteDAO.buscarParaCarrito(
                            item.getIdVariante());

            if (variante == null) {

                request.setAttribute(
                        "mensaje",
                        "Uno de los productos ya no existe.");

                request.getRequestDispatcher(
                        "/views/tienda/carrito.jsp")
                        .forward(request, response);

                return;
            }

            if (item.getCantidad()
                    > variante.getStock()) {

                request.setAttribute(
                        "mensaje",
                        "El producto "
                        + item.getNombreProducto()
                        + " solo tiene "
                        + variante.getStock()
                        + " unidades disponibles.");

                request.getRequestDispatcher(
                        "/views/tienda/carrito.jsp")
                        .forward(request, response);

                return;
            }

        }

        request.setAttribute(
                "cliente",
                cliente);

        request.setAttribute(
                "carrito",
                carrito);

        request.getRequestDispatcher(
                "/views/tienda/checkout.jsp")
                .forward(request, response);

    }*/
    //nuevo
    private void quitarCupon(HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

        HttpSession session = request.getSession();

        Carrito carrito = obtenerCarrito(session);

        carrito.quitarCupon();

        response.setContentType("application/json");

        response.getWriter().print(
                "{"
                + "\"ok\":true,"
                + "\"subtotal\":" + carrito.getSubtotal() + ","
                + "\"descuento\":" + carrito.getDescuento() + ","
                + "\"total\":" + carrito.getTotal()
                + "}"
        );
        /*response.getWriter().print(
        "{"
        + "\"ok\":true,"
        + "\"cantidad\":" + carrito.getCantidadItems() + ","
        + "\"subtotal\":" + carrito.getSubtotal() + ","
        + "\"descuento\":" + carrito.getDescuento() + ","
        + "\"total\":" + carrito.getTotal()
        + "}"
);*/

    }

    private void agregar(HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

        int idVariante = Integer.parseInt(
                request.getParameter("idVariante")
        );

        int cantidad = Integer.parseInt(
                request.getParameter("cantidad")
        );

        ProductoVariante variante
                = varianteDAO.buscarParaCarrito(idVariante);

        //
        System.out.println("=== DEBUG CARRITO ===");
        System.out.println("idVariante: " + idVariante);
        System.out.println("cantidad: " + cantidad);
        System.out.println("variante: " + variante);

        response.setContentType("application/json");

        if (variante == null) {

            response.getWriter().print(
                    "{\"ok\":false,\"mensaje\":\"La variante no existe.\"}"
            );

            return;

        }

        if (cantidad <= 0) {

            response.getWriter().print(
                    "{\"ok\":false,\"mensaje\":\"Cantidad inválida.\"}"
            );

            return;

        }

        if (cantidad > variante.getStock()) {

            response.getWriter().print(
                    "{\"ok\":false,\"mensaje\":\"Stock insuficiente.\"}"
            );

            return;

        }

        HttpSession session
                = request.getSession();

        Carrito carrito
                = obtenerCarrito(session);

        CarritoItem item
                = new CarritoItem();

        item.setIdVariante(
                variante.getIdVariante()
        );

        item.setIdProducto(
                variante.getProducto().getIdProducto()
        );

        item.setNombreProducto(
                variante.getProducto().getNombre()
        );

        item.setImagen(
                variante.getProducto().getImagenPrincipal()
        );

        item.setPrecio(
                variante.getProducto().getPrecioVenta()
        );

        item.setTalla(
                variante.getTalla().getNombre()
        );

        item.setColor(
                variante.getColor().getNombre()
        );

        item.setCantidad(
                cantidad
        );

        //
        System.out.println("Producto: " + item.getNombreProducto());
        System.out.println("Precio: " + item.getPrecio());
        System.out.println("Talla: " + item.getTalla());
        System.out.println("Color: " + item.getColor());

        boolean agregado = carrito.agregarProducto(
                item,
                variante.getStock()
        );
        //

        //LOGEADO
        Integer idCarrito
                = obtenerIdCarritoBD(session);

        if (idCarrito != null) {

            carritoDAO.agregarProducto(
                    idCarrito,
                    item.getIdVariante(),
                    item.getCantidad(),
                    item.getPrecio()
            );

        }
        //FIN LOGEADO
        session.setAttribute(
                "carrito",
                carrito
        );
//
        if (!agregado) {

            response.getWriter().print(
                    "{"
                    + "\"ok\":false,"
                    + "\"mensaje\":\"Solo quedan "
                    + variante.getStock()
                    + " unidades disponibles.\""
                    + "}"
            );

            return;

        }

        response.getWriter().print(
                "{"
                + "\"ok\":true,"
                + "\"cantidad\":"
                + carrito.getCantidadItems()
                + ","
                + "\"total\":"
                + carrito.getTotal()
                + "}"
        );

    }

    /*private void actualizar(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

    }*/
    private void actualizar(HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

        int idVariante = Integer.parseInt(
                request.getParameter("idVariante"));

        int cambio = Integer.parseInt(
                request.getParameter("cambio"));

        ProductoVariante variante
                = varianteDAO.buscarParaCarrito(idVariante);

        response.setContentType("application/json");

        if (variante == null) {

            response.getWriter().print(
                    "{\"ok\":false,\"mensaje\":\"Producto no encontrado.\"}");

            return;

        }

        HttpSession session = request.getSession();

        Carrito carrito = obtenerCarrito(session);

        boolean actualizado
                = carrito.actualizarCantidad(
                        idVariante,
                        cambio,
                        variante.getStock());

        //logeado
        Integer idCarrito
                = obtenerIdCarritoBD(session);

        if (idCarrito != null) {

            int nuevaCantidad = 0;

            for (CarritoItem item : carrito.getItems()) {

                if (item.getIdVariante() == idVariante) {

                    nuevaCantidad = item.getCantidad();
                    break;

                }

            }

            if (nuevaCantidad > 0) {

                carritoDAO.actualizarCantidad(
                        idCarrito,
                        idVariante,
                        nuevaCantidad
                );

            } else {

                carritoDAO.eliminarProducto(
                        idCarrito,
                        idVariante
                );

            }

        }

        //fin logeado
        if (!actualizado) {

            response.getWriter().print(
                    "{"
                    + "\"ok\":false,"
                    + "\"mensaje\":\"Solo hay "
                    + variante.getStock()
                    + " unidades disponibles.\""
                    + "}");

            return;

        }

        response.getWriter().print(
                "{"
                + "\"ok\":true,"
                + "\"cantidad\":"
                + carrito.getCantidadItems()
                + ","
                + "\"total\":"
                + carrito.getTotal()
                + "}");

    }

    /*private void eliminar(HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

        int idVariante = Integer.parseInt(
                request.getParameter("idVariante")
        );

        HttpSession session = request.getSession();

        Carrito carrito = obtenerCarrito(session);

        carrito.eliminarProducto(idVariante);

        response.sendRedirect(
                request.getContextPath()
                + "/CarritoServlet"
        );
        /*response.setContentType("application/json");

response.getWriter().print(
    "{"
    + "\"ok\":true,"
    + "\"cantidad\":" + carrito.getCantidadItems() + ","
    + "\"total\":" + carrito.getTotal()
    + "}"
);*

    }*/
    private void eliminar(HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

        int idVariante = Integer.parseInt(
                request.getParameter("idVariante")
        );

        HttpSession session
                = request.getSession();

        Carrito carrito
                = obtenerCarrito(session);

        carrito.eliminarProducto(idVariante);

        Integer idCarrito
                = obtenerIdCarritoBD(session);

        if (idCarrito != null) {

            carritoDAO.eliminarProducto(
                    idCarrito,
                    idVariante
            );

        }

        response.sendRedirect(
                request.getContextPath()
                + "/CarritoServlet"
        );

    }

    private void listar(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session
                = request.getSession();

        Carrito carrito
                = obtenerCarrito(session);

        request.setAttribute(
                "carrito",
                carrito
        );

        request.getRequestDispatcher(
                "/views/tienda/carrito.jsp"
        ).forward(request, response);

    }

    private void vaciar(HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

        HttpSession session
                = request.getSession();

        Carrito carrito
                = obtenerCarrito(session);

        carrito.vaciar();

        response.sendRedirect(
                request.getContextPath()
                + "/CarritoServlet"
        );
        //nuev
        Integer idCarrito
                = obtenerIdCarritoBD(session);

        if (idCarrito != null) {

            carritoDAO.vaciarCarrito(
                    idCarrito
            );

        }

    }

    private void aplicarCupon(HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

        String codigo = request.getParameter("codigo");

        response.setContentType("application/json");

        Cupon cupon = cuponDAO.buscarPorCodigo(codigo);

        if (cupon == null) {

            response.getWriter().print(
                    "{"
                    + "\"ok\":false,"
                    + "\"mensaje\":\"El cupón no existe.\""
                    + "}"
            );

            return;

        }

        HttpSession session = request.getSession();

        Carrito carrito = obtenerCarrito(session);

        //carrito.aplicarCupon(cupon);
        boolean aplicado
                = carrito.aplicarCupon(cupon);

        if (!aplicado) {

            response.getWriter().print(
                    "{"
                    + "\"ok\":false,"
                    + "\"mensaje\":\"Ya existe un cupón aplicado.\""
                    + "}"
            );

            return;

        }

        response.getWriter().print(
                "{"
                + "\"ok\":true,"
                + "\"descuento\":" + carrito.getDescuento() + ","
                + "\"total\":" + carrito.getTotal()
                + "}"
        );

    }

    /*private Carrito obtenerCarrito(HttpSession session) {

        Carrito carrito
                = (Carrito) session.getAttribute("carrito");

        if (carrito == null) {

            carrito = new Carrito();

            session.setAttribute(
                    "carrito",
                    carrito
            );

        }

        return carrito;

    }*/
    private Carrito obtenerCarrito(HttpSession session) {

        Carrito carrito
                = (Carrito) session.getAttribute("carrito");

        if (carrito == null) {

            carrito = new Carrito();

            session.setAttribute("carrito", carrito);

        }

        return carrito;

    }

    //nuevo me
    private Integer obtenerIdCarritoBD(HttpSession session) {

        Cliente cliente
                = (Cliente) session.getAttribute("cliente");

        if (cliente == null) {

            return null;

        }

        return carritoDAO.obtenerOCrearCarrito(
                cliente.getIdCliente()
        );

    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
