package controller;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import dao.ColorDAO;
import model.Color;
import java.util.List;

@WebServlet(name = "ColorServlet", urlPatterns = {"/ColorServlet"})
public class ColorServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet ColorServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet ColorServlet at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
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

        ColorDAO dao
                = new ColorDAO();

        List<Color> lista
                = dao.listarPaginado(
                        inicio,
                        registrosPorPagina
                );

        int totalRegistros
                = dao.totalColores();

        int totalPaginas
                = (int) Math.ceil(
                        (double) totalRegistros
                        / registrosPorPagina
                );

        request.setAttribute(
                "listaColores",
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
                "/views/admin/colores.jsp"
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

        Color color
                = new Color();

        color.setNombre(
                request.getParameter(
                        "nombre"
                )
        );

        ColorDAO dao
                = new ColorDAO();

        String resultado
                = dao.registrar(
                        color
                );

        response.sendRedirect(
                "ColorServlet?accion=listar"
        );
    }

    private void editar(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException,
            IOException {

        int idColor
                = Integer.parseInt(
                        request.getParameter(
                                "id"
                        )
                );

        ColorDAO dao
                = new ColorDAO();

        Color color
                = dao.buscarPorId(
                        idColor
                );

        request.setAttribute(
                "colorEditar",
                color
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
            IOException {

        Color color
                = new Color();

        color.setIdColor(
                Integer.parseInt(
                        request.getParameter(
                                "idColor"
                        )
                ));

        color.setNombre(
                request.getParameter(
                        "nombre"
                )
        );

        ColorDAO dao
                = new ColorDAO();

        dao.actualizar(
                color
        );

        response.sendRedirect(
                "ColorServlet?accion=listar"
        );
    }

    private void cambiarEstado(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException,
            IOException {

        int idColor
                = Integer.parseInt(
                        request.getParameter(
                                "id"
                        )
                );

        ColorDAO dao
                = new ColorDAO();

        dao.cambiarEstado(
                idColor
        );

        response.sendRedirect(
                "ColorServlet?accion=listar"
        );
    }

    private void buscar(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException,
            IOException {

        String nombre
                = request.getParameter(
                        "nombre"
                );

        ColorDAO dao
                = new ColorDAO();

        List<Color> lista
                = dao.buscarPorNombre(
                        nombre
                );

        request.setAttribute(
                "listaColores",
                lista
        );

        request.getRequestDispatcher(
                "/views/admin/colores.jsp"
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
