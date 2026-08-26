package dao;



import config.Conexion;
import interfaces.ICarritoDAO;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Carrito;
import model.CarritoItem;
import model.Color;
import model.Producto;
import model.ProductoVariante;
import model.Talla;

public class CarritoDAO implements ICarritoDAO {
    
    @Override
public int obtenerCarritoActivo(int idCliente) {

    int idCarrito = 0;

    try {

        Connection cn =
                Conexion.getConexion();

        CallableStatement cs =
                cn.prepareCall(
                        "{CALL sp_obtener_carrito_activo(?)}"
                );

        cs.setInt(
                1,
                idCliente
        );

        ResultSet rs =
                cs.executeQuery();

        if (rs.next()) {

            idCarrito =
                    rs.getInt(
                            "id_carrito"
                    );

        }

        rs.close();
        cs.close();
        cn.close();

    } catch (Exception e) {

        e.printStackTrace();

    }

    return idCarrito;

}

@Override
public int crearCarrito(int idCliente) {

    int idCarrito = 0;

    try {

        Connection cn =
                Conexion.getConexion();

        CallableStatement cs =
                cn.prepareCall(
                        "{CALL sp_crear_carrito(?)}"
                );

        cs.setInt(
                1,
                idCliente
        );

        ResultSet rs =
                cs.executeQuery();

        if (rs.next()) {

            idCarrito =
                    rs.getInt(
                            "id_carrito"
                    );

        }

        rs.close();
        cs.close();
        cn.close();

    } catch (Exception e) {

        e.printStackTrace();

    }

    return idCarrito;

}

@Override
public void agregarProducto(
        int idCarrito,
        int idVariante,
        int cantidad,
        double precio) {

    try {

        Connection cn =
                Conexion.getConexion();

        CallableStatement cs =
                cn.prepareCall(
                        "{CALL sp_agregar_producto_carrito(?,?,?,?)}"
                );

        cs.setInt(
                1,
                idCarrito
        );

        cs.setInt(
                2,
                idVariante
        );

        cs.setInt(
                3,
                cantidad
        );

        cs.setDouble(
                4,
                precio
        );

        cs.executeUpdate();

        cs.close();
        cn.close();

    } catch (Exception e) {

        e.printStackTrace();

    }

}


@Override
public void actualizarCantidad(
        int idCarrito,
        int idVariante,
        int cantidad) {

    try {

        Connection cn =
                Conexion.getConexion();

        CallableStatement cs =
                cn.prepareCall(
                        "{CALL sp_actualizar_cantidad_carrito(?,?,?)}"
                );

        cs.setInt(
                1,
                idCarrito
        );

        cs.setInt(
                2,
                idVariante
        );

        cs.setInt(
                3,
                cantidad
        );

        cs.executeUpdate();

        cs.close();
        cn.close();

    } catch (Exception e) {

        e.printStackTrace();

    }

}


@Override
public void eliminarProducto(
        int idCarrito,
        int idVariante) {

    try {

        Connection cn =
                Conexion.getConexion();

        CallableStatement cs =
                cn.prepareCall(
                        "{CALL sp_eliminar_producto_carrito(?,?)}"
                );

        cs.setInt(
                1,
                idCarrito
        );

        cs.setInt(
                2,
                idVariante
        );

        cs.executeUpdate();

        cs.close();
        cn.close();

    } catch (Exception e) {

        e.printStackTrace();

    }

}


@Override
public void vaciarCarrito(int idCarrito) {

    try {

        Connection cn =
                Conexion.getConexion();

        CallableStatement cs =
                cn.prepareCall(
                        "{CALL sp_vaciar_carrito(?)}"
                );

        cs.setInt(
                1,
                idCarrito
        );

        cs.executeUpdate();

        cs.close();
        cn.close();

    } catch (Exception e) {

        e.printStackTrace();

    }

}

@Override
public List<CarritoItem> listarItems(int idCarrito) {

    List<CarritoItem> lista =
            new ArrayList<>();

    try {

        Connection cn =
                Conexion.getConexion();

        CallableStatement cs =
                cn.prepareCall(
                        "{CALL sp_listar_carrito(?)}"
                );

        cs.setInt(
                1,
                idCarrito
        );

        ResultSet rs =
                cs.executeQuery();

        while (rs.next()) {

            CarritoItem item =
                    new CarritoItem();

            item.setIdVariante(
                    rs.getInt("id_variante")
            );

            item.setIdProducto(
                    rs.getInt("id_producto")
            );

            item.setNombreProducto(
                    rs.getString("nombre")
            );

            item.setImagen(
                    rs.getString("imagen_principal")
            );

            item.setPrecio(
                    rs.getDouble("precio")
            );

            item.setCantidad(
                    rs.getInt("cantidad")
            );

            item.setTalla(
                    rs.getString("talla")
            );

            item.setColor(
                    rs.getString("color")
            );

            lista.add(item);

        }

        rs.close();
        cs.close();
        cn.close();

    } catch (Exception e) {

        e.printStackTrace();

    }

    return lista;

}

//carrito
public int obtenerOCrearCarrito(int idCliente) {

    int idCarrito =
            obtenerCarritoActivo(idCliente);

    if (idCarrito == 0) {

        idCarrito =
                crearCarrito(idCliente);

    }

    return idCarrito;

}

public Carrito cargarCarrito(int idCliente) {

    Carrito carrito =
            new Carrito();

    int idCarrito =
            obtenerOCrearCarrito(idCliente);

    List<CarritoItem> items =
            listarItems(idCarrito);

    carrito.setItems(items);

    return carrito;

}

//
public void marcarComoComprado(
        int idCliente) {

    try {

        Connection cn =
                Conexion.getConexion();

        CallableStatement cs =
                cn.prepareCall(
                        "{CALL sp_marcar_carrito_comprado(?)}");

        cs.setInt(
                1,
                idCliente);

        cs.executeUpdate();

    } catch (Exception e) {

        System.out.println(
                e.getMessage());

    }

}

}