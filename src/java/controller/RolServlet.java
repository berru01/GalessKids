package controller;

import dao.RolDAO;
import model.Rol;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "RolServlet", urlPatterns = {"/RolServlet"})
public class RolServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet RolServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet RolServlet at " + request.getContextPath() + "</h1>");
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

            case "nuevo":

                nuevo(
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

            default:

                listar(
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

        RolDAO dao
                = new RolDAO();

        int pagina = 1;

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

        int registrosPorPagina = 10;

        int inicio
                = (pagina - 1)
                * registrosPorPagina;

        int totalRegistros
                = dao.contarRoles();

        int totalPaginas
                = (int) Math.ceil(
                        (double) totalRegistros
                        / registrosPorPagina
                );

        request.setAttribute(
                "listaRoles",
                dao.listarPaginado(
                        inicio,
                        registrosPorPagina
                )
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
                "/views/admin/roles.jsp"
        ).forward(
                request,
                response
        );
    }

    private void buscar(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException,
            IOException {

        String busqueda
                = request.getParameter(
                        "txtBuscar"
                );

        RolDAO dao
                = new RolDAO();

        request.setAttribute(
                "listaRoles",
                dao.buscar(
                        busqueda
                )
        );

        request.getRequestDispatcher(
                "/views/admin/roles.jsp"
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
                "/views/admin/rol-form.jsp"
        ).forward(
                request,
                response
        );
    }

    private void editar(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException,
            IOException {

        int idRol
                = Integer.parseInt(
                        request.getParameter(
                                "id"
                        )
                );

        RolDAO dao
                = new RolDAO();

        request.setAttribute(
                "rolEditar",
                dao.buscarPorId(
                        idRol
                )
        );

        request.setAttribute(
                "esEdicion",
                true
        );

        request.getRequestDispatcher(
                "/views/admin/rol-form.jsp"
        ).forward(
                request,
                response
        );
    }

    private void registrar(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException,
            IOException {

        Rol rol
                = new Rol();

        rol.setNombre(
                request.getParameter(
                        "nombre"
                )
        );

        rol.setDescripcion(
                request.getParameter(
                        "descripcion"
                )
        );

        RolDAO dao
                = new RolDAO();

        dao.registrar(
                rol
        );

        response.sendRedirect(
                "RolServlet?accion=listar"
        );
    }

    private void actualizar(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException,
            IOException {

        Rol rol
                = new Rol();

        rol.setIdRol(
                Integer.parseInt(
                        request.getParameter(
                                "idRol"
                        )
                )
        );

        rol.setNombre(
                request.getParameter(
                        "nombre"
                )
        );

        rol.setDescripcion(
                request.getParameter(
                        "descripcion"
                )
        );

        RolDAO dao
                = new RolDAO();

        dao.actualizar(
                rol
        );

        response.sendRedirect(
                "RolServlet?accion=listar"
        );
    }

    private void cambiarEstado(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException,
            IOException {

        int idRol
                = Integer.parseInt(
                        request.getParameter(
                                "id"
                        )
                );

        RolDAO dao
                = new RolDAO();

        dao.cambiarEstado(
                idRol
        );

        response.sendRedirect(
                "RolServlet?accion=listar"
        );
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
