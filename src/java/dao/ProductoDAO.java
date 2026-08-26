package dao;

import config.Conexion;
import interfaces.IProductoDAO;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import model.Categoria;

import model.Marca;
import model.Producto;

public class ProductoDAO
        implements IProductoDAO {

    @Override
    public List<Producto> listar() {

        List<Producto> lista
                = new ArrayList<>();

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_listar_productos()}"
                    );

            ResultSet rs
                    = cs.executeQuery();

            while (rs.next()) {

                Producto producto
                        = new Producto();

                producto.setIdProducto(
                        rs.getInt(
                                "id_producto"
                        )
                );

                producto.setCodigo(
                        rs.getString(
                                "codigo"
                        )
                );

                producto.setNombre(
                        rs.getString(
                                "nombre"
                        )
                );

                producto.setImagenPrincipal(
                        rs.getString(
                                "imagen_principal"
                        )
                );

                System.out.println(
                        "IMAGEN BD: "
                        + rs.getString(
                                "imagen_principal"
                        )
                );

                Categoria categoria
                        = new Categoria();

                categoria.setNombre(
                        rs.getString(
                                "categoria"
                        )
                );

                producto.setCategoria(
                        categoria
                );

                Marca marca
                        = new Marca();

                marca.setNombre(
                        rs.getString(
                                "marca"
                        )
                );

                producto.setMarca(
                        marca
                );

                producto.setPrecioCompra(
                        rs.getDouble(
                                "precio_compra"
                        )
                );

                producto.setPrecioVenta(
                        rs.getDouble(
                                "precio_venta"
                        )
                );

                producto.setEstado(
                        rs.getBoolean(
                                "estado"
                        )
                );

                lista.add(
                        producto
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
            Producto producto) {
        System.out.println("ENTRO AL METODO REGISTRAR");
        String resultado
                = "ERROR";

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_registrar_producto(?,?,?,?,?,?,?,?,?,?)}"
                    );

            cs.setInt(
                    1,
                    producto.getCategoria()
                            .getIdCategoria()
            );

            cs.setInt(
                    2,
                    producto.getMarca()
                            .getIdMarca()
            );

            cs.setString(
                    3,
                    producto.getCodigo()
            );

            cs.setString(
                    4,
                    producto.getNombre()
            );

            cs.setString(
                    5,
                    producto.getDescripcion()
            );

            cs.setString(
                    6,
                    producto.getImagenPrincipal()
            );

            cs.setDouble(
                    7,
                    producto.getPeso()
            );

            cs.setString(
                    8,
                    producto.getEdadRecomendada()
            );

            cs.setDouble(
                    9,
                    producto.getPrecioCompra()
            );

            cs.setDouble(
                    10,
                    producto.getPrecioVenta()
            );

            cs.executeUpdate();

            resultado
                    = "OK";

        } catch (SQLException e) {

            if (e.getMessage().contains("Duplicate entry")) {

                resultado = "CODIGO_EXISTE";

            } else {

                resultado = "ERROR";
            }
        }

        /*catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }*/
        return resultado;
    }

    @Override
    public List<Producto> buscar(
            String nombre) {

        List<Producto> lista
                = new ArrayList<>();

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_buscar_producto(?)}"
                    );

            cs.setString(
                    1,
                    nombre
            );

            ResultSet rs
                    = cs.executeQuery();

            while (rs.next()) {

                Producto p
                        = new Producto();

                p.setIdProducto(
                        rs.getInt(
                                "id_producto"
                        )
                );

                p.setCodigo(
                        rs.getString(
                                "codigo"
                        )
                );

                p.setNombre(
                        rs.getString(
                                "nombre"
                        )
                );

                Categoria c
                        = new Categoria();

                c.setNombre(
                        rs.getString(
                                "categoria"
                        )
                );

                p.setCategoria(c);

                Marca m
                        = new Marca();

                m.setNombre(
                        rs.getString(
                                "marca"
                        )
                );

                p.setMarca(m);

                p.setPrecioCompra(
                        rs.getDouble(
                                "precio_compra"
                        )
                );

                p.setPrecioVenta(
                        rs.getDouble(
                                "precio_venta"
                        )
                );

                p.setEstado(
                        rs.getBoolean(
                                "estado"
                        )
                );

                lista.add(p);
            }

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }

        return lista;
    }

    @Override
    public Producto buscarPorId(
            int idProducto) {

        Producto producto
                = null;

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_buscar_producto_id(?)}"
                    );

            cs.setInt(
                    1,
                    idProducto
            );

            ResultSet rs
                    = cs.executeQuery();

            if (rs.next()) {

                producto
                        = new Producto();

                producto.setIdProducto(
                        rs.getInt(
                                "id_producto"
                        )
                );

                Categoria categoria
                        = new Categoria();

                categoria.setIdCategoria(
                        rs.getInt(
                                "id_categoria"
                        )
                );

                producto.setCategoria(
                        categoria
                );

                Marca marca
                        = new Marca();

                marca.setIdMarca(
                        rs.getInt(
                                "id_marca"
                        )
                );

                producto.setMarca(
                        marca
                );

                producto.setCodigo(
                        rs.getString(
                                "codigo"
                        )
                );

                producto.setNombre(
                        rs.getString(
                                "nombre"
                        )
                );

                producto.setDescripcion(
                        rs.getString(
                                "descripcion"
                        )
                );

                producto.setImagenPrincipal(
                        rs.getString(
                                "imagen_principal"
                        )
                );

                producto.setPeso(
                        rs.getDouble(
                                "peso"
                        )
                );

                producto.setEdadRecomendada(
                        rs.getString(
                                "edad_recomendada"
                        )
                );

                producto.setPrecioCompra(
                        rs.getDouble(
                                "precio_compra"
                        )
                );

                producto.setPrecioVenta(
                        rs.getDouble(
                                "precio_venta"
                        )
                );
            }

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }

        return producto;
    }

    @Override
    public String actualizar(
            Producto producto) {
        System.out.println("ENTRO AL METODO ACTUALIZAR");
        String resultado
                = "ERROR";

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_actualizar_producto(?,?,?,?,?,?,?,?,?,?,?)}"
                    );

            cs.setInt(
                    1,
                    producto.getIdProducto()
            );

            cs.setInt(
                    2,
                    producto.getCategoria()
                            .getIdCategoria()
            );

            cs.setInt(
                    3,
                    producto.getMarca()
                            .getIdMarca()
            );

            cs.setString(
                    4,
                    producto.getCodigo()
            );

            cs.setString(
                    5,
                    producto.getNombre()
            );

            cs.setString(
                    6,
                    producto.getDescripcion()
            );

            cs.setString(
                    7,
                    producto.getImagenPrincipal()
            );

            cs.setDouble(
                    8,
                    producto.getPeso()
            );

            cs.setString(
                    9,
                    producto.getEdadRecomendada()
            );

            cs.setDouble(
                    10,
                    producto.getPrecioCompra()
            );

            cs.setDouble(
                    11,
                    producto.getPrecioVenta()
            );

            cs.executeUpdate();

            resultado
                    = "OK";

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }

        return resultado;
    }

    @Override
    public String cambiarEstado(
            int idProducto) {

        String resultado = "ERROR";

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_cambiar_estado_producto(?)}"
                    );

            cs.setInt(
                    1,
                    idProducto
            );

            cs.executeUpdate();

            resultado = "OK";

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }

        return resultado;
    }


    /*Paginación*/
    public List<Producto> listarPaginado(
            int inicio,
            int limite) {

        List<Producto> lista
                = new ArrayList<>();

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_listar_productos_paginado(?,?)}"
                    );

            cs.setInt(1, inicio);
            cs.setInt(2, limite);

            ResultSet rs
                    = cs.executeQuery();

            while (rs.next()) {

                Producto p
                        = new Producto();

                p.setIdProducto(
                        rs.getInt("id_producto")
                );

                p.setCodigo(
                        rs.getString("codigo")
                );

                p.setNombre(
                        rs.getString("nombre")
                );

                p.setImagenPrincipal(
                        rs.getString(
                                "imagen_principal"
                        )
                );

                Categoria c
                        = new Categoria();

                c.setNombre(
                        rs.getString("categoria")
                );

                p.setCategoria(c);

                Marca m
                        = new Marca();

                m.setNombre(
                        rs.getString("marca")
                );

                p.setMarca(m);

                p.setPrecioCompra(
                        rs.getDouble("precio_compra")
                );

                p.setPrecioVenta(
                        rs.getDouble("precio_venta")
                );

                p.setEstado(
                        rs.getBoolean("estado")
                );

                lista.add(p);
            }

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }

        return lista;
    }

    public int totalProductos() {

        int total = 0;

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_total_productos()}"
                    );

            ResultSet rs
                    = cs.executeQuery();

            if (rs.next()) {

                total
                        = rs.getInt("total");
            }

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }

        return total;
    }
    
    
    //nuevos
    private List<Producto> listarPorProcedimiento(String procedimiento) {

    List<Producto> lista = new ArrayList<>();

    try {

        Connection cn = Conexion.getConexion();

        CallableStatement cs =
                cn.prepareCall("{CALL " + procedimiento + "()}");

        ResultSet rs = cs.executeQuery();

        while (rs.next()) {

            Producto producto = new Producto();

            producto.setIdProducto(rs.getInt("id_producto"));
            producto.setCodigo(rs.getString("codigo"));
            producto.setNombre(rs.getString("nombre"));
            producto.setDescripcion(rs.getString("descripcion"));
            producto.setImagenPrincipal(rs.getString("imagen_principal"));
            producto.setPrecioVenta(rs.getDouble("precio_venta"));

            Categoria categoria = new Categoria();
            categoria.setIdCategoria(rs.getInt("id_categoria"));
            categoria.setNombre(rs.getString("categoria"));
            producto.setCategoria(categoria);

            Marca marca = new Marca();
            marca.setIdMarca(rs.getInt("id_marca"));
            marca.setNombre(rs.getString("marca"));
            producto.setMarca(marca);

            lista.add(producto);

        }

        rs.close();
        cs.close();
        cn.close();

    } catch (Exception e) {

        e.printStackTrace();

    }

    return lista;

}
    
    
    @Override
public List<Producto> listarInicio() {
    return listarPorProcedimiento("sp_listar_productos_inicio");
}

@Override
public List<Producto> listarDestacados() {
    return listarPorProcedimiento("sp_listar_productos_destacados");
}

@Override
public List<Producto> listarNuevos() {
    return listarPorProcedimiento("sp_listar_productos_nuevos");
}

@Override
public List<Producto> listarOfertas() {
    return listarPorProcedimiento("sp_listar_productos_ofertas");
}

//
@Override
public Producto buscaPorId(int idProducto) {

    Producto producto = null;

    try {

        Connection cn = Conexion.getConexion();

        CallableStatement cs = cn.prepareCall(
                "{CALL sp_buscar_productos_id(?)}"
        );

        cs.setInt(1, idProducto);

        ResultSet rs = cs.executeQuery();

        if (rs.next()) {

            producto = new Producto();

            producto.setIdProducto(
                    rs.getInt("id_producto")
            );

            producto.setCodigo(
                    rs.getString("codigo")
            );

            producto.setNombre(
                    rs.getString("nombre")
            );

            producto.setDescripcion(
                    rs.getString("descripcion")
            );

            producto.setImagenPrincipal(
                    rs.getString("imagen_principal")
            );

            producto.setPeso(
                    rs.getDouble("peso")
            );

            producto.setEdadRecomendada(
                    rs.getString("edad_recomendada")
            );

            producto.setPrecioCompra(
                    rs.getDouble("precio_compra")
            );

            producto.setPrecioVenta(
                    rs.getDouble("precio_venta")
            );

            producto.setEstado(
                    rs.getBoolean("estado")
            );

            Categoria categoria = new Categoria();

            categoria.setIdCategoria(
                    rs.getInt("id_categoria")
            );

            categoria.setNombre(
                    rs.getString("categoria")
            );

            producto.setCategoria(categoria);

            Marca marca = new Marca();

            marca.setIdMarca(
                    rs.getInt("id_marca")
            );

            marca.setNombre(
                    rs.getString("marca")
            );

            producto.setMarca(marca);

        }

        rs.close();
        cs.close();
        cn.close();

    } catch (Exception e) {

        e.printStackTrace();

    }

    return producto;

}

//carrito
/*@Override
public ItemCarrito buscarVarianteCarrito(int idVariante) {

    ItemCarrito item = null;

    try {

        Connection cn =
                Conexion.getConexion();

        CallableStatement cs =
                cn.prepareCall(
                        "{CALL sp_buscar_variante_carrito(?)}"
                );

        cs.setInt(
                1,
                idVariante
        );

        ResultSet rs =
                cs.executeQuery();

        if (rs.next()) {

            item = new ItemCarrito();

            item.setIdProducto(
                    rs.getInt("id_producto")
            );

            item.setIdVariante(
                    rs.getInt("id_variante")
            );

            item.setProducto(
                    rs.getString("producto")
            );

            item.setImagen(
                    rs.getString("imagen_principal")
            );

            item.setPrecio(
                    rs.getDouble("precio_venta")
            );

            item.setTalla(
                    rs.getString("talla")
            );

            item.setColor(
                    rs.getString("color")
            );

        }

        rs.close();
        cs.close();
        cn.close();

    } catch (Exception e) {

        e.printStackTrace();

    }

    return item;

}



//nuevpoooooooo
public ItemCarrito obtenerItemCarrito(int idVariante) {

    ItemCarrito item = null;

    try {

        Connection cn = Conexion.getConexion();

        CallableStatement cs = cn.prepareCall(
                "{CALL sp_obtener_variante_carrito(?)}"
        );

        cs.setInt(1, idVariante);

        ResultSet rs = cs.executeQuery();

        if (rs.next()) {

            item = new ItemCarrito();

            Producto p = new Producto();

            p.setIdProducto(rs.getInt("id_producto"));
            p.setNombre(rs.getString("producto"));
            p.setImagenPrincipal(rs.getString("imagen_principal"));

            item.setProducto(p);

            item.setIdVariante(idVariante);
            item.setPrecio(rs.getDouble("precio_venta"));
            item.setTalla(rs.getString("talla"));
            item.setColor(rs.getString("color"));

        }

        rs.close();
        cs.close();
        cn.close();

    } catch (Exception e) {

        e.printStackTrace();

    }

    return item;

}*/

//barra buscar
public List<Producto> buscarWeb(
        String texto,
        String categoriaBuscar) {

    List<Producto> lista =
            new ArrayList<>();

    try {

        Connection cn =
                Conexion.getConexion();

        CallableStatement cs =
                cn.prepareCall(
                        "{CALL sp_buscar_productos_web(?,?)}");

        cs.setString(
                1,
                texto);

        cs.setString(
                2,
                categoriaBuscar);

        ResultSet rs =
                cs.executeQuery();

        while (rs.next()) {

            Producto producto =
                    new Producto();

            producto.setIdProducto(
                    rs.getInt("id_producto"));

            producto.setNombre(
                    rs.getString("nombre"));

            producto.setDescripcion(
                    rs.getString("descripcion"));

            producto.setImagenPrincipal(
                    rs.getString("imagen_principal"));

            producto.setPrecioVenta(
                    rs.getDouble("precio_venta"));

            producto.setEdadRecomendada(
                    rs.getString("edad_recomendada"));

            Categoria categoria =
                    new Categoria();

            categoria.setIdCategoria(
                    rs.getInt("id_categoria"));

            categoria.setNombre(
                    rs.getString("categoria"));

            producto.setCategoria(
                    categoria);

            Marca marca =
                    new Marca();

            marca.setIdMarca(
                    rs.getInt("id_marca"));

            marca.setNombre(
                    rs.getString("marca"));

            producto.setMarca(
                    marca);

            lista.add(
                    producto);

        }

    } catch (Exception e) {

        e.printStackTrace();

    }

    return lista;

}

//buscar web
@Override
public List<Producto> buscarCatalogo(
        String texto,
        int idCategoria,
        int idMarca) {

    List<Producto> lista =
            new ArrayList<>();

    try {

        Connection cn =
                Conexion.getConexion();

        CallableStatement cs =
                cn.prepareCall(
                        "{CALL sp_buscar_catalogo(?,?,?)}");

        cs.setString(
                1,
                texto);

        cs.setInt(
                2,
                idCategoria);

        cs.setInt(
                3,
                idMarca);

        ResultSet rs =
                cs.executeQuery();

        while (rs.next()) {

            Producto producto =
                    new Producto();

            producto.setIdProducto(
                    rs.getInt("id_producto"));

            producto.setCodigo(
                    rs.getString("codigo"));

            producto.setNombre(
                    rs.getString("nombre"));

            producto.setDescripcion(
                    rs.getString("descripcion"));

            producto.setImagenPrincipal(
                    rs.getString("imagen_principal"));

            producto.setEdadRecomendada(
                    rs.getString("edad_recomendada"));

            producto.setPrecioVenta(
                    rs.getDouble("precio_venta"));

            Categoria categoria =
                    new Categoria();

            categoria.setIdCategoria(
                    rs.getInt("id_categoria"));

            categoria.setNombre(
                    rs.getString("categoria"));

            producto.setCategoria(
                    categoria);

            Marca marca =
                    new Marca();

            marca.setIdMarca(
                    rs.getInt("id_marca"));

            marca.setNombre(
                    rs.getString("marca"));

            producto.setMarca(
                    marca);

            lista.add(
                    producto);

        }

    } catch (Exception e) {

        System.out.println(
                e.getMessage());

    }

    return lista;

}

}
