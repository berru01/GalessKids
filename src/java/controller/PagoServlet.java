package controller;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


import dao.MetodoPagoDAO;
import model.MetodoPago;

import java.util.List;

@WebServlet(name = "PagoServlet", urlPatterns = {"/PagoServlet"})
public class PagoServlet extends HttpServlet {

  
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet PagoServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet PagoServlet at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

   
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        //processRequest(request, response);

        String accion
                = request.getParameter(
                        "accion"
                );

        if (accion == null) {

            accion = "listar";
        }

        switch (accion) {

            case "listar":

                listar(
                        request,
                        response
                );

                break;

            case "editar":
                editar(
                        request,
                        response
                );
                break;

            case "estado":

                cambiarEstado(
                        request,
                        response
                );

                break;
                
                case "buscar":

    buscar(
            request,
            response
    );

    break;

        }
    }

    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        //processRequest(request, response);
        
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
                
                
                case "actualizar":
    actualizar(
            request,
            response
    );
    break;
        }
    }
    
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

    MetodoPagoDAO dao =
            new MetodoPagoDAO();

    List<MetodoPago> lista =
            dao.listarPaginado(
                    inicio,
                    registrosPorPagina
            );

    int totalRegistros =
            dao.totalMarcas();

    int totalPaginas =
            (int)Math.ceil(
                    (double)totalRegistros
                    /
                    registrosPorPagina
            );

    request.setAttribute(
            "listaPagos",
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
            "/views/admin/pagos.jsp"
    ).forward(
            request,
            response
    );
}
    
    
    
    //Método registrar()
    private void registrar(
        HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException,
        IOException {

    MetodoPago metodopago =
            new MetodoPago();

    metodopago.setNombre(
            request.getParameter(
                    "nombre"
            )
    );


    MetodoPagoDAO dao =
            new MetodoPagoDAO();

    String resultado =
            dao.registrar(
                    metodopago
            );

    response.sendRedirect(
            "PagoServlet?accion=listar"
    );
}

    
    
    
    
    private void editar(
        HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException,
        IOException{

    int idPago =
            Integer.parseInt(
            request.getParameter(
                    "id"
            )
    );

    MetodoPagoDAO dao =
            new MetodoPagoDAO();

    MetodoPago metodopago =
            dao.buscarPorId(
                    idPago
            );

    request.setAttribute(
            "pagoEditar",
            metodopago
    );

    listar(
            request,
            response
    );
}
    
    
    
    
    
    private void actualizar(
        HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException,
        IOException{

    MetodoPago metodopago =
            new MetodoPago();

    metodopago.setIdPago(
            Integer.parseInt(
            request.getParameter(
                    "idPago"
            )
    ));

    metodopago.setNombre(
            request.getParameter(
                    "nombre"
            )
    );



    MetodoPagoDAO dao =
            new MetodoPagoDAO();

    dao.actualizar(
            metodopago
    );

    response.sendRedirect(
            "PagoServlet?accion=listar"
    );
}
    
    
    
    
    
    
    
    private void cambiarEstado(
        HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException,
        IOException {

    int idPago =
            Integer.parseInt(
            request.getParameter(
                    "id"
            )
    );

    MetodoPagoDAO dao =
            new MetodoPagoDAO();

    dao.cambiarEstado(
            idPago
    );

    response.sendRedirect(
            "PagoServlet?accion=listar"
    );
}
    
    
    
    
    private void buscar(
        HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException,
        IOException {

    String nombre =
            request.getParameter(
                    "nombre"
            );

    MetodoPagoDAO dao =
            new MetodoPagoDAO();

    List<MetodoPago> lista =
            dao.buscarPorNombre(
                    nombre
            );

    request.setAttribute(
            "listaPagos",
            lista
    );

    request.getRequestDispatcher(
            "/views/admin/pagos.jsp"
    ).forward(
            request,
            response
    );
}

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
