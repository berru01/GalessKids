package dao;
import config.Conexion;
import interfaces.IMovimientoInventarioDAO;
import model.MovimientoInventario;
import model.ProductoVariante;
import model.Producto;
import model.Talla;
import model.Color;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MovimientoInventarioDAO
        implements IMovimientoInventarioDAO {

    @Override
    public List<MovimientoInventario> listar() {

        List<MovimientoInventario> lista
                = new ArrayList<>();

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_listar_movimientos()}"
                    );

            ResultSet rs
                    = cs.executeQuery();

            while (rs.next()) {

                MovimientoInventario m
                        = new MovimientoInventario();

                m.setIdMovimiento(
                        rs.getInt(
                                "id_movimiento"
                        )
                );

                Producto producto
                        = new Producto();

                producto.setNombre(
                        rs.getString(
                                "producto"
                        )
                );

                Talla talla
                        = new Talla();

                talla.setNombre(
                        rs.getString(
                                "talla"
                        )
                );

                Color color
                        = new Color();

                color.setNombre(
                        rs.getString(
                                "color"
                        )
                );

                ProductoVariante variante
                        = new ProductoVariante();

                variante.setProducto(
                        producto
                );

                variante.setTalla(
                        talla
                );

                variante.setColor(
                        color
                );

                m.setVariante(
                        variante
                );

                m.setTipoMovimiento(
                        rs.getString(
                                "tipo_movimiento"
                        )
                );

                m.setCantidad(
                        rs.getInt(
                                "cantidad"
                        )
                );

                m.setObservacion(
                        rs.getString(
                                "observacion"
                        )
                );

                m.setFechaMovimiento(
                        rs.getTimestamp(
                                "fecha_movimiento"
                        )
                );

                m.setEstado(
                        rs.getBoolean(
                                "estado"
                        )
                );

                lista.add(m);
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
            MovimientoInventario movimiento) {

        String resultado
                = "ERROR";

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_registrar_movimiento(?,?,?,?)}"
                    );

            cs.setInt(
                    1,
                    movimiento.getVariante()
                            .getIdVariante()
            );

            cs.setString(
                    2,
                    movimiento.getTipoMovimiento()
            );

            cs.setInt(
                    3,
                    movimiento.getCantidad()
            );

            cs.setString(
                    4,
                    movimiento.getObservacion()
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
    public MovimientoInventario buscarPorId(
            int idMovimiento) {

        MovimientoInventario movimiento
                = null;

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_buscar_movimiento_id(?)}"
                    );

            cs.setInt(
                    1,
                    idMovimiento
            );

            ResultSet rs
                    = cs.executeQuery();

            if (rs.next()) {

                movimiento
                        = new MovimientoInventario();

                movimiento.setIdMovimiento(
                        rs.getInt(
                                "id_movimiento"
                        )
                );

                ProductoVariante variante
                        = new ProductoVariante();

                variante.setIdVariante(
                        rs.getInt(
                                "id_variante"
                        )
                );

                movimiento.setVariante(
                        variante
                );

                movimiento.setTipoMovimiento(
                        rs.getString(
                                "tipo_movimiento"
                        )
                );

                movimiento.setCantidad(
                        rs.getInt(
                                "cantidad"
                        )
                );

                movimiento.setObservacion(
                        rs.getString(
                                "observacion"
                        )
                );

                movimiento.setEstado(
                        rs.getBoolean(
                                "estado"
                        )
                );

                movimiento.setFechaAnulacion(
                        rs.getTimestamp(
                                "fecha_anulacion"
                        )
                );

                movimiento.setMotivoAnulacion(
                        rs.getString(
                                "motivo_anulacion"
                        )
                );
            }

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }

        return movimiento;
    }

    @Override
    public String actualizar(
            MovimientoInventario movimiento) {

        String resultado
                = "ERROR";

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_actualizar_movimiento(?,?)}"
                    );

            cs.setInt(
                    1,
                    movimiento.getIdMovimiento()
            );

            cs.setString(
                    2,
                    movimiento.getObservacion()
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
    public String anular(
            int idMovimiento,
            String motivo) {

        String resultado
                = "ERROR";

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_anular_movimiento(?,?)}"
                    );

            cs.setInt(
                    1,
                    idMovimiento
            );

            cs.setString(
                    2,
                    motivo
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
    public List<MovimientoInventario> buscar(
            String nombreProducto) {

        List<MovimientoInventario> lista
                = new ArrayList<>();

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_buscar_movimiento(?)}"
                    );

            cs.setString(
                    1,
                    nombreProducto
            );

            ResultSet rs
                    = cs.executeQuery();

            while (rs.next()) {

                MovimientoInventario m
                        = new MovimientoInventario();

                m.setIdMovimiento(
                        rs.getInt(
                                "id_movimiento"
                        )
                );

                m.setTipoMovimiento(
                        rs.getString(
                                "tipo_movimiento"
                        )
                );

                m.setCantidad(
                        rs.getInt(
                                "cantidad"
                        )
                );

                m.setObservacion(
                        rs.getString(
                                "observacion"
                        )
                );

                m.setFechaMovimiento(
                        rs.getTimestamp(
                                "fecha_movimiento"
                        )
                );

                lista.add(m);
            }

            rs.close();
            cs.close();

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }

        return lista;
    }

    @Override
    public List<MovimientoInventario> listarPaginado(
            int inicio,
            int limite) {

        List<MovimientoInventario> lista
                = new ArrayList<>();

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_listar_movimientos_paginado(?,?)}"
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

                MovimientoInventario m
                        = new MovimientoInventario();

                m.setIdMovimiento(
                        rs.getInt("id_movimiento")
                );

                Producto producto
                        = new Producto();

                producto.setNombre(
                        rs.getString("producto")
                );

                Talla talla
                        = new Talla();

                talla.setNombre(
                        rs.getString("talla")
                );

                Color color
                        = new Color();

                color.setNombre(
                        rs.getString("color")
                );

                ProductoVariante variante
                        = new ProductoVariante();

                variante.setProducto(producto);
                variante.setTalla(talla);
                variante.setColor(color);

                m.setVariante(variante);

                m.setTipoMovimiento(
                        rs.getString("tipo_movimiento")
                );

                m.setCantidad(
                        rs.getInt("cantidad")
                );

                m.setFechaMovimiento(
                        rs.getTimestamp(
                                "fecha_movimiento"
                        )
                );

                m.setEstado(
                        rs.getBoolean("estado")
                );

                lista.add(m);
            }

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }

        return lista;
    }

    @Override
    public int totalMovimientos() {

        int total = 0;

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_total_movimientos()}"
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

}
