package controller;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import dao.ClienteDAO;
import jakarta.servlet.http.*;
import model.Cliente;

@WebServlet(name = "ClienteServlet", urlPatterns = {"/ClienteServlet"})
public class ClienteServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet ClienteServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet ClienteServlet at " + request.getContextPath() + "</h1>");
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

            case "listar":

                listar(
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
        }

    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        //processRequest(request, response);
        /*String accion
                = request.getParameter(
                        "accion"
                );

        if ("registrar".equals(accion)) {

            registrarCliente(
                    request,
                    response
            );
        }*/
        String accion
                = request.getParameter(
                        "accion"
                );

        switch (accion) {

            case "actualizar":

                actualizar(
                        request,
                        response
                );

                break;

            case "registrar":

                registrarCliente(
                        request,
                        response
                );

                break;
        }

    }

    private void registrarCliente(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        Cliente cliente
                = new Cliente();

        cliente.setNombres(
                request.getParameter(
                        "nombres"
                )
        );

        cliente.setApellidos(
                request.getParameter(
                        "apellidos"
                )
        );

        cliente.setDni(
                request.getParameter(
                        "dni"
                )
        );

        cliente.setEmail(
                request.getParameter(
                        "email"
                )
        );

        /*cliente.setPassword(
                request.getParameter(
                        "password"
                )
        );*/
        cliente.setPassword(
                "123456"
        );

        cliente.setTelefono(
                request.getParameter(
                        "telefono"
                )
        );

        cliente.setDireccion(
                request.getParameter(
                        "direccion"
                )
        );

        ClienteDAO dao
                = new ClienteDAO();

        String resultado
                = dao.registrarCliente(
                        cliente
                );

        if ("OK".equals(resultado)) {

            request.setAttribute(
                    "mensajeRegistro",
                    "Registro exitoso. Ya puede iniciar sesión."
            );

        } else if ("EMAIL_EXISTE"
                .equals(resultado)) {

            request.setAttribute(
                    "mensajeRegistro",
                    "El correo ya está registrado."
            );

        } else {

            request.setAttribute(
                    "mensajeRegistro",
                    "Error al registrar cliente."
            );
        }

        request.getRequestDispatcher(
                "views/admin/login.jsp"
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

    ClienteDAO dao =
            new ClienteDAO();

    request.setAttribute(
            "listaClientes",
            dao.listar()
    );

    request.getRequestDispatcher(
            "/views/admin/clientes.jsp"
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

        ClienteDAO dao
                = new ClienteDAO();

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

        int registrosPorPagina = 5;

        int inicio
                = (pagina - 1)
                * registrosPorPagina;

        int totalRegistros
                = dao.contarClientes();

        int totalPaginas
                = (int) Math.ceil(
                        (double) totalRegistros
                        / registrosPorPagina
                );

        request.setAttribute(
                "listaClientes",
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
                "/views/admin/clientes.jsp"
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

        ClienteDAO dao
                = new ClienteDAO();

        request.setAttribute(
                "listaClientes",
                dao.buscar(
                        busqueda
                )
        );

        request.getRequestDispatcher(
                "/views/admin/clientes.jsp"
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
                "/views/admin/clientes-form.jsp"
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

        int idCliente
                = Integer.parseInt(
                        request.getParameter(
                                "id"
                        )
                );

        ClienteDAO dao
                = new ClienteDAO();

        Cliente cliente
                = dao.buscarPorId(
                        idCliente
                );

        request.setAttribute(
                "clienteEditar",
                cliente
        );

        request.setAttribute(
                "esEdicion",
                true
        );

        request.getRequestDispatcher(
                "/views/admin/clientes-form.jsp"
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

        Cliente cliente
                = new Cliente();

        cliente.setIdCliente(
                Integer.parseInt(
                        request.getParameter(
                                "idCliente"
                        )
                )
        );

        cliente.setNombres(
                request.getParameter(
                        "nombres"
                )
        );

        cliente.setApellidos(
                request.getParameter(
                        "apellidos"
                )
        );

        cliente.setDni(
                request.getParameter(
                        "dni"
                )
        );

        cliente.setEmail(
                request.getParameter(
                        "email"
                )
        );

        cliente.setTelefono(
                request.getParameter(
                        "telefono"
                )
        );

        cliente.setDireccion(
                request.getParameter(
                        "direccion"
                )
        );

        ClienteDAO dao
                = new ClienteDAO();

        dao.actualizar(
                cliente
        );

        response.sendRedirect(
                "ClienteServlet?accion=listar"
        );
    }

    private void cambiarEstado(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException,
            IOException {

        int idCliente
                = Integer.parseInt(
                        request.getParameter(
                                "id"
                        )
                );

        ClienteDAO dao
                = new ClienteDAO();

        dao.cambiarEstado(
                idCliente
        );

        response.sendRedirect(
                "ClienteServlet?accion=listar"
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
