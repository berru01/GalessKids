package controller;

import dao.CategoriaDAO;
import dao.ProductoDAO;
import dao.MarcaDAO;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.List;
import model.Categoria;
import model.Producto;

@WebServlet(name = "InicioServlet", urlPatterns = {"/InicioServlet"})
public class InicioServlet extends HttpServlet {

    private CategoriaDAO categoriaDAO = new CategoriaDAO();
    private ProductoDAO productoDAO = new ProductoDAO();

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet InicioServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet InicioServlet at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");

        if (accion == null) {

            inicio(request, response);

            return;

        }

        switch (accion) {

            case "buscar":

                buscarProductos(request, response);

                break;

            case "catalogo":

                catalogo(request, response);

                break;

            default:

                inicio(request, response);

                break;

        }

    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        //processRequest(request, response);

    }

    private void catalogo(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute(
                "categorias",
                categoriaDAO.listarActivas());

        MarcaDAO marcaDAO
                = new MarcaDAO();

        request.setAttribute(
                "marcas",
                marcaDAO.listar());

        request.setAttribute(
                "productos",
                productoDAO.listarInicio());

        request.getRequestDispatcher(
                "/views/tienda/catalogo.jsp")
                .forward(request, response);

    }

    private void inicio(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute(
                "categorias",
                categoriaDAO.listarActivas());

        request.setAttribute(
                "destacados",
                productoDAO.listarDestacados());

        request.setAttribute(
                "nuevos",
                productoDAO.listarNuevos());

        request.setAttribute(
                "ofertas",
                productoDAO.listarOfertas());

        request.getRequestDispatcher(
                "/index.jsp")
                .forward(request, response);

    }

    /*private void buscarProductos(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String texto
                = request.getParameter("texto");

        String categoria
                = request.getParameter("categoria");

        if (texto == null) {

            texto = "";

        }

        if (categoria == null
                || categoria.isBlank()) {

            categoria = "Todas";

        }

        //
        MarcaDAO marcaDAO
                = new MarcaDAO();

        request.setAttribute(
                "categorias",
                categoriaDAO.listarActivas());

        request.setAttribute(
                "marcas",
                marcaDAO.listar());

        //
        request.setAttribute(
                "productos",
                productoDAO.buscarWeb(
                        texto,
                        categoria));

        request.setAttribute(
                "textoBusqueda",
                texto);

        request.setAttribute(
                "categoriaSeleccionada",
                categoria);

        request.getRequestDispatcher(
                "/views/tienda/resultados-busqueda.jsp")
                .forward(
                        request,
                        response);

    }*/
    private void buscarProductos(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String texto
                = request.getParameter("texto");

        if (texto == null) {

            texto = "";

        }

        int categoria = 0;

        int marca = 0;

        try {

            categoria
                    = Integer.parseInt(
                            request.getParameter(
                                    "categoria"));

        } catch (Exception e) {
        }

        try {

            marca
                    = Integer.parseInt(
                            request.getParameter(
                                    "marca"));

        } catch (Exception e) {
        }

        MarcaDAO marcaDAO
                = new MarcaDAO();

        request.setAttribute(
                "categorias",
                categoriaDAO.listarActivas());

        request.setAttribute(
                "marcas",
                marcaDAO.listar());

        request.setAttribute(
                "productos",
                productoDAO.buscarCatalogo(
                        texto,
                        categoria,
                        marca));

        request.setAttribute(
                "textoBusqueda",
                texto);

        request.setAttribute(
                "categoriaSeleccionada",
                categoria);

        request.setAttribute(
                "marcaSeleccionada",
                marca);

        request.getRequestDispatcher(
                "/views/tienda/resultados-busqueda.jsp")
                .forward(
                        request,
                        response);

    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
