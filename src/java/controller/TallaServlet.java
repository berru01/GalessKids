package controller;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


import dao.TallaDAO;
import model.Talla;

import java.util.List;
/**
 *
 * @author joebe
 */
@WebServlet(name = "TallaServlet", urlPatterns = {"/TallaServlet"})
public class TallaServlet extends HttpServlet {

    
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet TallaServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet TallaServlet at " + request.getContextPath() + "</h1>");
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

    TallaDAO dao =
            new TallaDAO();

    List<Talla> lista =
            dao.listarPaginado(
                    inicio,
                    registrosPorPagina
            );

    int totalRegistros =
            dao.totalTallas();

    int totalPaginas =
            (int)Math.ceil(
                    (double)totalRegistros
                    /
                    registrosPorPagina
            );

    request.setAttribute(
            "listaTallas",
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
            "/views/admin/tallas.jsp"
    ).forward(
            request,
            response
    );
}
        /*private void listar(
        HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException,
        IOException {

    TallaDAO dao =
            new TallaDAO();

    List<Talla> lista =
            dao.listar();

    request.setAttribute(
            "listaTallas",
            lista
    );

    request.getRequestDispatcher(
            "/views/admin/tallas.jsp"
    ).forward(
            request,
            response
    );
    
    
}*/
    
    
    
    //Método registrar()
    private void registrar(
        HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException,
        IOException {

    Talla talla =
            new Talla();

    talla.setNombre(
            request.getParameter(
                    "nombre"
            )
    );


    TallaDAO dao =
            new TallaDAO();

    String resultado =
            dao.registrar(
                    talla
            );

    response.sendRedirect(
            "TallaServlet?accion=listar"
    );
}

    
    
    
    
    private void editar(
        HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException,
        IOException{

    int idTalla =
            Integer.parseInt(
            request.getParameter(
                    "id"
            )
    );

    TallaDAO dao =
            new TallaDAO();

    Talla talla =
            dao.buscarPorId(
                    idTalla
            );

    request.setAttribute(
            "tallaEditar",
            talla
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

    Talla talla =
            new Talla();

    talla.setIdTalla(
            Integer.parseInt(
            request.getParameter(
                    "idTalla"
            )
    ));

    talla.setNombre(
            request.getParameter(
                    "nombre"
            )
    );



    TallaDAO dao =
            new TallaDAO();

    dao.actualizar(
            talla
    );

    response.sendRedirect(
            "TallaServlet?accion=listar"
    );
}
    
    
    
    
    
    
    
    private void cambiarEstado(
        HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException,
        IOException {

    int idTalla =
            Integer.parseInt(
            request.getParameter(
                    "id"
            )
    );

    TallaDAO dao =
            new TallaDAO();

    dao.cambiarEstado(
            idTalla
    );

    response.sendRedirect(
            "TallaServlet?accion=listar"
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

    TallaDAO dao =
            new TallaDAO();

    List<Talla> lista =
            dao.buscarPorNombre(
                    nombre
            );

    request.setAttribute(
            "listaTallas",
            lista
    );

    request.getRequestDispatcher(
            "/views/admin/tallas.jsp"
    ).forward(
            request,
            response
    );
}

    
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
