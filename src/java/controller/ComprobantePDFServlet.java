package controller;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import model.DetalleVenta;
import model.Venta;

@WebServlet(name = "ComprobantePDFServlet", urlPatterns = {"/ComprobantePDFServlet"})
public class ComprobantePDFServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet ComprobantePDFServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet ComprobantePDFServlet at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        //processRequest(request, response);
        Venta venta
                = (Venta) request.getSession()
                        .getAttribute("ultimaVenta");

        if (venta == null) {

            response.sendRedirect(
                    request.getContextPath()
                    + "/ProductoServlet");

            return;

        }

        response.setContentType("application/pdf");

        response.setHeader(
                "Content-Disposition",
                "attachment; filename=Comprobante.pdf");

        try {

            Document document
                    = new Document();

            PdfWriter.getInstance(
                    document,
                    response.getOutputStream());

            document.open();

            Font titulo
                    = FontFactory.getFont(
                            FontFactory.HELVETICA_BOLD,
                            18);

            Font normal
                    = FontFactory.getFont(
                            FontFactory.HELVETICA,
                            12);

            Paragraph p
                    = new Paragraph(
                            "GALESS KIDS",
                            titulo);

            p.setAlignment(
                    Element.ALIGN_CENTER);

            document.add(p);

            document.add(
                    new Paragraph(" "));

            document.add(
                    new Paragraph(
                            "Comprobante de Compra",
                            titulo));

            document.add(
                    new Paragraph(
                            "Número: "
                            + venta.getNumeroComprobante(),
                            normal));

            document.add(
                    new Paragraph(
                            "Cliente: "
                            + venta.getCliente().getNombres()
                            + " "
                            + venta.getCliente().getApellidos(),
                            normal));

            document.add(
                    new Paragraph(
                            "Método de pago: "
                            + venta.getMetodoPago().getNombre(),
                            normal));

            document.add(
                    new Paragraph(" "));

            PdfPTable tabla
                    = new PdfPTable(4);

            tabla.setWidthPercentage(100);

            tabla.addCell("Producto");
            tabla.addCell("Cantidad");
            tabla.addCell("Precio");
            tabla.addCell("Subtotal");

            for (DetalleVenta d : venta.getDetalles()) {

                tabla.addCell(d.getProducto());

                tabla.addCell(
                        String.valueOf(
                                d.getCantidad()));

                tabla.addCell(
                        "S/ "
                        + d.getPrecio());

                tabla.addCell(
                        "S/ "
                        + d.getSubtotal());

            }

            document.add(tabla);

            document.add(
                    new Paragraph(" "));

            document.add(
                    new Paragraph(
                            "Subtotal: S/ "
                            + venta.getSubtotal()));

            document.add(
                    new Paragraph(
                            "Descuento: S/ "
                            + venta.getDescuento()));

            document.add(
                    new Paragraph(
                            "IGV: S/ "
                            + venta.getIgv()));

            document.add(
                    new Paragraph(
                            "TOTAL: S/ "
                            + venta.getTotal(),
                            titulo));

            document.add(
                    new Paragraph(" "));

            Paragraph gracias
                    = new Paragraph(
                            "Gracias por comprar en Galess Kids",
                            normal);

            gracias.setAlignment(
                    Element.ALIGN_CENTER);

            document.add(gracias);

            document.close();

        } catch (Exception e) {

            throw new ServletException(e);

        }

    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
