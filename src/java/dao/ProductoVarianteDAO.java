package dao;

import config.Conexion;
import interfaces.IProductoVarianteDAO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


import model.Color;
import model.Producto;
import model.ProductoVariante;
import model.Talla;

public class ProductoVarianteDAO
        implements IProductoVarianteDAO {

    
    @Override
    public List<ProductoVariante> listar() {

        List<ProductoVariante> lista
                = new ArrayList<>();

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_listar_variantes()}"
                    );

            ResultSet rs
                    = cs.executeQuery();

            while (rs.next()) {

                ProductoVariante pv
                        = new ProductoVariante();

                pv.setIdVariante(
                        rs.getInt(
                                "id_variante"
                        )
                );

                Producto producto
                        = new Producto();

                producto.setIdProducto(
                        rs.getInt(
                                "id_producto"
                        )
                );

                producto.setNombre(
                        rs.getString(
                                "producto"
                        )
                );

                pv.setProducto(
                        producto
                );

                Talla talla
                        = new Talla();

                talla.setIdTalla(
                        rs.getInt(
                                "id_talla"
                        )
                );

                talla.setNombre(
                        rs.getString(
                                "talla"
                        )
                );

                pv.setTalla(
                        talla
                );

                Color color
                        = new Color();

                color.setIdColor(
                        rs.getInt(
                                "id_color"
                        )
                );

                color.setNombre(
                        rs.getString(
                                "color"
                        )
                );

                pv.setColor(
                        color
                );

                pv.setStock(
                        rs.getInt(
                                "stock"
                        )
                );

                lista.add(
                        pv
                );
            }

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }

        return lista;
    }

    @Override
    public String registrar(
            ProductoVariante variante) {

        String resultado
                = "ERROR";

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_registrar_variante(?,?,?,?)}"
                    );

            cs.setInt(
                    1,
                    variante.getProducto()
                            .getIdProducto()
            );

            cs.setInt(
                    2,
                    variante.getTalla()
                            .getIdTalla()
            );

            cs.setInt(
                    3,
                    variante.getColor()
                            .getIdColor()
            );

            cs.setInt(
                    4,
                    variante.getStock()
            );

            cs.executeUpdate();

            resultado
                    = "OK";

        } /*catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }*/ catch (Exception e) {

            if (e.getMessage().contains("Duplicate")) {

                resultado
                        = "DUPLICADO";

            } else {

                resultado
                        = "ERROR";
            }

            System.out.println(
                    e.getMessage()
            );
        }

        return resultado;
    }

    @Override
    public ProductoVariante buscarPorId(
            int idVariante) {

        ProductoVariante variante = null;

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_buscar_variante_id(?)}"
                    );

            cs.setInt(
                    1,
                    idVariante
            );

            ResultSet rs
                    = cs.executeQuery();

            if (rs.next()) {

                variante
                        = new ProductoVariante();

                variante.setIdVariante(
                        rs.getInt(
                                "id_variante"
                        )
                );

                Producto producto
                        = new Producto();

                producto.setIdProducto(
                        rs.getInt(
                                "id_producto"
                        )
                );

                variante.setProducto(
                        producto
                );

                Talla talla
                        = new Talla();

                talla.setIdTalla(
                        rs.getInt(
                                "id_talla"
                        )
                );

                variante.setTalla(
                        talla
                );

                Color color
                        = new Color();

                color.setIdColor(
                        rs.getInt(
                                "id_color"
                        )
                );

                variante.setColor(
                        color
                );

                variante.setStock(
                        rs.getInt(
                                "stock"
                        )
                );
            }

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }

        return variante;
    }

    @Override
    public String actualizar(
            ProductoVariante variante) {

        String resultado
                = "ERROR";

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_actualizar_variante(?,?,?,?,?)}"
                    );

            cs.setInt(
                    1,
                    variante.getIdVariante()
            );

            cs.setInt(
                    2,
                    variante.getProducto()
                            .getIdProducto()
            );

            cs.setInt(
                    3,
                    variante.getTalla()
                            .getIdTalla()
            );

            cs.setInt(
                    4,
                    variante.getColor()
                            .getIdColor()
            );

            cs.setInt(
                    5,
                    variante.getStock()
            );

            cs.executeUpdate();

            resultado = "OK";

        } catch (Exception e) {

            if (e.getMessage().contains("Duplicate")) {

                resultado
                        = "DUPLICADO";

            } else {

                resultado
                        = "ERROR";
            }

            System.out.println(
                    e.getMessage()
            );
        }
        /*catch (Exception e) {

        System.out.println(
                e.getMessage()
        );
    }*/

        return resultado;
    }

    /*Nuevos*/
    @Override
    public List<ProductoVariante> buscar(
            String nombre) {

        List<ProductoVariante> lista
                = new ArrayList<>();

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_buscar_variante(?)}"
                    );

            cs.setString(
                    1,
                    nombre
            );

            ResultSet rs
                    = cs.executeQuery();

            while (rs.next()) {

                ProductoVariante variante
                        = new ProductoVariante();

                variante.setIdVariante(
                        rs.getInt("id_variante")
                );

                Producto producto
                        = new Producto();

                producto.setIdProducto(
                        rs.getInt("id_producto")
                );

                producto.setNombre(
                        rs.getString("producto")
                );

                variante.setProducto(
                        producto
                );

                Talla talla
                        = new Talla();

                talla.setIdTalla(
                        rs.getInt("id_talla")
                );

                talla.setNombre(
                        rs.getString("talla")
                );

                variante.setTalla(
                        talla
                );

                Color color
                        = new Color();

                color.setIdColor(
                        rs.getInt("id_color")
                );

                color.setNombre(
                        rs.getString("color")
                );

                variante.setColor(
                        color
                );

                variante.setStock(
                        rs.getInt("stock")
                );

                lista.add(
                        variante
                );
            }

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }

        return lista;
    }

    /*Paginación*/
    public int totalRegistros() {

        int total = 0;

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_total_variantes()}"
                    );

            ResultSet rs
                    = cs.executeQuery();

            if (rs.next()) {

                total
                        = rs.getInt(
                                "total"
                        );
            }

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }

        return total;
    }

    public List<ProductoVariante> listarPaginado(
            int inicio,
            int limite) {

        List<ProductoVariante> lista
                = new ArrayList<>();

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_listar_variantes_paginado(?,?)}"
                    );

            cs.setInt(
                    1,
                    inicio
            );

            cs.setInt(
                    2,
                    limite
            );

            ResultSet rs
                    = cs.executeQuery();

            while (rs.next()) {

                ProductoVariante variante
                        = new ProductoVariante();

                variante.setIdVariante(
                        rs.getInt(
                                "id_variante"
                        )
                );

                Producto producto
                        = new Producto();

                producto.setIdProducto(
                        rs.getInt(
                                "id_producto"
                        )
                );

                producto.setNombre(
                        rs.getString(
                                "producto"
                        )
                );

                variante.setProducto(
                        producto
                );

                Talla talla
                        = new Talla();

                talla.setIdTalla(
                        rs.getInt(
                                "id_talla"
                        )
                );

                talla.setNombre(
                        rs.getString(
                                "talla"
                        )
                );

                variante.setTalla(
                        talla
                );

                Color color
                        = new Color();

                color.setIdColor(
                        rs.getInt(
                                "id_color"
                        )
                );

                color.setNombre(
                        rs.getString(
                                "color"
                        )
                );

                variante.setColor(
                        color
                );

                variante.setStock(
                        rs.getInt(
                                "stock"
                        )
                );

                lista.add(
                        variante
                );
            }

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }

        return lista;
    }

    //NEW RECIENTE
    @Override
    public List<ProductoVariante> listarParaCompra() {

        List<ProductoVariante> lista
                = new ArrayList<>();

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_listar_variantes_compra()}"
                    );

            ResultSet rs
                    = cs.executeQuery();

            while (rs.next()) {

                ProductoVariante variante
                        = new ProductoVariante();

                variante.setIdVariante(
                        rs.getInt(
                                "id_variante"
                        )
                );

                Producto producto
                        = new Producto();

                producto.setNombre(
                        rs.getString(
                                "producto"
                        )
                );

                variante.setProducto(
                        producto
                );

                Talla talla
                        = new Talla();

                talla.setNombre(
                        rs.getString(
                                "talla"
                        )
                );

                variante.setTalla(
                        talla
                );

                Color color
                        = new Color();

                color.setNombre(
                        rs.getString(
                                "color"
                        )
                );

                variante.setColor(
                        color
                );

                variante.setStock(
                        rs.getInt(
                                "stock"
                        )
                );

                lista.add(
                        variante
                );
            }

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }

        return lista;
    }
    
    //PARA VENTAS PENDIENTE.............................
     @Override
    public List<ProductoVariante> listarParaVenta() {

        List<ProductoVariante> lista
                = new ArrayList<>();

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_listar_variantes_venta()}"
                    );

            ResultSet rs
                    = cs.executeQuery();

            while (rs.next()) {

                ProductoVariante variante
                        = new ProductoVariante();

                variante.setIdVariante(
                        rs.getInt(
                                "id_variante"
                        )
                );

                Producto producto
                        = new Producto();

                producto.setNombre(
                        rs.getString(
                                "producto"
                        )
                );

                variante.setProducto(
                        producto
                );

                Talla talla
                        = new Talla();

                talla.setNombre(
                        rs.getString(
                                "talla"
                        )
                );

                variante.setTalla(
                        talla
                );

                Color color
                        = new Color();

                color.setNombre(
                        rs.getString(
                                "color"
                        )
                );

                variante.setColor(
                        color
                );

                variante.setStock(
                        rs.getInt(
                                "stock"
                        )
                );

                lista.add(
                        variante
                );
            }

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }

        return lista;
    }
    
    
    @Override
public List<ProductoVariante> listarPorProducto(int idProducto) {

    List<ProductoVariante> lista = new ArrayList<>();

    try {

        Connection cn = Conexion.getConexion();

        CallableStatement cs = cn.prepareCall(
                "{CALL sp_listar_variantes_producto(?)}"
        );

        cs.setInt(1, idProducto);

        ResultSet rs = cs.executeQuery();

        while (rs.next()) {

            ProductoVariante variante = new ProductoVariante();

            variante.setIdVariante(
                    rs.getInt("id_variante")
            );

            Talla talla = new Talla();

            talla.setIdTalla(
                    rs.getInt("id_talla")
            );

            talla.setNombre(
                    rs.getString("talla")
            );

            variante.setTalla(talla);

            Color color = new Color();

            color.setIdColor(
                    rs.getInt("id_color")
            );

            color.setNombre(
                    rs.getString("color")
            );

            variante.setColor(color);

            variante.setStock(
                    rs.getInt("stock")
            );

            lista.add(variante);

        }

        rs.close();
        cs.close();
        cn.close();

    } catch (Exception e) {

        e.printStackTrace();

    }

    return lista;

}
///
@Override
public ProductoVariante buscarVariante(
        int idProducto,
        int idTalla,
        int idColor) {

    ProductoVariante variante = null;

    try {

        Connection cn = Conexion.getConexion();

        CallableStatement cs = cn.prepareCall(
                "{CALL sp_buscar_stock_variante(?,?,?)}"
        );

        cs.setInt(1, idProducto);
        cs.setInt(2, idTalla);
        cs.setInt(3, idColor);

        ResultSet rs = cs.executeQuery();

        if (rs.next()) {

            variante = new ProductoVariante();

            variante.setIdVariante(
                    rs.getInt("id_variante")
            );

            variante.setStock(
                    rs.getInt("stock")
            );

        }

        rs.close();
        cs.close();
        cn.close();

    } catch (Exception e) {

        e.printStackTrace();

    }

    return variante;

}



@Override
public ProductoVariante buscarParaCarrito(int idVariante) {

    ProductoVariante variante = null;

    try {

        Connection cn = Conexion.getConexion();

        CallableStatement cs =
                cn.prepareCall(
                        "{CALL sp_buscar_variante_carrito(?)}"
                );

        cs.setInt(1, idVariante);

        ResultSet rs = cs.executeQuery();

        if (rs.next()) {

            variante = new ProductoVariante();

            variante.setIdVariante(
                    rs.getInt("id_variante")
            );

            variante.setStock(
                    rs.getInt("stock")
            );

            Producto producto = new Producto();

            producto.setIdProducto(
                    rs.getInt("id_producto")
            );

            producto.setNombre(
                    rs.getString("nombre")
            );

            producto.setImagenPrincipal(
                    rs.getString("imagen_principal")
            );

            producto.setPrecioVenta(
                    rs.getDouble("precio_venta")
            );

            variante.setProducto(producto);

            Talla talla = new Talla();

            talla.setNombre(
                    rs.getString("talla")
            );

            variante.setTalla(talla);

            Color color = new Color();

            color.setNombre(
                    rs.getString("color")
            );

            variante.setColor(color);

        }

        rs.close();
        cs.close();
        cn.close();

    } catch (Exception e) {

        e.printStackTrace();

    }

    return variante;

}

}
