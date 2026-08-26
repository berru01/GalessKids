package controller;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import dao.CategoriaDAO;
import model.Categoria;
import java.util.List;

@WebServlet(name = "CategoriaServlet", urlPatterns = {"/CategoriaServlet"})
public class CategoriaServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet CategoriaServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet CategoriaServlet at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }


    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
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

        CategoriaDAO dao
                = new CategoriaDAO();

        List<Categoria> lista
                = dao.listarPaginado(
                        inicio,
                        registrosPorPagina
                );

        int totalRegistros
                = dao.totalCategorias();

        int totalPaginas
                = (int) Math.ceil(
                        (double) totalRegistros
                        / registrosPorPagina
                );

        request.setAttribute(
                "listaCategorias",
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
                "/views/admin/categorias.jsp"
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

        Categoria categoria
                = new Categoria();

        categoria.setNombre(
                request.getParameter(
                        "nombre"
                )
        );

        categoria.setDescripcion(
                request.getParameter(
                        "descripcion"
                )
        );

        CategoriaDAO dao
                = new CategoriaDAO();

        String resultado
                = dao.registrar(
                        categoria
                );

        response.sendRedirect(
                "CategoriaServlet?accion=listar"
        );
    }

    private void editar(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException,
            IOException {

        int idCategoria
                = Integer.parseInt(
                        request.getParameter(
                                "id"
                        )
                );

        CategoriaDAO dao
                = new CategoriaDAO();

        Categoria categoria
                = dao.buscarPorId(
                        idCategoria
                );

        request.setAttribute(
                "categoriaEditar",
                categoria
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

        Categoria categoria
                = new Categoria();

        categoria.setIdCategoria(
                Integer.parseInt(
                        request.getParameter(
                                "idCategoria"
                        )
                ));

        categoria.setNombre(
                request.getParameter(
                        "nombre"
                )
        );

        categoria.setDescripcion(
                request.getParameter(
                        "descripcion"
                )
        );

        CategoriaDAO dao
                = new CategoriaDAO();

        dao.actualizar(
                categoria
        );

        response.sendRedirect(
                "CategoriaServlet?accion=listar"
        );
    }

    private void cambiarEstado(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException,
            IOException {

        int idCategoria
                = Integer.parseInt(
                        request.getParameter(
                                "id"
                        )
                );

        CategoriaDAO dao
                = new CategoriaDAO();

        dao.cambiarEstado(
                idCategoria
        );

        response.sendRedirect(
                "CategoriaServlet?accion=listar"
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

        CategoriaDAO dao
                = new CategoriaDAO();

        List<Categoria> lista
                = dao.buscarPorNombre(
                        nombre
                );

        request.setAttribute(
                "listaCategorias",
                lista
        );

        request.getRequestDispatcher(
                "/views/admin/categorias.jsp"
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
