package controller;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import dao.VentaDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet(name = "PedidoServlet", urlPatterns = {"/PedidoServlet"})
public class PedidoServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet PedidoServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet PedidoServlet at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session
                = request.getSession(false);

        if (session == null
                || session.getAttribute("usuario") == null) {

            response.sendRedirect(
                    request.getContextPath()
                    + "/views/admin/login.jsp");
            return;
        }

        String accion
                = request.getParameter("accion");

        if (accion == null) {
            accion = "listar";
        }

        switch (accion) {

            case "pendientes":
                pendientes(request, response);
                break;

            case "confirmados":
                confirmados(request, response);
                break;

            case "preparando":
                preparando(request, response);
                break;

            case "enviados":
                enviados(request, response);
                break;

            case "entregados":
                entregados(request, response);
                break;

            case "cancelados":
                cancelados(request, response);
                break;

            case "ver":
                ver(request, response);
                break;

            //
            case "buscar":
                buscar(request, response);
                break;

            default:
                listar(request, response);
                break;

        }

    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        //processRequest(request, response);
        String accion
                = request.getParameter("accion");

        if ("cambiarEstado".equals(accion)) {

            cambiarEstado(request, response);

        }

    }

    private void listar(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        VentaDAO dao
                = new VentaDAO();

        //VentaDAO dao = new VentaDAO();
        request.setAttribute(
                "resumen",
                dao.resumenPedidos());
        
        

        request.setAttribute(
                "listaPedidos",
                dao.listarPedidosWeb());

        request.getRequestDispatcher(
                "views/admin/pedidos.jsp")
                .forward(request, response);

    }

    private void pendientes(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        VentaDAO dao
                = new VentaDAO();

        request.setAttribute(
                "listaPedidos",
                dao.listarPedidosPorEstado(
                        "PENDIENTE"));

        request.getRequestDispatcher(
                "views/admin/pedidos.jsp")
                .forward(request, response);

    }

    private void confirmados(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        VentaDAO dao
                = new VentaDAO();

        request.setAttribute(
                "listaPedidos",
                dao.listarPedidosPorEstado(
                        "CONFIRMADO"));

        request.getRequestDispatcher(
                "views/admin/pedidos.jsp")
                .forward(request, response);

    }

    private void preparando(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        VentaDAO dao
                = new VentaDAO();

        request.setAttribute(
                "listaPedidos",
                dao.listarPedidosPorEstado(
                        "PREPARANDO"));

        request.getRequestDispatcher(
                "views/admin/pedidos.jsp")
                .forward(request, response);

    }

    private void enviados(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        VentaDAO dao
                = new VentaDAO();

        request.setAttribute(
                "listaPedidos",
                dao.listarPedidosPorEstado(
                        "ENVIADO"));

        request.getRequestDispatcher(
                "views/admin/pedidos.jsp")
                .forward(request, response);

    }

    private void entregados(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        VentaDAO dao
                = new VentaDAO();

        request.setAttribute(
                "listaPedidos",
                dao.listarPedidosPorEstado(
                        "ENTREGADO"));

        request.getRequestDispatcher(
                "views/admin/pedidos.jsp")
                .forward(request, response);

    }

    private void cancelados(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        VentaDAO dao
                = new VentaDAO();

        request.setAttribute(
                "listaPedidos",
                dao.listarPedidosPorEstado(
                        "CANCELADO"));

        request.getRequestDispatcher(
                "views/admin/pedidos.jsp")
                .forward(request, response);

    }

    private void ver(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int idVenta
                = Integer.parseInt(
                        request.getParameter("id"));

        VentaDAO dao
                = new VentaDAO();

        request.setAttribute(
                "pedido",
                dao.buscarPedidoWeb(idVenta));

        request.getRequestDispatcher(
                "views/admin/pedido-ver.jsp")
                .forward(request, response);

    }

    /*private void cambiarEstado(
        HttpServletRequest request,
        HttpServletResponse response)
        throws IOException {

    int idVenta =
            Integer.parseInt(
                    request.getParameter("id"));

    String estado =
            request.getParameter("estado");

    VentaDAO dao =
            new VentaDAO();

    dao.cambiarEstadoPedido(
            idVenta,
            estado);

    response.sendRedirect(
            request.getContextPath()
            + "/PedidoServlet");

}*/
    private void cambiarEstado(
            HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

        int idVenta = Integer.parseInt(
                request.getParameter("idVenta"));

        String estado = request.getParameter(
                "estadoPedido");

        VentaDAO dao = new VentaDAO();

        boolean ok = dao.cambiarEstadoPedido(
                idVenta,
                estado);

        if (ok) {

            response.sendRedirect(
                    request.getContextPath()
                    + "/PedidoServlet?accion=ver&id="
                    + idVenta
                    + "&ok=1");

        } else {

            response.sendRedirect(
                    request.getContextPath()
                    + "/PedidoServlet?accion=ver&id="
                    + idVenta
                    + "&error=1");

        }

    }

    private void buscar(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String texto
                = request.getParameter("txtBuscar");

        VentaDAO dao
                = new VentaDAO();

        request.setAttribute(
                "listaPedidos",
                dao.buscarPedidosWeb(texto));

        request.getRequestDispatcher(
                "views/admin/pedidos.jsp")
                .forward(request, response);

    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
