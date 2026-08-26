package controller;

import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import jakarta.servlet.http.HttpSession;

import model.Compra;
import model.DetalleCompra;
import model.Usuario;

import dao.CompraDAO;



import dao.CompraDAO;
import dao.ProductoVarianteDAO;
import dao.ProveedorDAO;


import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.List;
import model.Compra;
import model.DetalleCompra;


@WebServlet(name = "CompraServlet", urlPatterns = {"/CompraServlet"})
public class CompraServlet extends HttpServlet {

    
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet CompraServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet CompraServlet at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

     CompraDAO compraDAO = new CompraDAO();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        //implementar para todos los Servlets
        HttpSession session
                = request.getSession(false);

        if (session == null
                || session.getAttribute("usuario") == null) {

            response.sendRedirect(
                    request.getContextPath()
                    + "/views/admin/login.jsp"
            );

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
                generarPDF(request, response);
                break;
        }
    }

    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        //processRequest(request, response);
         /*String accion = request.getParameter("accion");

        if ("registrar".equals(accion)) {

            registrar(request, response);

        } else if ("buscar".equals(accion)) {

            buscar(request, response);

        }*/
         String accion =
        request.getParameter(
                "accion"
        );

switch (accion) {

    case "registrar":

        registrar(
                request,
                response
        );

        break;
}
    }

    
/*private void listar(
        HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException, IOException {

    CompraDAO dao =
            new CompraDAO();

    request.setAttribute(
            "listaCompras",
            dao.listar());

    request.getRequestDispatcher(
            "views/admin/compras.jsp")
            .forward(request, response);
}*/
    
        private void listar(
        HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException,
        IOException {

    int pagina = 1;

    int registrosPorPagina = 5;

    String paginaParam =
            request.getParameter(
                    "pagina"
            );

    if(paginaParam != null){

        pagina =
                Integer.parseInt(
                        paginaParam
                );
    }

    int inicio =
            (pagina - 1)
            * registrosPorPagina;

    CompraDAO dao =
            new CompraDAO();

    List<Compra> lista =
            dao.listarPaginado(
                    inicio,
                    registrosPorPagina
            );

    int totalRegistros =
            dao.totalRegistros();

    int totalPaginas =
            (int)Math.ceil(
                    (double)totalRegistros
                    /
                    registrosPorPagina
            );

    request.setAttribute(
            "listaCompras",
            lista
    );

    request.setAttribute(
            "paginaActual",
            pagina
    );

    request.setAttribute(
            "totalPaginas",
            totalPaginas
    );

    request.getRequestDispatcher(
            "views/admin/compras.jsp"
    ).forward(
            request,
            response
    );
}
  




    
    /*private void buscar(
        HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException, IOException {

    String texto =
            request.getParameter("texto");

    request.setAttribute(
            "listaCompras",
            compraDAO.buscar(texto));

    request.getRequestDispatcher(
            "views/admin/compras.jsp")
            .forward(request, response);
}*/

private void buscar(
        HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException, IOException {

    String texto =
            request.getParameter(
                    "txtBuscar");

    CompraDAO dao =
            new CompraDAO();

    request.setAttribute(
            "listaCompras",
            dao.buscar(texto));

    request.getRequestDispatcher(
            "views/admin/compras.jsp")
            .forward(request, response);
}

    
    
    /*private void nuevo(
        HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException, IOException {

    request.getRequestDispatcher(
            "views/admin/compra-form.jsp")
            .forward(request, response);
}*/
    
    /*private void nuevo(
        HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException, IOException {

    ProductoVarianteDAO varianteDAO =
            new ProductoVarianteDAO();

    request.setAttribute(
            "listaVariantes",
            varianteDAO.listarParaCompra());

    request.getRequestDispatcher(
            "views/admin/compra-form.jsp")
            .forward(request, response);
}*/
    private void nuevo(
        HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException, IOException {

    ProductoVarianteDAO varianteDAO =
            new ProductoVarianteDAO();

    ProveedorDAO proveedorDAO =
            new ProveedorDAO();

    request.setAttribute(
            "listaVariantes",
            varianteDAO.listarParaCompra());

    request.setAttribute(
            "listaProveedores",
            proveedorDAO.listar());

    request.getRequestDispatcher(
            "views/admin/compra-form.jsp")
            .forward(request, response);
}
    
    
    private void detalle(
        HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException, IOException {

    int idCompra =
            Integer.parseInt(
                    request.getParameter("id"));

    request.setAttribute(
            "compra",
            compraDAO.buscarPorId(idCompra));

    request.getRequestDispatcher(
            "views/admin/compra-detalle.jsp")
            .forward(request, response);
}
    
    
    
    /*private void anular(
        HttpServletRequest request,
        HttpServletResponse response)
        throws IOException {

    int idCompra =
            Integer.parseInt(
                    request.getParameter("id"));

    CompraDAO dao =
            new CompraDAO();

    dao.anular(
            idCompra,
            "Compra anulada");

    response.sendRedirect(
            "CompraServlet?accion=listar");
}*/
    private void anular(
        HttpServletRequest request,
        HttpServletResponse response)
        throws IOException {

    int idCompra =
            Integer.parseInt(
                    request.getParameter("id"));

    CompraDAO dao =
            new CompraDAO();

    String resultado =
            dao.anular(
                    idCompra,
                    "Compra anulada");

    response.sendRedirect(
            request.getContextPath()
            + "/CompraServlet?accion=listar");
}
    
    
private void registrar(
        HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException, IOException {
   

    try {

        Compra compra =
                new Compra();

        compra.setIdProveedor(
                Integer.parseInt(
                        request.getParameter(
                                "idProveedor"
                        )
                )
        );

        /*
        Usuario logueado
         */
        HttpSession sesion =
                request.getSession();

        Usuario usuario =
                (Usuario) sesion.getAttribute(
                        "usuario"
                );

        compra.setIdUsuario(
                usuario.getIdUsuario()
        );

        compra.setTipoComprobante(
                request.getParameter(
                        "tipoComprobante"
                )
        );

        compra.setNumeroComprobante(
                request.getParameter(
                        "numeroComprobante"
                )
        );

        compra.setFechaCompra(
                new Date()
        );

        /*
        Totales
         */
        
        
        double total =
                Double.parseDouble(
                        request.getParameter(
                                "total"
                        )
                );
        
        //
        if (total <= 0) {

    request.setAttribute(
            "mensaje",
            "El total de la compra debe ser mayor a cero."
    );

    nuevo(
            request,
            response
    );

    return;
}

        double subtotal =
                total / 1.18;

        double igv =
                total - subtotal;

        compra.setSubtotal(
                subtotal
        );

        compra.setIgv(
                igv
        );

        compra.setTotal(
                total
        );

        /*
        Detalle
         */
        String[] variantes =
                request.getParameterValues(
                        "idVariante[]"
                );

        String[] cantidades =
                request.getParameterValues(
                        "cantidad[]"
                );

        String[] precios =
                request.getParameterValues(
                        "precioCompra[]"
                );
        
        
        //
        if (variantes == null
        || variantes.length == 0) {

    request.setAttribute(
            "mensaje",
            "Debe agregar al menos un producto a la compra."
    );

    nuevo(
            request,
            response
    );

    return;
}

        List<DetalleCompra> detalles =
                new ArrayList<>();

        for (int i = 0;
                i < variantes.length;
                i++) {

            DetalleCompra detalle =
                    new DetalleCompra();

            detalle.setIdVariante(
                    Integer.parseInt(
                            variantes[i]
                    )
            );

            detalle.setCantidad(
                    Integer.parseInt(
                            cantidades[i]
                    )
            );

            detalle.setPrecio(
                    Double.parseDouble(
                            precios[i]
                    )
            );

            detalle.setSubtotal(
                    detalle.getCantidad()
                    * detalle.getPrecio()
            );

            detalles.add(
                    detalle
            );
        }

        compra.setDetalles(
                detalles
        );

        CompraDAO compraDAO =
                new CompraDAO();

        String resultado =
                compraDAO.registrar(
                        compra
                );

        if ("OK".equals(resultado)) {

            response.sendRedirect(
                    request.getContextPath()
                    + "/CompraServlet?accion=listar"
            );

        } else {

            request.setAttribute(
                    "mensaje",
                    "Error al registrar compra"
            );

            nuevo(
                    request,
                    response
            );
        }

    } catch (Exception e) {

        e.printStackTrace();

        request.setAttribute(
                "mensaje",
                "Error al registrar compra"
        );

        nuevo(
                request,
                response
        );
    }
}


private void ver(
        HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException, IOException {

    int idCompra =
            Integer.parseInt(
                    request.getParameter("id"));

    CompraDAO dao =
            new CompraDAO();

    Compra compra =
            dao.buscarPorId(idCompra);

    request.setAttribute(
            "compra",
            compra);

    request.getRequestDispatcher(
            "views/admin/compra-ver.jsp")
            .forward(request, response);
}


/*private void generarPDF(
        HttpServletRequest request,
        HttpServletResponse response)
        throws IOException {

    int idCompra =
            Integer.parseInt(
                    request.getParameter("id"));

    CompraDAO dao =
            new CompraDAO();

    Compra compra =
            dao.buscarPorId(idCompra);

    response.setContentType(
            "application/pdf");

    response.setHeader(
            "Content-Disposition",
            "inline; filename=Compra_"
            + idCompra + ".pdf");

    try {

        Document document =
                new Document();

        PdfWriter.getInstance(
                document,
                response.getOutputStream());

        document.open();

        document.add(
                new Paragraph(
                        "REPORTE DE COMPRA"));

        document.add(
                new Paragraph(
                        " "));

        document.add(
                new Paragraph(
                        "ID Compra: "
                        + compra.getIdCompra()));

        document.add(
                new Paragraph(
                        "Comprobante: "
                        + compra.getTipoComprobante()
                        + " - "
                        + compra.getNumeroComprobante()));

        document.add(
                new Paragraph(
                        "Fecha: "
                        + compra.getFechaCompra()));

        document.add(
                new Paragraph(
                        "Total: S/. "
                        + compra.getTotal()));

        document.close();

    } catch (Exception e) {

        e.printStackTrace();
    }
}*/
private void generarPDF(
        HttpServletRequest request,
        HttpServletResponse response)
        throws IOException {
    
    System.out.println(
        request.getQueryString());
    String id =
            request.getParameter("id");

    if (id == null
            || id.trim().isEmpty()) {

        response.getWriter().println(
                "ID de compra no recibido");

        return;
    }

    

    int idCompra =
            Integer.parseInt(
                    request.getParameter("id"));

    CompraDAO dao =
            new CompraDAO();

    Compra compra =
            dao.buscarPorId(idCompra);

    response.setContentType(
            "application/pdf");

    response.setHeader(
            "Content-Disposition",
            "inline; filename=compra_"
            + idCompra
            + ".pdf");

    Document documento =
            new Document();

    try {

        PdfWriter.getInstance(
                documento,
                response.getOutputStream());

        documento.open();

        documento.add(
                new Paragraph(
                        "REPORTE DE COMPRA"));

        documento.add(
                new Paragraph(
                        "--------------------------------"));

        documento.add(
                new Paragraph(
                        "Compra N°: "
                        + compra.getIdCompra()));

        documento.add(
                new Paragraph(
                        "Comprobante: "
                        + compra.getTipoComprobante()
                        + " - "
                        + compra.getNumeroComprobante()));

        documento.add(
                new Paragraph(
                        "Fecha: "
                        + compra.getFechaCompra()));

        documento.add(
                new Paragraph(
                        "Total: S/. "
                        + compra.getTotal()));

        documento.add(
                new Paragraph(" "));

        PdfPTable tabla =
                new PdfPTable(4);

        tabla.addCell("Variante");
        tabla.addCell("Cantidad");
        tabla.addCell("Precio");
        tabla.addCell("Subtotal");

        for (DetalleCompra d :
                compra.getDetalles()) {

            tabla.addCell(
                    String.valueOf(
                            d.getIdVariante()));

            tabla.addCell(
                    String.valueOf(
                            d.getCantidad()));

            tabla.addCell(
                    String.valueOf(
                            d.getPrecio()));

            tabla.addCell(
                    String.valueOf(
                            d.getSubtotal()));
        }

        documento.add(tabla);

        documento.close();

    } catch (Exception e) {

        e.printStackTrace();
    }
}


    
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
