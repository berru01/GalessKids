package controller;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import dao.ProductoDAO;
import model.Producto;
import java.util.List;

import dao.CategoriaDAO;
import dao.ColorDAO;
import dao.ImagenProductoDAO;
import model.Categoria;

import dao.MarcaDAO;
import dao.ProductoVarianteDAO;
import dao.TallaDAO;
import model.Marca;

//PARA SUBIR IMAGENES
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.http.Part;
import java.io.File;
import model.Color;
import model.ImagenProducto;
import model.ProductoVariante;
import model.Talla;

/**
 *
 * @author joebe
 */



@WebServlet(name = "ProductoServlet", urlPatterns = {"/ProductoServlet"})

@MultipartConfig(
        fileSizeThreshold = 1024 * 1024,
        maxFileSize = 1024 * 1024 * 5,
        maxRequestSize = 1024 * 1024 * 25
)




public class ProductoServlet extends HttpServlet {
    ///
    private ProductoVarianteDAO varianteDAO =
        new ProductoVarianteDAO();
    //
    private ImagenProductoDAO imagenDAO =
        new ImagenProductoDAO();
    
    private TallaDAO tallaDAO = new TallaDAO();
private ColorDAO colorDAO = new ColorDAO();

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet ProductoServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet ProductoServlet at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        /*response.getWriter().println(
        "DOGET FUNCIONANDO"
);*/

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

            case "estado":

                cambiarEstado(
                        request,
                        response
                );

                break;
                
                
                //
                case "detalle":
    detalle(request, response);
    break;
    
    
    case "stock":
    stock(request, response);
    break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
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
    

    private void cargarCombos(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException,
            IOException {

        CategoriaDAO categoriaDAO
                = new CategoriaDAO();

        MarcaDAO marcaDAO
                = new MarcaDAO();

        request.setAttribute(
                "listaCategorias",
                categoriaDAO.listar()
        );

        request.setAttribute(
                "listaMarcas",
                marcaDAO.listar()
        );

        request.getRequestDispatcher(
                "/views/admin/producto-form.jsp"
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

        Producto producto
                = new Producto();

        Categoria categoria
                = new Categoria();

        categoria.setIdCategoria(
                Integer.parseInt(
                        request.getParameter(
                                "idCategoria"
                        )
                )
        );

        Marca marca
                = new Marca();

        marca.setIdMarca(
                Integer.parseInt(
                        request.getParameter(
                                "idMarca"
                        )
                )
        );

        producto.setCategoria(
                categoria
        );

        producto.setMarca(
                marca
        );

        producto.setCodigo(
                request.getParameter(
                        "codigo"
                )
        );

        producto.setNombre(
                request.getParameter(
                        "nombre"
                )
        );

        producto.setDescripcion(
                request.getParameter(
                        "descripcion"
                )
        );

        Part archivo
                = request.getPart(
                        "imagenPrincipal"
                );

        String nombreArchivo
                = archivo.getSubmittedFileName();

        ///
        String ruta
                = getServletContext()
                        .getRealPath(
                                "/uploads"
                        );

        File directorio
                = new File(
                        ruta
                );

        if (!directorio.exists()) {

            directorio.mkdirs();
        }

        ///
        if (nombreArchivo != null
                && !nombreArchivo.isEmpty()) {

            archivo.write(
                    ruta
                    + File.separator
                    + nombreArchivo
            );
        }

        ///
        producto.setImagenPrincipal(
                nombreArchivo
        );

        String peso
                = request.getParameter(
                        "peso"
                );

        if (peso == null || peso.trim().isEmpty()) {

            producto.setPeso(0.0);

        } else {

            producto.setPeso(
                    Double.parseDouble(
                            peso
                    )
            );
        }

        producto.setEdadRecomendada(
                request.getParameter(
                        "edadRecomendada"
                )
        );

        producto.setPrecioCompra(
                Double.parseDouble(
                        request.getParameter(
                                "precioCompra"
                        )
                )
        );

        producto.setPrecioVenta(
                Double.parseDouble(
                        request.getParameter(
                                "precioVenta"
                        )
                )
        );

        
        ProductoDAO dao
                = new ProductoDAO();

        String resultado
                = dao.registrar(
                        producto
                );

        if (resultado.equals(
                "CODIGO_EXISTE")) {

            request.setAttribute(
                    "mensajeError",
                    "Ya existe un producto con ese código."
            );

            cargarCombos(
                    request,
                    response
            );

            return;
        }

        response.sendRedirect(
                "ProductoServlet?accion=listar"
        );
    }

    private void listar(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException,
            IOException {

        ProductoDAO dao
                = new ProductoDAO();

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
                "listaProductos",
                dao.listarPaginado(
                        inicio,
                        registrosPorPagina
                )
        );

        int totalRegistros
                = dao.totalProductos();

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
                "/views/admin/productos.jsp"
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

        String nombre
                = request.getParameter(
                        "txtBuscar"
                );

        ProductoDAO dao
                = new ProductoDAO();

        /*NEW */
 /*List<Producto> lista =
            dao.buscar(
                    nombre
            );*/
 /*NEW*/
        request.setAttribute(
                "listaProductos",
                //lista
                dao.buscar(nombre)
        );

        request.getRequestDispatcher(
                "/views/admin/productos.jsp"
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

        int idProducto
                = Integer.parseInt(
                        request.getParameter(
                                "id"
                        )
                );

        ProductoDAO dao
                = new ProductoDAO();

        Producto producto
                = dao.buscarPorId(
                        idProducto
                );

        CategoriaDAO categoriaDAO
                = new CategoriaDAO();

        MarcaDAO marcaDAO
                = new MarcaDAO();

        request.setAttribute(
                "productoEditar",
                producto
        );

        request.setAttribute(
                "listaCategorias",
                categoriaDAO.listar()
        );

        request.setAttribute(
                "listaMarcas",
                marcaDAO.listar()
        );

        request.getRequestDispatcher(
                "/views/admin/producto-form.jsp"
        ).forward(
                request,
                response
        );
    }

    private void cambiarEstado(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException,
            IOException {

        int idProducto
                = Integer.parseInt(
                        request.getParameter(
                                "id"
                        )
                );

        ProductoDAO dao
                = new ProductoDAO();

        dao.cambiarEstado(
                idProducto
        );

        response.sendRedirect(
                "ProductoServlet?accion=listar"
        );
    }

    private void actualizar(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException,
            IOException {

        Producto producto
                = new Producto();

        producto.setIdProducto(
                Integer.parseInt(
                        request.getParameter(
                                "idProducto"
                        )
                )
        );

        Categoria categoria
                = new Categoria();

        categoria.setIdCategoria(
                Integer.parseInt(
                        request.getParameter(
                                "idCategoria"
                        )
                )
        );

        Marca marca
                = new Marca();

        marca.setIdMarca(
                Integer.parseInt(
                        request.getParameter(
                                "idMarca"
                        )
                )
        );

        producto.setCategoria(
                categoria
        );

        producto.setMarca(
                marca
        );

        producto.setCodigo(
                request.getParameter(
                        "codigo"
                )
        );

        producto.setNombre(
                request.getParameter(
                        "nombre"
                )
        );

        producto.setDescripcion(
                request.getParameter(
                        "descripcion"
                )
        );

        /*producto.setImagenPrincipal(
            request.getParameter(
                    "imagenPrincipal"
            )
    );*/
        Part archivo
                = request.getPart(
                        "imagenPrincipal"
                );

        String nombreArchivo
                = archivo.getSubmittedFileName();

        ///
        String ruta
                = getServletContext()
                        .getRealPath(
                                "/uploads"
                        );

        File directorio
                = new File(
                        ruta
                );

        if (!directorio.exists()) {

            directorio.mkdirs();
        }

        ///
        if (nombreArchivo != null
                && !nombreArchivo.isEmpty()) {

            archivo.write(
                    ruta
                    + File.separator
                    + nombreArchivo
            );
        }

        ///
        producto.setImagenPrincipal(
                nombreArchivo
        );

        String peso
                = request.getParameter(
                        "peso"
                );

        if (peso == null || peso.trim().isEmpty()) {

            producto.setPeso(0);

        } else {

            producto.setPeso(
                    Double.parseDouble(
                            peso
                    )
            );
        }

        producto.setEdadRecomendada(
                request.getParameter(
                        "edadRecomendada"
                )
        );

        producto.setPrecioCompra(
                Double.parseDouble(
                        request.getParameter(
                                "precioCompra"
                        )
                )
        );

        producto.setPrecioVenta(
                Double.parseDouble(
                        request.getParameter(
                                "precioVenta"
                        )
                )
        );

        ProductoDAO dao
                = new ProductoDAO();

        dao.actualizar(
                producto
        );

        response.sendRedirect(
                "ProductoServlet?accion=listar"
        );
    }
    
    
    //
    private void detalle(HttpServletRequest request,
                     HttpServletResponse response)
        throws ServletException, IOException {

    int idProducto = Integer.parseInt(
            request.getParameter("id")
    );
    
    /*ProductoDAO dao = new ProductoDAO();

    Producto producto =
            dao.buscaPorId(idProducto);

    request.setAttribute(
            "producto",
            producto
    );*/
    ProductoDAO dao = new ProductoDAO();
    Producto producto =
        dao.buscaPorId(idProducto);

List<ProductoVariante> variantes =
        varianteDAO.listarPorProducto(idProducto);

request.setAttribute(
        "producto",
        producto
);

//
List<ImagenProducto> imagenes =
        imagenDAO.listarPorProducto(idProducto);

request.setAttribute(
        "imagenes",
        imagenes
);

request.setAttribute(
        "variantes",
        variantes
);


///
List<Talla> tallas =
        tallaDAO.listarPorProducto(idProducto);

List<Color> colores =
        colorDAO.listarPorProducto(idProducto);

request.setAttribute(
        "tallas",
        tallas
);

request.setAttribute(
        "colores",
        colores
);



    request.getRequestDispatcher(
            "/views/tienda/detalle.jsp"
    ).forward(request, response);

}
    
    //
    
    private void stock(HttpServletRequest request,
                   HttpServletResponse response)
        throws IOException {

    int idProducto = Integer.parseInt(
            request.getParameter("idProducto")
    );

    int idTalla = Integer.parseInt(
            request.getParameter("idTalla")
    );

    int idColor = Integer.parseInt(
            request.getParameter("idColor")
    );

    ProductoVariante variante =
            varianteDAO.buscarVariante(
                    idProducto,
                    idTalla,
                    idColor
            );

    response.setContentType("application/json");

    PrintWriter out = response.getWriter();

    if (variante != null) {

        out.print("{");

        out.print("\"idVariante\":"
                + variante.getIdVariante());

        out.print(",");

        out.print("\"stock\":"
                + variante.getStock());

        out.print("}");

    } else {

        out.print("{");

        out.print("\"idVariante\":0,");

        out.print("\"stock\":0");

        out.print("}");

    }

}
    //

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
