package controller;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.Date;
import model.Cupon;
import dao.CuponDAO;
import java.util.ArrayList;

import java.util.List;

@WebServlet(name = "CuponServlet", urlPatterns = {"/CuponServlet"})
public class CuponServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet CuponServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet CuponServlet at " + request.getContextPath() + "</h1>");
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

            case "nuevo":

                nuevo(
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
        String accion
                = request.getParameter(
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

        String paginaParam
                = request.getParameter(
                        "pagina"
                );

        if (paginaParam != null) {

            pagina
                    = Integer.parseInt(
                            paginaParam
                    );
        }

        int inicio
                = (pagina - 1)
                * registrosPorPagina;

        CuponDAO dao
                = new CuponDAO();

        List<Cupon> lista
                = dao.listarPaginado(
                        inicio,
                        registrosPorPagina
                );

        int totalRegistros
                = dao.totalCupones();

        int totalPaginas
                = (int) Math.ceil(
                        (double) totalRegistros
                        / registrosPorPagina
                );

        request.setAttribute(
                "listaCupones",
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
                "/views/admin/cupones.jsp"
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
        
        

    CuponDAO dao =
            new CuponDAO();

    List<Cupon> lista =
            dao.listar();

    request.setAttribute(
            "listaCupones",
            lista
    );

    request.getRequestDispatcher(
            "/views/admin/cupones.jsp"
    ).forward(
            request,
            response
    );
}*/

    private void registrar(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException,
            IOException {
        

        Cupon cupon
                = new Cupon();

        cupon.setCodigo(
                request.getParameter(
                        "codigo"
                )
        );

        cupon.setDescripcion(
                request.getParameter(
                        "descripcion"
                )
        );

        cupon.setTipoDescuento(
                request.getParameter(
                        "tipoDescuento"
                )
        );

        cupon.setValorDescuento(
                Double.parseDouble(
                        request.getParameter(
                                "valorDescuento"
                        )
                )
        );

        cupon.setFechaInicio(
                java.sql.Date.valueOf(
                        request.getParameter(
                                "fechaInicio"
                        )
                )
        );

        cupon.setFechaFin(
                java.sql.Date.valueOf(
                        request.getParameter(
                                "fechaFin"
                        )
                )
        );

        cupon.setCantidadUsos(
                Integer.parseInt(
                        request.getParameter(
                                "cantidadUsos"
                        )
                )
        );

        cupon.setActivo(
                true
        );

        CuponDAO dao
                = new CuponDAO();
   
        dao.registrar(
                cupon
        );

        response.sendRedirect(
                "CuponServlet?accion=listar"
        );
        
    }
    
    
    

   private void editar(
        HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException,
        IOException {

    int idCupon =
            Integer.parseInt(
                    request.getParameter("id")
            );

    CuponDAO dao =
            new CuponDAO();

    Cupon cupon =
            dao.buscarPorId(idCupon);

    request.setAttribute(
            "cupon",
            cupon
    );

    request.getRequestDispatcher(
            "/views/admin/cupon-form.jsp"
    ).forward(
            request,
            response
    );
}

    private void actualizar(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException,
            IOException {

        Cupon cupon
                = new Cupon();

        cupon.setIdCupon(
                Integer.parseInt(
                        request.getParameter(
                                "idCupon"
                        )
                )
        );

        cupon.setCodigo(
                request.getParameter(
                        "codigo"
                )
        );

        cupon.setDescripcion(
                request.getParameter(
                        "descripcion"
                )
        );

        cupon.setTipoDescuento(
                request.getParameter(
                        "tipoDescuento"
                )
        );

        cupon.setValorDescuento(
                Double.parseDouble(
                        request.getParameter(
                                "valorDescuento"
                        )
                )
        );

        cupon.setFechaInicio(
                java.sql.Date.valueOf(
                        request.getParameter(
                                "fechaInicio"
                        )
                )
        );

        cupon.setFechaFin(
                java.sql.Date.valueOf(
                        request.getParameter(
                                "fechaFin"
                        )
                )
        );

        cupon.setCantidadUsos(
                Integer.parseInt(
                        request.getParameter(
                                "cantidadUsos"
                        )
                )
        );

        cupon.setActivo(
                Boolean.parseBoolean(
                        request.getParameter(
                                "activo"
                        )
                )
        );
        
 

        CuponDAO dao
                = new CuponDAO();
        
        

        dao.actualizar(
                cupon
        );

        response.sendRedirect(
                "CuponServlet?accion=listar"
        );

    }
    
    
    
    
    

    private void cambiarEstado(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException,
            IOException {

        int idCupon
                = Integer.parseInt(
                        request.getParameter(
                                "id"
                        )
                );

        CuponDAO dao
                = new CuponDAO();

        dao.cambiarEstado(
                idCupon
        );

        response.sendRedirect(
                "CuponServlet?accion=listar"
        );
    }

    /*private void buscar(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException,
            IOException {

        String codigo
                = request.getParameter(
                        "codigo"
                );

        CuponDAO dao
                = new CuponDAO();

        List<Cupon> lista
                = dao.buscarPorCodigoParcial(
                        codigo
                );

        request.setAttribute(
                "listaCupones",
                lista
        );

        request.getRequestDispatcher(
                "/views/admin/cupones.jsp"
        ).forward(
                request,
                response
        );
    }*/
    private void buscar(
        HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException,
        IOException {

    String codigo =
            request.getParameter(
                    "codigo"
            );

    if (codigo == null
            || codigo.trim().isEmpty()) {

        response.sendRedirect(
                "CuponServlet?accion=listar"
        );

        return;
    }

    CuponDAO dao =
            new CuponDAO();

    Cupon cupon =
            dao.buscarPorCodigo(
                    codigo
            );

    List<Cupon> lista =
            new ArrayList<>();

    if (cupon != null) {

        lista.add(
                cupon
        );
    }

    request.setAttribute(
            "listaCupones",
            lista
    );

    request.getRequestDispatcher(
            "/views/admin/cupones.jsp"
    ).forward(
            request,
            response
    );
}

    private void nuevo(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException,
            IOException {

        request.getRequestDispatcher(
                "/views/admin/cupon-form.jsp"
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
