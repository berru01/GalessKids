package controller;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import dao.ColorDAO;
import dao.MovimientoInventarioDAO;
import dao.ProductoVarianteDAO;
import dao.TallaDAO;

import jakarta.servlet.http.*;
import java.util.List;

import model.Color;
import model.MovimientoInventario;
import model.ProductoVariante;
import model.Talla;

@WebServlet(name = "MovimientoInventarioServlet", urlPatterns = {"/MovimientoInventarioServlet"})
public class MovimientoInventarioServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet MovimientoInventarioServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet MovimientoInventarioServlet at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        //processRequest(request, response);

        String accion
                = request.getParameter("accion");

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

            case "anular":

                anular(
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
                = request.getParameter("accion");

        if ("registrar".equals(accion)) {

            registrar(
                    request,
                    response
            );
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

        MovimientoInventarioDAO dao
                = new MovimientoInventarioDAO();

        request.setAttribute(
                "listaMovimientos",
                dao.listarPaginado(
                        inicio,
                        registrosPorPagina
                )
        );

        int totalRegistros
                = dao.totalMovimientos();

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
                "/views/admin/movimientos.jsp"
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

        ProductoVarianteDAO varianteDAO
                = new ProductoVarianteDAO();

        request.setAttribute(
                "listaVariantes",
                varianteDAO.listar()
        );

        request.getRequestDispatcher(
                "/views/admin/movimiento-form.jsp"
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

        MovimientoInventario movimiento
                = new MovimientoInventario();

        ProductoVariante variante
                = new ProductoVariante();

        variante.setIdVariante(
                Integer.parseInt(
                        request.getParameter(
                                "idVariante"
                        )
                )
        );

        movimiento.setVariante(
                variante
        );

        movimiento.setTipoMovimiento(
                request.getParameter(
                        "tipoMovimiento"
                )
        );

        movimiento.setCantidad(
                Integer.parseInt(
                        request.getParameter(
                                "cantidad"
                        )
                )
        );

        movimiento.setObservacion(
                request.getParameter(
                        "observacion"
                )
        );

        MovimientoInventarioDAO dao
                = new MovimientoInventarioDAO();

        dao.registrar(
                movimiento
        );

        response.sendRedirect(
                "MovimientoInventarioServlet?accion=listar"
        );
    }

    private void buscar(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException,
            IOException {

        String texto
                = request.getParameter(
                        "txtBuscar"
                );

        MovimientoInventarioDAO dao
                = new MovimientoInventarioDAO();

        request.setAttribute(
                "listaMovimientos",
                dao.buscar(texto)
        );

        request.getRequestDispatcher(
                "/views/admin/movimientos.jsp"
        ).forward(
                request,
                response
        );
    }

    private void anular(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException,
            IOException {

        int idMovimiento
                = Integer.parseInt(
                        request.getParameter(
                                "id"
                        )
                );

        String motivo
                = request.getParameter(
                        "motivo"
                );

        MovimientoInventarioDAO dao
                = new MovimientoInventarioDAO();

        dao.anular(
                idMovimiento,
                motivo
        );

        response.sendRedirect(
                "MovimientoInventarioServlet?accion=listar"
        );
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
