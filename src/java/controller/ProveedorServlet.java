package controller;

import dao.ProveedorDAO;
import model.Proveedor;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "ProveedorServlet", urlPatterns = {"/ProveedorServlet"})
public class ProveedorServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet ProveedorServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet ProveedorServlet at " + request.getContextPath() + "</h1>");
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

        ProveedorDAO dao
                = new ProveedorDAO();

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
                = dao.contarProveedores();

        int totalPaginas
                = (int) Math.ceil(
                        (double) totalRegistros
                        / registrosPorPagina
                );

        request.setAttribute(
                "listaProveedores",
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
                "/views/admin/proveedores.jsp"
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

        ProveedorDAO dao
                = new ProveedorDAO();

        request.setAttribute(
                "listaProveedores",
                dao.buscar(
                        busqueda
                )
        );

        request.getRequestDispatcher(
                "/views/admin/proveedores.jsp"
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
                "/views/admin/proveedor-form.jsp"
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

        int idProveedor
                = Integer.parseInt(
                        request.getParameter(
                                "id"
                        )
                );

        ProveedorDAO dao
                = new ProveedorDAO();

        request.setAttribute(
                "proveedorEditar",
                dao.buscarPorId(
                        idProveedor
                )
        );

        request.setAttribute(
                "esEdicion",
                true
        );

        request.getRequestDispatcher(
                "/views/admin/proveedor-form.jsp"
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

        Proveedor proveedor
                = new Proveedor();

        proveedor.setRazonSocial(
                request.getParameter(
                        "razonSocial"
                )
        );

        proveedor.setRuc(
                request.getParameter(
                        "ruc"
                )
        );

        proveedor.setTelefono(
                request.getParameter(
                        "telefono"
                )
        );

        proveedor.setDireccion(
                request.getParameter(
                        "direccion"
                )
        );

        proveedor.setEmail(
                request.getParameter(
                        "email"
                )
        );

        ProveedorDAO dao
                = new ProveedorDAO();

        dao.registrar(
                proveedor
        );

        response.sendRedirect(
                "ProveedorServlet?accion=listar"
        );
    }

    private void actualizar(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException,
            IOException {

        Proveedor proveedor
                = new Proveedor();

        proveedor.setIdProveedor(
                Integer.parseInt(
                        request.getParameter(
                                "idProveedor"
                        )
                )
        );

        proveedor.setRazonSocial(
                request.getParameter(
                        "razonSocial"
                )
        );

        proveedor.setRuc(
                request.getParameter(
                        "ruc"
                )
        );

        proveedor.setTelefono(
                request.getParameter(
                        "telefono"
                )
        );

        proveedor.setDireccion(
                request.getParameter(
                        "direccion"
                )
        );

        proveedor.setEmail(
                request.getParameter(
                        "email"
                )
        );

        ProveedorDAO dao
                = new ProveedorDAO();

        dao.actualizar(
                proveedor
        );

        response.sendRedirect(
                "ProveedorServlet?accion=listar"
        );
    }

    private void cambiarEstado(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException,
            IOException {

        int idProveedor
                = Integer.parseInt(
                        request.getParameter(
                                "id"
                        )
                );

        ProveedorDAO dao
                = new ProveedorDAO();

        dao.cambiarEstado(
                idProveedor
        );

        response.sendRedirect(
                "ProveedorServlet?accion=listar"
        );
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
