package controller;

import dao.RolDAO;
import dao.UsuarioDAO;

import model.Rol;
import model.Usuario;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet(name = "UsuarioServlet", urlPatterns = {"/UsuarioServlet"})
public class UsuarioServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet UsuarioServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet UsuarioServlet at " + request.getContextPath() + "</h1>");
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
        
         /*nuevo*/

if ("logout".equals(accion)) {
    // 1. Captura la sesión actual
    HttpSession session = request.getSession(false); 
    
    if (session != null) {
        session.invalidate(); // 2. Destruye la sesión por completo
    }
    
    // 3. Redirige al login limpio
    response.sendRedirect(request.getContextPath() + "/views/admin/login.jsp");
    return; // Detiene la ejecución del resto del servlet
}
/*fin nuevo*/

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

        UsuarioDAO dao
                = new UsuarioDAO();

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
                = dao.contarUsuarios();

        int totalPaginas
                = (int) Math.ceil(
                        (double) totalRegistros
                        / registrosPorPagina
                );

        request.setAttribute(
                "listaUsuarios",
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
                "/views/admin/usuarios.jsp"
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

        UsuarioDAO dao
                = new UsuarioDAO();

        request.setAttribute(
                "listaUsuarios",
                dao.buscar(
                        busqueda
                )
        );

        request.getRequestDispatcher(
                "/views/admin/usuarios.jsp"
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

        RolDAO rolDAO
                = new RolDAO();

        request.setAttribute(
                "listaRoles",
                rolDAO.listar()
        );

        request.getRequestDispatcher(
                "/views/admin/usuario-form.jsp"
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

        int idUsuario
                = Integer.parseInt(
                        request.getParameter(
                                "id"
                        )
                );

        UsuarioDAO usuarioDAO
                = new UsuarioDAO();

        RolDAO rolDAO
                = new RolDAO();

        request.setAttribute(
                "usuarioEditar",
                usuarioDAO.buscarPorId(
                        idUsuario
                )
        );

        request.setAttribute(
                "listaRoles",
                rolDAO.listar()
        );

        request.setAttribute(
                "esEdicion",
                true
        );

        request.getRequestDispatcher(
                "/views/admin/usuario-form.jsp"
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

        Usuario usuario
                = new Usuario();

        Rol rol
                = new Rol();

        rol.setIdRol(
                Integer.parseInt(
                        request.getParameter(
                                "idRol"
                        )
                )
        );

        usuario.setRol(
                rol
        );

        usuario.setNombres(
                request.getParameter(
                        "nombres"
                )
        );

        usuario.setApellidos(
                request.getParameter(
                        "apellidos"
                )
        );

        usuario.setUsername(
                request.getParameter(
                        "username"
                )
        );

        usuario.setPassword(
                request.getParameter(
                        "password"
                )
        );

        usuario.setEmail(
                request.getParameter(
                        "email"
                )
        );

        usuario.setTelefono(
                request.getParameter(
                        "telefono"
                )
        );

        UsuarioDAO dao
                = new UsuarioDAO();

        dao.registrar(
                usuario
        );

        response.sendRedirect(
                "UsuarioServlet?accion=listar"
        );
    }

    private void actualizar(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException,
            IOException {

        Usuario usuario
                = new Usuario();

        usuario.setIdUsuario(
                Integer.parseInt(
                        request.getParameter(
                                "idUsuario"
                        )
                )
        );

        Rol rol
                = new Rol();

        rol.setIdRol(
                Integer.parseInt(
                        request.getParameter(
                                "idRol"
                        )
                )
        );

        usuario.setRol(
                rol
        );

        usuario.setNombres(
                request.getParameter(
                        "nombres"
                )
        );

        usuario.setApellidos(
                request.getParameter(
                        "apellidos"
                )
        );

        usuario.setUsername(
                request.getParameter(
                        "username"
                )
        );

        usuario.setEmail(
                request.getParameter(
                        "email"
                )
        );

        usuario.setTelefono(
                request.getParameter(
                        "telefono"
                )
        );

        UsuarioDAO dao
                = new UsuarioDAO();

        dao.actualizar(
                usuario
        );

        response.sendRedirect(
                "UsuarioServlet?accion=listar"
        );
    }

    private void cambiarEstado(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException,
            IOException {

        int idUsuario
                = Integer.parseInt(
                        request.getParameter(
                                "id"
                        )
                );

        UsuarioDAO dao
                = new UsuarioDAO();

        dao.cambiarEstado(
                idUsuario
        );

        response.sendRedirect(
                "UsuarioServlet?accion=listar"
        );
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
