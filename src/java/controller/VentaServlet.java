package controller;

import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import model.Venta;
import model.DetalleVenta;
import model.Usuario;

import dao.VentaDAO;

import dao.ProductoVarianteDAO;
import dao.ClienteDAO;
import dao.MetodoPagoDAO;
import jakarta.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.List;

import com.itextpdf.text.Image;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import dao.CuponDAO;
import model.Cupon;

@WebServlet(name = "VentaServlet", urlPatterns = {"/VentaServlet"})
public class VentaServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet VentaServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet VentaServlet at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session
                = request.getSession(false);

        if (session == null
                || session.getAttribute(
                        "usuario") == null) {

            response.sendRedirect(
                    request.getContextPath()
                    + "/views/admin/login.jsp");

            return;
        }

        String accion
                = request.getParameter(
                        "accion");

        if (accion == null) {
            accion = "listar";
        }

        switch (accion) {

            case "nuevo":
                nuevo(request, response);
                break;

            case "buscar":
                buscar(request, response);
                break;

            case "ver":
                ver(request, response);
                break;

            case "anular":
                anular(request, response);
                break;

            default:
                listar(request, response);
                break;

            case "pdf":
                generarPDF(
                        request,
                        response);
                break;

        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accion
                = request.getParameter(
                        "accion");

        if ("registrar".equals(
                accion)) {

            registrar(
                    request,
                    response);
        }
    }

    private void listar(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int pagina = 1;

        int registrosPorPagina = 10;

        String p
                = request.getParameter(
                        "pagina");

        if (p != null
                && !p.isEmpty()) {

            pagina
                    = Integer.parseInt(
                            p);
        }

        int inicio
                = (pagina - 1)
                * registrosPorPagina;

        VentaDAO dao
                = new VentaDAO();

        List<Venta> lista
                = dao.listarPaginado(
                        inicio,
                        registrosPorPagina);

        int totalRegistros
                = dao.contar();

        int totalPaginas
                = (int) Math.ceil(
                        (double) totalRegistros
                        / registrosPorPagina);

        request.setAttribute(
                "listaVentas",
                lista);

        request.setAttribute(
                "paginaActual",
                pagina);

        request.setAttribute(
                "totalPaginas",
                totalPaginas);

        request.getRequestDispatcher(
                "views/admin/ventas.jsp")
                .forward(
                        request,
                        response);
    }

    private void nuevo(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        ClienteDAO clienteDAO
                = new ClienteDAO();

        MetodoPagoDAO metodoPagoDAO
                = new MetodoPagoDAO();

        /*PENDIENTE*/
        CuponDAO cuponDAO
                = new CuponDAO();

        request.setAttribute(
                "listaCupones",
                cuponDAO.listarActivos());

        ProductoVarianteDAO varianteDAO
                = new ProductoVarianteDAO();

        request.setAttribute(
                "listaClientes",
                clienteDAO.listar());

        request.setAttribute(
                "listaMetodosPago",
                metodoPagoDAO.listar());

        /*PENDIENTE*/
        request.setAttribute(
                "listaCupones",
                cuponDAO.listarActivos());

        request.setAttribute(
                "listaVariantes",
                varianteDAO.listar());

        request.getRequestDispatcher(
                "views/admin/venta-form.jsp")
                .forward(
                        request,
                        response);
    }

    private void registrar(
            HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

        HttpSession session
                = request.getSession();

        Usuario usuario
                = (Usuario) session.getAttribute(
                        "usuario");

        Venta venta
                = new Venta();

        venta.setIdCliente(
                Integer.parseInt(
                        request.getParameter(
                                "idCliente")));

        venta.setIdUsuario(
                usuario.getIdUsuario());

        venta.setIdMetodoPago(
                Integer.parseInt(
                        request.getParameter(
                                "idPago")));

        /* PENDIENTE*/
        String idCupon
                = request.getParameter(
                        "idCupon");

        if (idCupon != null
                && !idCupon.isEmpty()) {

            venta.setIdCupon(
                    Integer.parseInt(
                            idCupon));
        }

        venta.setOrigenVenta(
                "TIENDA_FISICA");

        venta.setTipoComprobante(
                request.getParameter(
                        "tipoComprobante"));

        venta.setSerie(
                request.getParameter(
                        "serie"));

        venta.setCorrelativo(
                request.getParameter(
                        "correlativo"));

        venta.setNumeroComprobante(
                request.getParameter(
                        "numeroComprobante"));

        venta.setSubtotal(
                Double.parseDouble(
                        request.getParameter(
                                "subtotal")));

        venta.setIgv(
                Double.parseDouble(
                        request.getParameter(
                                "igv")));

        venta.setDescuento(
                Double.parseDouble(
                        request.getParameter(
                                "descuento")));

        venta.setTotal(
                Double.parseDouble(
                        request.getParameter(
                                "total")));

        String[] variantes
                = request.getParameterValues(
                        "idVariante[]");

        String[] cantidades
                = request.getParameterValues(
                        "cantidad[]");

        String[] precios
                = request.getParameterValues(
                        "precioVenta[]");

        List<DetalleVenta> detalles
                = new ArrayList<>();

        for (int i = 0;
                i < variantes.length;
                i++) {

            DetalleVenta detalle
                    = new DetalleVenta();

            detalle.setIdVariante(
                    Integer.parseInt(
                            variantes[i]));

            detalle.setCantidad(
                    Integer.parseInt(
                            cantidades[i]));

            detalle.setPrecio(
                    Double.parseDouble(
                            precios[i]));

            detalle.setSubtotal(
                    detalle.getCantidad()
                    * detalle.getPrecio());

            detalles.add(
                    detalle);
        }

        venta.setDetalles(
                detalles);

        VentaDAO dao
                = new VentaDAO();

        dao.registrar(
                venta);

        response.sendRedirect(
                request.getContextPath()
                + "/VentaServlet");
    }

    private void buscar(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String texto
                = request.getParameter(
                        "txtBuscar");

        VentaDAO dao
                = new VentaDAO();

        request.setAttribute(
                "listaVentas",
                dao.buscar(
                        texto));

        request.getRequestDispatcher(
                "views/admin/ventas.jsp")
                .forward(
                        request,
                        response);
    }

    private void ver(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int idVenta
                = Integer.parseInt(
                        request.getParameter(
                                "id"));

        VentaDAO dao
                = new VentaDAO();

        request.setAttribute(
                "venta",
                dao.buscarPorId(
                        idVenta));

        request.getRequestDispatcher(
                "views/admin/venta-ver.jsp")
                .forward(
                        request,
                        response);
    }

    private void anular(
            HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

        int idVenta
                = Integer.parseInt(
                        request.getParameter(
                                "id"));

        VentaDAO dao
                = new VentaDAO();

        dao.anular(
                idVenta);

        response.sendRedirect(
                request.getContextPath()
                + "/VentaServlet");
    }

    private void generarPDF(
            HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

        try {

            String id
                    = request.getParameter(
                            "id");

            if (id == null
                    || id.trim().isEmpty()) {

                response.getWriter().println(
                        "ID de venta no recibido");

                return;
            }

            int idVenta
                    = Integer.parseInt(
                            id);

            VentaDAO dao
                    = new VentaDAO();

            Venta venta
                    = dao.buscarPorId(
                            idVenta);

            if (venta == null) {

                response.getWriter().println(
                        "Venta no encontrada");

                return;
            }

            response.setContentType(
                    "application/pdf");

            response.setHeader(
                    "Content-Disposition",
                    "inline; filename=venta_"
                    + idVenta
                    + ".pdf");

            Document document
                    = new Document();

            PdfWriter.getInstance(
                    document,
                    response.getOutputStream());

            document.open();

            try {

                String rutaLogo
                        = getServletContext()
                                .getRealPath(
                                        "/assets/img/logo.png");

                Image logo
                        = Image.getInstance(
                                rutaLogo);

                logo.scaleToFit(
                        90,
                        90);

                logo.setAlignment(
                        Element.ALIGN_CENTER);

                document.add(
                        logo);

            } catch (Exception ex) {

                System.out.println(
                        "Logo no encontrado");
            }

            Font tituloFont
                    = new Font(
                            Font.FontFamily.HELVETICA,
                            18,
                            Font.BOLD);

            Paragraph empresa
                    = new Paragraph(
                            "GALESS KIDS",
                            tituloFont);

            empresa.setAlignment(
                    Element.ALIGN_CENTER);

            document.add(
                    empresa);

            Paragraph subtitulo
                    = new Paragraph(
                            "Sistema de Gestión Comercial");

            subtitulo.setAlignment(
                    Element.ALIGN_CENTER);

            document.add(
                    subtitulo);

            document.add(
                    new Paragraph(" "));

            PdfPTable datosVenta
                    = new PdfPTable(2);

            datosVenta.setWidthPercentage(
                    100);

            datosVenta.addCell(
                    "Venta N°");

            datosVenta.addCell(
                    String.valueOf(
                            venta.getIdVenta()));

            datosVenta.addCell(
                    "Fecha");

            datosVenta.addCell(
                    String.valueOf(
                            venta.getFechaVenta()));

            datosVenta.addCell(
                    "Comprobante");

            datosVenta.addCell(
                    venta.getTipoComprobante()
                    + " - "
                    + venta.getNumeroComprobante());

            datosVenta.addCell(
                    "Estado");

            datosVenta.addCell(
                    venta.getEstado());

            document.add(
                    datosVenta);

            document.add(
                    new Paragraph(" "));

            PdfPTable cliente
                    = new PdfPTable(2);

            cliente.setWidthPercentage(
                    100);

            cliente.addCell(
                    "Cliente");

            cliente.addCell(
                    venta.getCliente()
                            .getNombres()
                    + " "
                    + venta.getCliente()
                            .getApellidos());

            cliente.addCell(
                    "Atendido por");

            cliente.addCell(
                    venta.getUsuario()
                            .getNombres()
                    + " "
                    + venta.getUsuario()
                            .getApellidos());

            cliente.addCell(
                    "Método de Pago");

            cliente.addCell(
                    venta.getMetodoPago()
                            .getNombre());

            document.add(
                    cliente);

            document.add(
                    new Paragraph(" "));

            Paragraph detalleTitulo
                    = new Paragraph(
                            "DETALLE DE PRODUCTOS");

            detalleTitulo.setAlignment(
                    Element.ALIGN_CENTER);

            document.add(
                    detalleTitulo);

            document.add(
                    new Paragraph(" "));

            PdfPTable tabla
                    = new PdfPTable(4);

            tabla.setWidthPercentage(
                    100);

            tabla.setWidths(
                    new float[]{
                        5,
                        1,
                        2,
                        2
                    });

            Font headerFont
                    = new Font(
                            Font.FontFamily.HELVETICA,
                            10,
                            Font.BOLD);

            tabla.addCell(
                    new Phrase(
                            "Producto",
                            headerFont));

            tabla.addCell(
                    new Phrase(
                            "Cant.",
                            headerFont));

            tabla.addCell(
                    new Phrase(
                            "Precio",
                            headerFont));

            tabla.addCell(
                    new Phrase(
                            "Subtotal",
                            headerFont));

            for (DetalleVenta d
                    : venta.getDetalles()) {

                tabla.addCell(
                        d.getProducto()
                        + " - "
                        + d.getTalla()
                        + " - "
                        + d.getColor());

                tabla.addCell(
                        String.valueOf(
                                d.getCantidad()));

                tabla.addCell(
                        String.format(
                                "S/. %.2f",
                                d.getPrecio()));

                tabla.addCell(
                        String.format(
                                "S/. %.2f",
                                d.getSubtotal()));
            }

            document.add(
                    tabla);

            document.add(
                    new Paragraph(" "));

            PdfPTable resumen
                    = new PdfPTable(2);

            resumen.setWidthPercentage(
                    35);

            resumen.setHorizontalAlignment(
                    Element.ALIGN_RIGHT);

            resumen.addCell(
                    "Subtotal");

            resumen.addCell(
                    "S/. "
                    + venta.getSubtotal());

            resumen.addCell(
                    "IGV");

            resumen.addCell(
                    "S/. "
                    + venta.getIgv());

            resumen.addCell(
                    "Descuento");

            resumen.addCell(
                    "S/. "
                    + venta.getDescuento());

            resumen.addCell(
                    "TOTAL");

            resumen.addCell(
                    "S/. "
                    + venta.getTotal());

            document.add(
                    resumen);

            document.add(
                    new Paragraph(" "));

            Paragraph pie
                    = new Paragraph(
                            "Documento generado por Galess Kids");

            pie.setAlignment(
                    Element.ALIGN_CENTER);

            document.add(
                    pie);

            document.close();

        } catch (Exception e) {

            System.out.println(
                    e.getMessage());

            response.getWriter().println(
                    "Error al generar PDF");
        }

    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
