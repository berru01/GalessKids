package controller;

import dao.ImagenProductoDAO;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.File;
import jakarta.servlet.http.Part;
import model.ImagenProducto;
import model.Producto;

@WebServlet(name = "ImagenProductoServlet", urlPatterns = {"/ImagenProductoServlet"})

@MultipartConfig(
        fileSizeThreshold = 1024 * 1024,
        maxFileSize = 1024 * 1024 * 5,
        maxRequestSize = 1024 * 1024 * 25
)
public class ImagenProductoServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet ImagenProductoServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet ImagenProductoServlet at " + request.getContextPath() + "</h1>");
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

            case "listar":

                listar(
                        request,
                        response
                );

                break;

            case "nuevo":

                nuevo(
                        request,
                        response
                );

                break;

            case "eliminar":

                eliminar(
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
        }

    }

    private void listar(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException,
            IOException {

        String id
                = request.getParameter(
                        "idProducto"
                );

        if (id == null) {

            response.sendRedirect(
                    "ProductoServlet?accion=listar"
            );

            return;
        }

        int idProducto
                = Integer.parseInt(
                        request.getParameter(
                                "idProducto"
                        )
                );

        ImagenProductoDAO dao
                = new ImagenProductoDAO();

        request.setAttribute(
                "idProducto",
                idProducto
        );

        request.setAttribute(
                "listaImagenes",
                dao.listarPorProducto(
                        idProducto
                )
        );

        request.getRequestDispatcher(
                "/views/admin/imagenes-producto.jsp"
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

        request.setAttribute(
                "idProducto",
                request.getParameter(
                        "idProducto"
                )
        );

        request.getRequestDispatcher(
                "/views/admin/imagen-form.jsp"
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

        int idProducto
                = Integer.parseInt(
                        request.getParameter(
                                "idProducto"
                        )
                );

        Part archivo
                = request.getPart(
                        "imagen"
                );

        String nombreArchivo
                = archivo.getSubmittedFileName();

        String ruta
                = getServletContext()
                        .getRealPath(
                                "/uploads"
                        );

        File carpeta
                = new File(
                        ruta
                );

        if (!carpeta.exists()) {

            carpeta.mkdirs();
        }

        archivo.write(
                ruta + File.separator
                + nombreArchivo
        );

        Producto producto
                = new Producto();

        producto.setIdProducto(
                idProducto
        );

        ImagenProducto imagen
                = new ImagenProducto();

        imagen.setProducto(
                producto
        );

        imagen.setRutaImagen(
                nombreArchivo
        );

        ImagenProductoDAO dao
                = new ImagenProductoDAO();

        dao.registrar(
                imagen
        );

        response.sendRedirect(
                "ImagenProductoServlet?accion=listar&idProducto="
                + idProducto
        );
    }

    private void eliminar(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException,
            IOException {

        int idImagen
                = Integer.parseInt(
                        request.getParameter(
                                "idImagen"
                        )
                );

        int idProducto
                = Integer.parseInt(
                        request.getParameter(
                                "idProducto"
                        )
                );

        ImagenProductoDAO dao
                = new ImagenProductoDAO();

        dao.eliminar(
                idImagen
        );

        response.sendRedirect(
                "ImagenProductoServlet?accion=listar&idProducto="
                + idProducto
        );
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
