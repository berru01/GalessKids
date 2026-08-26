package controller;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import dao.ColorDAO;
import dao.ProductoDAO;
import dao.ProductoVarianteDAO;
import dao.TallaDAO;

import jakarta.servlet.http.*;
import java.util.List;

import model.Color;
import model.Producto;
import model.ProductoVariante;
import model.Talla;

@WebServlet(name = "ProductoVarianteServlet", urlPatterns = {"/ProductoVarianteServlet"})
public class ProductoVarianteServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet ProductoVarianteServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet ProductoVarianteServlet at " + request.getContextPath() + "</h1>");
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

                cargarCombos(
                        request,
                        response
                );

                break;

            case "listar":

                listar(
                        request,
                        response
                );

                break;

            //
            case "editar":

                editar(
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

            ////
                case "actualizar":

                actualizar(
                        request,
                        response
                );

                break;
        }
    }

    private void cargarCombos(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException,
            IOException {

        ProductoDAO productoDAO
                = new ProductoDAO();

        TallaDAO tallaDAO
                = new TallaDAO();

        ColorDAO colorDAO
                = new ColorDAO();

        request.setAttribute(
                "listaProductos",
                productoDAO.listar()
        );

        request.setAttribute(
                "listaTallas",
                tallaDAO.listar()
        );

        request.setAttribute(
                "listaColores",
                colorDAO.listar()
        );

        request.getRequestDispatcher(
                "/views/admin/variante-form.jsp"
        ).forward(
                request,
                response
        );
    }

    private void listar(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException,
            IOException {

        ProductoVarianteDAO dao
                = new ProductoVarianteDAO();

        int pagina = 1;

        String p
                = request.getParameter(
                        "pagina"
                );

        if (p != null) {

            pagina
                    = Integer.parseInt(p);
        }

        int registrosPorPagina = 5;

        int inicio
                = (pagina - 1)
                * registrosPorPagina;

        request.setAttribute(
                "listaVariantes",
                dao.listarPaginado(
                        inicio,
                        registrosPorPagina
                )
        );

        int totalRegistros
                = dao.totalRegistros();

        int totalPaginas
                = (int) Math.ceil(
                        (double) totalRegistros
                        / registrosPorPagina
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
                "/views/admin/variantes.jsp"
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

        ProductoVariante variante
                = new ProductoVariante();

        Producto producto
                = new Producto();

        producto.setIdProducto(
                Integer.parseInt(
                        request.getParameter(
                                "idProducto"
                        )
                )
        );

        Talla talla
                = new Talla();

        talla.setIdTalla(
                Integer.parseInt(
                        request.getParameter(
                                "idTalla"
                        )
                )
        );

        Color color
                = new Color();

        color.setIdColor(
                Integer.parseInt(
                        request.getParameter(
                                "idColor"
                        )
                )
        );

        variante.setProducto(
                producto
        );

        variante.setTalla(
                talla
        );

        variante.setColor(
                color
        );

        variante.setStock(
                Integer.parseInt(
                        request.getParameter(
                                "stock"
                        )
                )
        );

        ProductoVarianteDAO dao
                = new ProductoVarianteDAO();

        String resultado
                = dao.registrar(
                        variante
                );

        if (resultado.equals("OK")) {

            response.sendRedirect(
                    "ProductoVarianteServlet?accion=listar"
            );

        } else if (resultado.equals("DUPLICADO")) {

            request.setAttribute(
                    "mensajeError",
                    "La combinación Producto + Talla + Color ya existe."
            );

            cargarCombos(
                    request,
                    response
            );

        } else {

            request.setAttribute(
                    "mensajeError",
                    "Error al registrar."
            );

            cargarCombos(
                    request,
                    response
            );
        }
    }

    private void editar(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException,
            IOException {

        int idVariante
                = Integer.parseInt(
                        request.getParameter(
                                "id"
                        )
                );

        ProductoVarianteDAO dao
                = new ProductoVarianteDAO();

        ProductoVariante variante
                = dao.buscarPorId(
                        idVariante
                );

        ProductoDAO productoDAO
                = new ProductoDAO();

        TallaDAO tallaDAO
                = new TallaDAO();

        ColorDAO colorDAO
                = new ColorDAO();

        request.setAttribute(
                "varianteEditar",
                variante
        );

        request.setAttribute(
                "listaProductos",
                productoDAO.listar()
        );

        request.setAttribute(
                "listaTallas",
                tallaDAO.listar()
        );

        request.setAttribute(
                "listaColores",
                colorDAO.listar()
        );

        request.getRequestDispatcher(
                "/views/admin/variante-form.jsp"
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

        ProductoVariante variante
                = new ProductoVariante();

        variante.setIdVariante(
                Integer.parseInt(
                        request.getParameter(
                                "idVariante"
                        )
                )
        );

        Producto producto
                = new Producto();

        producto.setIdProducto(
                Integer.parseInt(
                        request.getParameter(
                                "idProducto"
                        )
                )
        );

        variante.setProducto(
                producto
        );

        Talla talla
                = new Talla();

        talla.setIdTalla(
                Integer.parseInt(
                        request.getParameter(
                                "idTalla"
                        )
                )
        );

        variante.setTalla(
                talla
        );

        Color color
                = new Color();

        color.setIdColor(
                Integer.parseInt(
                        request.getParameter(
                                "idColor"
                        )
                )
        );

        variante.setColor(
                color
        );

        variante.setStock(
                Integer.parseInt(
                        request.getParameter(
                                "stock"
                        )
                )
        );

        ProductoVarianteDAO dao
                = new ProductoVarianteDAO();

        dao.actualizar(
                variante
        );

        response.sendRedirect(
                "ProductoVarianteServlet?accion=listar"
        );
    }

    private void buscar(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException,
            IOException {

        String nombre
                = request.getParameter(
                        "txtBuscar"
                );

        ProductoVarianteDAO dao
                = new ProductoVarianteDAO();

        request.setAttribute(
                "listaVariantes",
                dao.buscar(nombre)
        );

        request.getRequestDispatcher(
                "/views/admin/variantes.jsp"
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
