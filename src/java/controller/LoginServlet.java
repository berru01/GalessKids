package controller;

import dao.CarritoDAO;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import dao.ClienteDAO;
import dao.UsuarioDAO;
import jakarta.servlet.http.*;
import model.Carrito;
import model.Cliente;
import model.Usuario;

@WebServlet(name = "LoginServlet", urlPatterns = {"/LoginServlet"})
public class LoginServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet LoginServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet LoginServlet at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
       
    HttpSession session =
            request.getSession(false);

    // Si ya inició sesión como administrador
    if (session != null
            && session.getAttribute("usuario") != null) {

        response.sendRedirect(
                request.getContextPath()
                + "/views/admin/dash.jsp");

        return;
    }

    // Si ya inició sesión como cliente
    if (session != null
            && session.getAttribute("cliente") != null) {

        response.sendRedirect(
                request.getContextPath()
                + "/MiCuentaServlet?accion=perfil");

        return;
    }

    // Si no hay sesión, mostrar el login
    request.getRequestDispatcher(
            "/views/admin/login.jsp")
            .forward(request, response);

    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String credencial
                = request.getParameter(
                        "credencial");

        String password
                = request.getParameter(
                        "password");

        UsuarioDAO usuarioDAO
                = new UsuarioDAO();

        Usuario usuario
                = usuarioDAO.validarLogin(
                        credencial,
                        password
                );

        if (usuario != null) {

            HttpSession session
                    = request.getSession();

            session.setAttribute(
                    "usuario",
                    usuario
            );

            response.sendRedirect(
                    "views/admin/dash.jsp"
            );

            return;
        }

        ClienteDAO clienteDAO
                = new ClienteDAO();

        Cliente cliente
                = clienteDAO.validarCliente(
                        credencial,
                        password
                );

        if (cliente != null) {

            //NUEVO
            HttpSession session
                    = request.getSession();

            session.setAttribute(
                    "cliente",
                    cliente
            );

            CarritoDAO carritoDAO
                    = new CarritoDAO();

            Carrito carrito
                    = carritoDAO.cargarCarrito(
                            cliente.getIdCliente()
                    );

            session.setAttribute(
                    "carrito",
                    carrito
            );
            //temporal
            System.out.println("Cliente: "
                    + cliente.getIdCliente());

            System.out.println("Items carrito: "
                    + carrito.getItems().size());

            System.out.println("Total: "
                    + carrito.getTotal());

            response.sendRedirect(
                    request.getContextPath()
                    + "/MiCuentaServlet?accion=perfil"
            );

            return;

            //FIN NUEVO
        }

        request.setAttribute(
                "mensajeLogin",
                "Usuario o contraseña incorrectos"
        );

        request.setAttribute(
                "mostrarLogin",
                true);

        request.getRequestDispatcher(
                "views/admin/login.jsp"
        ).forward(request, response);

    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
