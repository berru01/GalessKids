package controller;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Cliente;

@WebServlet(name = "MiPerfilServlet", urlPatterns = {"/MiPerfilServlet"})
public class MiPerfilServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet MiPerfilServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet MiPerfilServlet at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        //processRequest(request, response);

        /*HttpSession session
                = request.getSession(false);

        Cliente cliente
                = (Cliente) session.getAttribute("cliente");

        if (cliente == null) {

            response.sendRedirect(
                    request.getContextPath()
                    + "/views/admin/login.jsp");

            return;
        }

        String accion
                = request.getParameter("accion");

        if (accion == null) {
            accion = "perfil";
        }

        switch (accion) {

            case "perfil":

                perfil(request, response);

                break;

            case "pedidos":

                pedidos(request, response);

                break;

            case "detalle":

                detalle(request, response);

                break;

            case "editar":

                editar(request, response);

                break;

            case "password":

                password(request, response);

                break;

            default:

                perfil(request, response);

                break;

        }*/

    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
    
    
    
    /*private void perfil(
        HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException, IOException {

    HttpSession session =
            request.getSession();

    Cliente cliente =
            (Cliente) session.getAttribute("cliente");

    request.setAttribute(
            "cliente",
            cliente);

    request.getRequestDispatcher(
            "/views/tienda/perfil.jsp")
            .forward(request, response);

}*/

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
