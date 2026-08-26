package controller;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


import dao.MarcaDAO;
import model.Marca;

import java.util.List;

/**
 *
 * @author joebe
 */
@WebServlet(name = "MarcaServlet", urlPatterns = {"/MarcaServlet"})
public class MarcaServlet extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet MarcaServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet MarcaServlet at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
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

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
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
    
    
    
    
    /*private void listar(
        HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException,
        IOException {

    MarcaDAO dao =
            new MarcaDAO();

    List<Marca> lista =
            dao.listar();

    request.setAttribute(
            "listaMarcas",
            lista
    );

    request.getRequestDispatcher(
            "/views/admin/marcas.jsp"
    ).forward(
            request,
            response
    );
    
    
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

    MarcaDAO dao =
            new MarcaDAO();

    List<Marca> lista =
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
            "listaMarcas",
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
            "/views/admin/marcas_1.jsp"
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

    Marca marca =
            new Marca();

    marca.setNombre(
            request.getParameter(
                    "nombre"
            )
    );


    MarcaDAO dao =
            new MarcaDAO();

    String resultado =
            dao.registrar(
                    marca
            );

    response.sendRedirect(
            "MarcaServlet?accion=listar"
    );
}

    
    
    
    
    private void editar(
        HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException,
        IOException{

    int idMarca =
            Integer.parseInt(
            request.getParameter(
                    "id"
            )
    );

    MarcaDAO dao =
            new MarcaDAO();

    Marca marca =
            dao.buscarPorId(
                    idMarca
            );

    request.setAttribute(
            "marcaEditar",
            marca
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

    Marca marca =
            new Marca();

    marca.setIdMarca(
            Integer.parseInt(
            request.getParameter(
                    "idMarca"
            )
    ));

    marca.setNombre(
            request.getParameter(
                    "nombre"
            )
    );



    MarcaDAO dao =
            new MarcaDAO();

    dao.actualizar(
            marca
    );

    response.sendRedirect(
            "MarcaServlet?accion=listar"
    );
}
    
    
    
    
    
    
    
    private void cambiarEstado(
        HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException,
        IOException {

    int idMarca =
            Integer.parseInt(
            request.getParameter(
                    "id"
            )
    );

    MarcaDAO dao =
            new MarcaDAO();

    dao.cambiarEstado(
            idMarca
    );

    response.sendRedirect(
            "MarcaServlet?accion=listar"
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

    MarcaDAO dao =
            new MarcaDAO();

    List<Marca> lista =
            dao.buscarPorNombre(
                    nombre
            );

    request.setAttribute(
            "listaMarcas",
            lista
    );

    request.getRequestDispatcher(
            "/views/admin/marcas_1.jsp"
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
