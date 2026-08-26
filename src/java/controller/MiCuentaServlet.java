package controller;

import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import dao.ClienteDAO;
import dao.VentaDAO;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Cliente;
import model.DetalleVenta;
import model.Venta;

@WebServlet(name = "MiCuentaServlet", urlPatterns = {"/MiCuentaServlet"})
public class MiCuentaServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet MiCuentaServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet MiCuentaServlet at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        //processRequest(request, response);

        HttpSession session
                = request.getSession(false);

        if (session == null
                || session.getAttribute("cliente") == null) {

            response.sendRedirect(
                    request.getContextPath()
                    + "/ClienteServlet?accion=login");

            return;
        }

        String accion
                = request.getParameter("accion");

        if (accion == null) {

            accion = "perfil";

        }

        switch (accion) {

            case "perfil":

                perfil(request, response);

                break;
                
                case "editarPerfil":
    editarPerfil(request, response);
    break;

            case "pedidos":

                pedidos(request, response);

                break;

            case "pedido":

                verPedido(request, response);

                break;

            case "logout":

                logout(request, response);

                break;

            case "pdf":
                generarPDF(request, response);
                break;

            case "cambiarPassword":
                cambiarPassword(request, response);
                break;

            default:

                perfil(request, response);

                break;

        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accion = request.getParameter("accion");

        switch (accion) {

            /*case "actualizarPerfil":
                actualizarPerfil(request, response);
                break;*/
            case "actualizarPerfil":
    actualizarPerfil(request, response);
    break;

            case "guardarPassword":
                guardarPassword(request, response);
                break;

        }
    }
    
    
    private void editarPerfil(
        HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException, IOException {

    HttpSession session = request.getSession();

    Cliente clienteSesion =
            (Cliente) session.getAttribute("cliente");

    ClienteDAO dao = new ClienteDAO();

    Cliente cliente = dao.obtenerPerfil(
            clienteSesion.getIdCliente());

    request.setAttribute("cliente", cliente);

    request.getRequestDispatcher(
            "/views/tienda/perfil-editar.jsp")
            .forward(request, response);
}
    
    
    
    
    private void actualizarPerfil(
        HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException, IOException {

    HttpSession session = request.getSession();

    Cliente clienteSesion =
            (Cliente) session.getAttribute("cliente");

    Cliente cliente = new Cliente();

    cliente.setIdCliente(clienteSesion.getIdCliente());
    cliente.setNombres(request.getParameter("nombres"));
    cliente.setApellidos(request.getParameter("apellidos"));
    cliente.setDni(request.getParameter("dni"));
    cliente.setTelefono(request.getParameter("telefono"));
    cliente.setDireccion(request.getParameter("direccion"));

    ClienteDAO dao = new ClienteDAO();

    boolean ok = dao.actualizarPerfil(cliente);

    if (ok) {

        request.setAttribute("success",
                "Perfil actualizado correctamente.");

    } else {

        request.setAttribute("error",
                "No se pudo actualizar el perfil.");
    }

    perfil(request, response);
}

    /*private void pedidos(
        HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException, IOException {

    HttpSession session =
            request.getSession(false);

    Cliente cliente =
            (Cliente) session.getAttribute("cliente");

    if (cliente == null) {

        response.sendRedirect(
                request.getContextPath()
                + "/ClienteServlet?accion=login");

        return;

    }

    int idVenta =
            Integer.parseInt(
                    request.getParameter("id"));

    VentaDAO dao =
            new VentaDAO();

    Venta pedido =
            dao.buscarPedidoWeb(idVenta);

    /*
     Seguridad:
     El cliente solo puede abrir sus propios pedidos.
     /

    if (pedido == null
            || pedido.getCliente().getIdCliente()
            != cliente.getIdCliente()) {

        response.sendRedirect(
                request.getContextPath()
                + "/MiCuentaServlet?accion=pedidos");

        return;

    }

    request.setAttribute(
            "pedido",
            pedido);

    request.getRequestDispatcher(
            "/views/tienda/pedido-detalle.jsp")
            .forward(
                    request,
                    response);

}*/
 /*private void perfil(
        HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException, IOException {

}*/
    /*private void perfil(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session
                = request.getSession();

        Cliente cliente
                = (Cliente) session.getAttribute(
                        "cliente");

        request.setAttribute(
                "cliente",
                cliente);

        request.getRequestDispatcher(
                "/views/tienda/cuenta.jsp")
                .forward(
                        request,
                        response);

    }*/
    
   private void perfil(
        HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException, IOException {

    HttpSession session =
            request.getSession();

    Cliente clienteSesion =
            (Cliente) session.getAttribute("cliente");

    ClienteDAO dao =
            new ClienteDAO();

    Cliente cliente =
            dao.obtenerPerfil(
                    clienteSesion.getIdCliente());

    request.setAttribute(
            "cliente",
            cliente);

    request.getRequestDispatcher(
            "/views/tienda/cuenta.jsp")
            .forward(request, response);

}

    /*private void pedidos(
        HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException, IOException {

}*/
    private void pedidos(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session
                = request.getSession();

        Cliente cliente
                = (Cliente) session.getAttribute(
                        "cliente");

        VentaDAO dao
                = new VentaDAO();

        request.setAttribute(
                "cliente",
                cliente);

        request.setAttribute(
                "listaPedidos",
                dao.listarPedidosCliente(
                        cliente.getIdCliente()));

        request.getRequestDispatcher(
                "/views/tienda/mis-pedidos.jsp")
                .forward(
                        request,
                        response);

    }

    /* private void verPedido(
        HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException, IOException {

}*/
    private void verPedido(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session
                = request.getSession(false);

        Cliente cliente
                = (Cliente) session.getAttribute("cliente");

        if (cliente == null) {

            response.sendRedirect(
                    request.getContextPath()
                    + "/ClienteServlet?accion=login");

            return;

        }

        int idVenta
                = Integer.parseInt(
                        request.getParameter("id"));

        VentaDAO dao
                = new VentaDAO();

        Venta pedido
                = dao.buscarPedidoWeb(idVenta);

        if (pedido == null
                || pedido.getCliente().getIdCliente()
                != cliente.getIdCliente()) {

            response.sendRedirect(
                    request.getContextPath()
                    + "/MiCuentaServlet?accion=pedidos");

            return;

        }

        pedido.setDetalles(
                dao.listarDetallePedido(
                        idVenta));

        request.setAttribute(
                "pedido",
                pedido);

        request.getRequestDispatcher(
                "/views/tienda/pedido-detalle.jsp")
                .forward(
                        request,
                        response);

    }

    /*private void password(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

    }*/

    private void cambiarPassword(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher(
                "/views/tienda/cambiar-password.jsp")
                .forward(request, response);

    }

    private void guardarPassword(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session
                = request.getSession(false);

        Cliente cliente
                = (Cliente) session.getAttribute("cliente");

        if (cliente == null) {

            response.sendRedirect(
                    request.getContextPath()
                    + "/LoginClienteServlet");

            return;

        }

        String actual
                = request.getParameter(
                        "passwordActual");

        String nueva
                = request.getParameter(
                        "passwordNueva");

        String confirmar
                = request.getParameter(
                        "confirmarPassword");

        //==============================
        // Validaciones
        //==============================
        if (!nueva.equals(confirmar)) {

            request.setAttribute(
                    "error",
                    "Las contraseñas no coinciden.");

            cambiarPassword(request, response);

            return;

        }

        if (nueva.length() < 8) {

            request.setAttribute(
                    "error",
                    "La nueva contraseña debe tener al menos 8 caracteres.");

            cambiarPassword(request, response);

            return;

        }

        if (actual.equals(nueva)) {

            request.setAttribute(
                    "error",
                    "La nueva contraseña debe ser diferente de la actual.");

            cambiarPassword(request, response);

            return;

        }

        ClienteDAO dao
                = new ClienteDAO();

        boolean ok
                = dao.cambiarPassword(
                        cliente.getIdCliente(),
                        actual,
                        nueva);

        if (ok) {

            request.setAttribute(
                    "success",
                    "Contraseña actualizada correctamente.");

        } else {

            request.setAttribute(
                    "error",
                    "La contraseña actual es incorrecta.");

        }

        cambiarPassword(request, response);

    }


    /*private void logout(
        HttpServletRequest request,
        HttpServletResponse response)
        throws IOException {

    HttpSession session =
            request.getSession(false);

    if (session != null) {

        session.invalidate();

    }

    response.sendRedirect(
            request.getContextPath()
            + "/");

}*/

private void logout(
        HttpServletRequest request,
        HttpServletResponse response)
        throws IOException {

    HttpSession session =
            request.getSession(false);

    if (session != null) {

        session.removeAttribute("cliente");
        session.removeAttribute("carrito");
        session.invalidate();

    }

    response.sendRedirect(
            request.getContextPath() + "/InicioServlet");

}



    private void generarPDF(
            HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

        HttpSession session = request.getSession(false);

        Cliente cliente
                = (Cliente) session.getAttribute("cliente");

        if (cliente == null) {

            response.sendRedirect(
                    request.getContextPath()
                    + "/views/login.jsp");

            return;
        }

        int idVenta
                = Integer.parseInt(
                        request.getParameter("id"));

        VentaDAO dao
                = new VentaDAO();

        Venta pedido
                = dao.buscarPedidoCliente(
                        idVenta,
                        cliente.getIdCliente());

        if (pedido == null) {

            response.getWriter().println(
                    "Pedido no encontrado.");

            return;
        }

        response.setContentType(
                "application/pdf");

        response.setHeader(
                "Content-Disposition",
                "attachment; filename=pedido_"
                + pedido.getIdVenta()
                + ".pdf");

        try {

            Document document
                    = new Document();

            PdfWriter.getInstance(
                    document,
                    response.getOutputStream());

            document.open();

            document.add(
                    new Paragraph(
                            "GALESS KIDS"));

            document.add(
                    new Paragraph(
                            "Comprobante de Compra"));

            document.add(
                    new Paragraph(" "));

            document.add(
                    new Paragraph(
                            "Pedido N°: "
                            + pedido.getIdVenta()));

            document.add(
                    new Paragraph(
                            "Fecha: "
                            + pedido.getFechaVenta()));

            document.add(
                    new Paragraph(
                            "Cliente: "
                            + pedido.getCliente().getNombres()
                            + " "
                            + pedido.getCliente().getApellidos()));

            document.add(
                    new Paragraph(
                            "Estado: "
                            + pedido.getEstadoPedido()));

            document.add(
                    new Paragraph(" "));

            PdfPTable tabla
                    = new PdfPTable(4);

            tabla.setWidthPercentage(100);

            tabla.addCell("Producto");
            tabla.addCell("Cantidad");
            tabla.addCell("Precio");
            tabla.addCell("Subtotal");

            for (DetalleVenta d : pedido.getDetalles()) {

                tabla.addCell(
                        d.getProducto());

                tabla.addCell(
                        String.valueOf(
                                d.getCantidad()));

                tabla.addCell(
                        "S/. "
                        + d.getPrecio());

                tabla.addCell(
                        "S/. "
                        + d.getSubtotal());

            }

            document.add(tabla);

            document.add(
                    new Paragraph(" "));

            document.add(
                    new Paragraph(
                            "Subtotal : S/. "
                            + pedido.getSubtotal()));

            document.add(
                    new Paragraph(
                            "IGV : S/. "
                            + pedido.getIgv()));

            document.add(
                    new Paragraph(
                            "Descuento : S/. "
                            + pedido.getDescuento()));

            document.add(
                    new Paragraph(
                            "TOTAL : S/. "
                            + pedido.getTotal()));

            document.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
