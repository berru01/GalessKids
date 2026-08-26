package dao;

import java.util.ArrayList;
import java.util.List;

import java.util.ArrayList;
import java.util.List;

import config.Conexion;
import interfaces.IVentaDAO;
import interfaces.IDetalleVentaDAO;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Cliente;
import model.Cupon;
import model.Venta;
import model.DetalleVenta;
import model.MetodoPago;
import model.ResumenPedidos;
import model.Usuario;

public class VentaDAO implements IVentaDAO {

    @Override
    public int totalRegistros() {

        int total = 0;

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_total_ventas()}"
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

    @Override
    public List<Venta> listar() {

        List<Venta> lista
                = new ArrayList<>();

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_listar_ventas()}"
                    );

            ResultSet rs
                    = cs.executeQuery();

            while (rs.next()) {

                Venta venta
                        = new Venta();

                venta.setIdVenta(
                        rs.getInt(
                                "id_venta"
                        )
                );

                //
                Cliente cliente
                        = new Cliente();

                cliente.setIdCliente(
                        rs.getInt(
                                "id_cliente"));

                cliente.setNombres(
                        rs.getString(
                                "cliente"));

                venta.setCliente(
                        cliente);
                //

                venta.setTipoComprobante(
                        rs.getString(
                                "tipo_comprobante"
                        )
                );

                venta.setNumeroComprobante(
                        rs.getString(
                                "numero_comprobante"
                        )
                );

                venta.setFechaVenta(
                        rs.getTimestamp(
                                "fecha_venta"
                        )
                );

                venta.setTotal(
                        rs.getDouble(
                                "total"
                        )
                );

                venta.setEstado(
                        rs.getString(
                                "estado"
                        )
                );

                lista.add(
                        venta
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
    public List<Venta> buscar(
            String texto) {

        List<Venta> lista
                = new ArrayList<>();

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_buscar_venta(?)}");

            cs.setString(
                    1,
                    texto);

            ResultSet rs
                    = cs.executeQuery();

            while (rs.next()) {

                Venta venta
                        = new Venta();

                venta.setIdVenta(
                        rs.getInt(
                                "id_venta"));
//
                Cliente cliente
                        = new Cliente();

                cliente.setNombres(
                        rs.getString(
                                "cliente"));

                venta.setCliente(
                        cliente);

                Usuario usuario
                        = new Usuario();

                usuario.setNombres(
                        rs.getString(
                                "usuario"));

                venta.setUsuario(
                        usuario);

                MetodoPago metodoPago
                        = new MetodoPago();

                metodoPago.setNombre(
                        rs.getString(
                                "metodo_pago"));

                venta.setMetodoPago(
                        metodoPago);

                //
                venta.setTipoComprobante(
                        rs.getString(
                                "tipo_comprobante"));

                venta.setNumeroComprobante(
                        rs.getString(
                                "numero_comprobante"));

                venta.setFechaVenta(
                        rs.getTimestamp(
                                "fecha_venta"));

                venta.setTotal(
                        rs.getDouble(
                                "total"));

                venta.setEstado(
                        rs.getString(
                                "estado"));

                lista.add(
                        venta);
            }

        } catch (Exception e) {

            System.out.println(
                    e.getMessage());
        }

        return lista;
    }

    public List<Venta> listarPaginado(
            int inicio,
            int limite) {

        List<Venta> lista
                = new ArrayList<>();

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_listar_ventas_paginado(?,?)}"
                    );

            cs.setInt(
                    1,
                    inicio);

            cs.setInt(
                    2,
                    limite);

            ResultSet rs
                    = cs.executeQuery();

            while (rs.next()) {

                Venta venta
                        = new Venta();

                venta.setIdVenta(
                        rs.getInt(
                                "id_venta"));

                Cliente cliente
                        = new Cliente();

                cliente.setNombres(
                        rs.getString(
                                "cliente"));

                venta.setCliente(
                        cliente);

                Usuario usuario
                        = new Usuario();

                usuario.setNombres(
                        rs.getString(
                                "usuario"));

                venta.setUsuario(
                        usuario);

                MetodoPago metodoPago
                        = new MetodoPago();

                metodoPago.setNombre(
                        rs.getString(
                                "metodo_pago"));

                venta.setMetodoPago(
                        metodoPago);

                venta.setTipoComprobante(
                        rs.getString(
                                "tipo_comprobante"));

                venta.setNumeroComprobante(
                        rs.getString(
                                "numero_comprobante"));

                venta.setFechaVenta(
                        rs.getTimestamp(
                                "fecha_venta"));

                venta.setTotal(
                        rs.getDouble(
                                "total"));

                venta.setEstado(
                        rs.getString(
                                "estado"));

                lista.add(
                        venta);
            }

        } catch (Exception e) {

            System.out.println(
                    e.getMessage());
        }

        return lista;
    }

    @Override
    public String registrar(
            Venta venta) {

        String resultado = "ERROR";

        Connection cn = null;

        try {

            cn = Conexion.getConexion();

            cn.setAutoCommit(false);

            int idVenta = 0;

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_registrar_venta(?,?,?,?,?,?,?,?,?,?,?,?,?)}");
            cs.setInt(
                    1,
                    venta.getIdCliente());

            cs.setInt(
                    2,
                    venta.getIdUsuario());

            cs.setInt(
                    3,
                    venta.getIdMetodoPago());

            /*cs.setInt(
                4,
                venta.getIdCupon());*/
            if (venta.getIdCupon() <= 0) {

                cs.setNull(
                        4,
                        java.sql.Types.INTEGER);

            } else {

                cs.setInt(
                        4,
                        venta.getIdCupon());
            }
            //

            cs.setString(
                    5,
                    venta.getOrigenVenta());

            cs.setString(
                    6,
                    venta.getTipoComprobante());

            cs.setString(
                    7,
                    venta.getSerie());

            cs.setString(
                    8,
                    venta.getCorrelativo());

            cs.setString(
                    9,
                    venta.getNumeroComprobante());

            cs.setDouble(
                    10,
                    venta.getSubtotal());

            cs.setDouble(
                    11,
                    venta.getIgv());

            cs.setDouble(
                    12,
                    venta.getDescuento());

            cs.setDouble(
                    13,
                    venta.getTotal());

            ResultSet rs
                    = cs.executeQuery();

            if (rs.next()) {

                idVenta
                        = rs.getInt(
                                "id_venta");
            }
            for (DetalleVenta d
                    : venta.getDetalles()) {
                CallableStatement csDetalle
                        = cn.prepareCall(
                                "{CALL sp_registrar_detalle_venta(?,?,?,?,?)}");

                csDetalle.setInt(
                        1,
                        idVenta);

                csDetalle.setInt(
                        2,
                        d.getIdVariante());

                csDetalle.setInt(
                        3,
                        d.getCantidad());

                csDetalle.setDouble(
                        4,
                        d.getPrecio());

                csDetalle.setDouble(
                        5,
                        d.getSubtotal());

                csDetalle.execute();
                PreparedStatement psStock
                        = cn.prepareStatement(
                                """
                            UPDATE producto_variantes
                            SET stock = stock - ?
                            WHERE id_variante = ?
                            """);

                psStock.setInt(
                        1,
                        d.getCantidad());

                psStock.setInt(
                        2,
                        d.getIdVariante());

                psStock.executeUpdate();
                CallableStatement csMovimiento
                        = cn.prepareCall(
                                "{CALL sp_registrar_movimiento(?,?,?,?)}");

                csMovimiento.setInt(
                        1,
                        d.getIdVariante());

                csMovimiento.setString(
                        2,
                        "SALIDA");

                csMovimiento.setInt(
                        3,
                        d.getCantidad());

                csMovimiento.setString(
                        4,
                        "Venta N° "
                        + venta.getNumeroComprobante());

                csMovimiento.execute();
            }
            cn.commit();

            resultado = "OK";
        } catch (Exception e) {

            try {

                if (cn != null) {

                    cn.rollback();
                }

            } catch (Exception ex) {
            }

            System.out.println(
                    e.getMessage());

        } finally {

            try {

                if (cn != null) {

                    cn.setAutoCommit(true);

                    cn.close();
                }

            } catch (Exception e) {
            }
        }

        return resultado;
    }

    @Override
    public String anular(
            int idVenta) {

        String resultado
                = "ERROR";

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_anular_venta(?)}"
                    );

            cs.setInt(
                    1,
                    idVenta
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
    public Venta buscarPorId(
            int idVenta) {

        Venta venta = null;

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_buscar_venta_id(?)}"
                    );

            cs.setInt(
                    1,
                    idVenta
            );

            ResultSet rs
                    = cs.executeQuery();

            if (rs.next()) {

                venta
                        = new Venta();

                //
                Cliente cliente
                        = new Cliente();

                cliente.setIdCliente(
                        rs.getInt(
                                "id_cliente"));

                cliente.setNombres(
                        rs.getString(
                                "cliente_nombres"));

                cliente.setApellidos(
                        rs.getString(
                                "cliente_apellidos"));

                venta.setCliente(
                        cliente);

                Usuario usuario
                        = new Usuario();

                usuario.setIdUsuario(
                        rs.getInt(
                                "id_usuario"));

                usuario.setNombres(
                        rs.getString(
                                "usuario_nombres"));

                usuario.setApellidos(
                        rs.getString(
                                "usuario_apellidos"));

                venta.setUsuario(
                        usuario);

                MetodoPago metodoPago
                        = new MetodoPago();

                metodoPago.setIdPago(
                        rs.getInt(
                                "id_metodo_pago"));

                metodoPago.setNombre(
                        rs.getString(
                                "metodo_pago"));

                venta.setMetodoPago(
                        metodoPago);

//
                venta.setIdVenta(
                        rs.getInt(
                                "id_venta"
                        )
                );

                venta.setIdCliente(
                        rs.getInt(
                                "id_cliente"
                        )
                );

                venta.setIdUsuario(
                        rs.getInt(
                                "id_usuario"
                        )
                );

                venta.setIdMetodoPago(
                        rs.getInt(
                                "id_metodo_pago"
                        )
                );

                venta.setIdCupon(
                        rs.getInt(
                                "id_cupon"
                        )
                );

                venta.setOrigenVenta(
                        rs.getString(
                                "origen_venta"
                        )
                );

                venta.setTipoComprobante(
                        rs.getString(
                                "tipo_comprobante"
                        )
                );

                venta.setSerie(
                        rs.getString(
                                "serie"
                        )
                );

                venta.setCorrelativo(
                        rs.getString(
                                "correlativo"
                        )
                );

                venta.setNumeroComprobante(
                        rs.getString(
                                "numero_comprobante"
                        )
                );

                venta.setFechaVenta(
                        rs.getTimestamp(
                                "fecha_venta"
                        )
                );

                venta.setSubtotal(
                        rs.getDouble(
                                "subtotal"
                        )
                );

                venta.setIgv(
                        rs.getDouble(
                                "igv"
                        )
                );

                venta.setDescuento(
                        rs.getDouble(
                                "descuento"
                        )
                );

                venta.setTotal(
                        rs.getDouble(
                                "total"
                        )
                );

                venta.setEstado(
                        rs.getString(
                                "estado"
                        )
                );

                List<DetalleVenta> detalles
                        = new ArrayList<>();

                CallableStatement csDetalle
                        = cn.prepareCall(
                                "{CALL sp_listar_detalle_venta(?)}"
                        );

                csDetalle.setInt(
                        1,
                        idVenta
                );

                ResultSet rsDetalle
                        = csDetalle.executeQuery();

                while (rsDetalle.next()) {

                    DetalleVenta detalle
                            = new DetalleVenta();

                    //
                    detalle.setProducto(
                            rsDetalle.getString(
                                    "producto"));

                    detalle.setTalla(
                            rsDetalle.getString(
                                    "talla"));

                    detalle.setColor(
                            rsDetalle.getString(
                                    "color"));
//

                    detalle.setIdDetalleVenta(
                            rsDetalle.getInt(
                                    "id_detalle_venta"
                            )
                    );

                    detalle.setIdVenta(
                            rsDetalle.getInt(
                                    "id_venta"
                            )
                    );

                    detalle.setIdVariante(
                            rsDetalle.getInt(
                                    "id_variante"
                            )
                    );

                    detalle.setCantidad(
                            rsDetalle.getInt(
                                    "cantidad"
                            )
                    );

                    detalle.setPrecio(
                            rsDetalle.getDouble(
                                    "precio"
                            )
                    );

                    detalle.setSubtotal(
                            rsDetalle.getDouble(
                                    "subtotal"
                            )
                    );

                    detalles.add(
                            detalle
                    );
                }

                venta.setDetalles(
                        detalles
                );
            }

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }

        return venta;
    }

//
    public int contar() {

        int total = 0;

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_contar_ventas()}");

            ResultSet rs
                    = cs.executeQuery();

            if (rs.next()) {

                total
                        = rs.getInt(
                                "total");
            }

        } catch (Exception e) {

            System.out.println(
                    e.getMessage());
        }

        return total;
    }

//bleta
    public String generarCorrelativo(String serie) {

        String correlativo = "000001";

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_generar_correlativo_venta(?)}"
                    );

            cs.setString(
                    1,
                    serie
            );

            ResultSet rs
                    = cs.executeQuery();

            if (rs.next()) {

                correlativo
                        = rs.getString(
                                "correlativo"
                        );

            }

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );

        }

        return correlativo;

    }

    /* METODOS PARA WEB*/
    public List<Venta> listarPedidosWeb() {

        List<Venta> lista = new ArrayList<>();

        try {

            Connection cn = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_listar_pedidos_web()}");

            ResultSet rs = cs.executeQuery();

            while (rs.next()) {

                Venta venta = new Venta();

                venta.setIdVenta(
                        rs.getInt("id_venta"));

                venta.setFechaVenta(
                        rs.getTimestamp("fecha_venta"));

                venta.setNumeroComprobante(
                        rs.getString("numero_comprobante"));

                venta.setTotal(
                        rs.getDouble("total"));

                venta.setEstado(
                        rs.getString("estado"));

                venta.setEstadoPedido(
                        rs.getString("estado_pedido"));

                Cliente cliente = new Cliente();

                cliente.setIdCliente(
                        rs.getInt("id_cliente"));

                cliente.setNombres(
                        rs.getString("nombres"));

                cliente.setApellidos(
                        rs.getString("apellidos"));

                venta.setCliente(cliente);

                MetodoPago metodo = new MetodoPago();

                metodo.setIdPago(
                        rs.getInt("id_metodo_pago"));

                metodo.setNombre(
                        rs.getString("metodo_pago"));

                venta.setMetodoPago(metodo);

                lista.add(venta);

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return lista;

    }

    public List<Venta> listarPedidosPorEstado(
            String estadoPedido) {

        List<Venta> lista = new ArrayList<>();

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_listar_pedidos_estado(?)}");

            cs.setString(
                    1,
                    estadoPedido);

            ResultSet rs
                    = cs.executeQuery();

            while (rs.next()) {

                Venta venta = new Venta();

                venta.setIdVenta(
                        rs.getInt("id_venta"));

                venta.setFechaVenta(
                        rs.getTimestamp("fecha_venta"));

                venta.setNumeroComprobante(
                        rs.getString("numero_comprobante"));

                venta.setTotal(
                        rs.getDouble("total"));

                venta.setEstado(
                        rs.getString("estado"));

                venta.setEstadoPedido(
                        rs.getString("estado_pedido"));

                Cliente cliente = new Cliente();

                cliente.setIdCliente(
                        rs.getInt("id_cliente"));

                cliente.setNombres(
                        rs.getString("nombres"));

                cliente.setApellidos(
                        rs.getString("apellidos"));

                venta.setCliente(cliente);

                MetodoPago metodo = new MetodoPago();

                metodo.setIdPago(
                        rs.getInt("id_metodo_pago"));

                metodo.setNombre(
                        rs.getString("metodo_pago"));

                venta.setMetodoPago(metodo);

                lista.add(venta);

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return lista;

    }


    /*public boolean cambiarEstadoPedido(
        int idVenta,
        String estadoPedido) {

    try {

        Connection cn =
                Conexion.getConexion();

        CallableStatement cs =
                cn.prepareCall(
                        "{CALL sp_cambiar_estado_pedido(?,?)}");

        cs.setInt(
                1,
                idVenta);

        cs.setString(
                2,
                estadoPedido);

        return cs.executeUpdate() > 0;

    } catch (Exception e) {

        e.printStackTrace();

    }

    return false;

}*/
    public boolean cambiarEstadoPedido(
            int idVenta,
            String estadoPedido) {

        Connection cn = null;
        CallableStatement cs = null;

        try {

            cn = Conexion.getConexion();

            cs = cn.prepareCall(
                    "{CALL sp_cambiar_estado_pedido(?,?)}");

            cs.setInt(
                    1,
                    idVenta);

            cs.setString(
                    2,
                    estadoPedido);

            return cs.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();

        } finally {

            try {

                if (cs != null) {

                    cs.close();

                }

                if (cn != null) {

                    cn.close();

                }

            } catch (Exception e) {

            }

        }

        return false;

    }

    public Venta buscarPedidoWeb(
            int idVenta) {

        Venta venta = null;

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_buscar_pedido_id(?)}");

            cs.setInt(
                    1,
                    idVenta);

            ResultSet rs
                    = cs.executeQuery();

            if (rs.next()) {

                venta = new Venta();

                venta.setIdVenta(
                        rs.getInt("id_venta"));

                venta.setFechaVenta(
                        rs.getTimestamp("fecha_venta"));

                venta.setNumeroComprobante(
                        rs.getString("numero_comprobante"));

                venta.setSubtotal(
                        rs.getDouble("subtotal"));

                venta.setIgv(
                        rs.getDouble("igv"));

                venta.setDescuento(
                        rs.getDouble("descuento"));

                venta.setTotal(
                        rs.getDouble("total"));

                venta.setEstado(
                        rs.getString("estado"));

                venta.setEstadoPedido(
                        rs.getString("estado_pedido"));

                /*Cliente cliente = new Cliente();

            cliente.setIdCliente(
                    rs.getInt("id_cliente"));

            cliente.setNombres(
                    rs.getString("nombres"));

            cliente.setApellidos(
                    rs.getString("apellidos"));

            venta.setCliente(cliente);*/
                Cliente cliente = new Cliente();

                cliente.setIdCliente(
                        rs.getInt("id_cliente"));

                cliente.setNombres(
                        rs.getString("nombres"));

                cliente.setApellidos(
                        rs.getString("apellidos"));

                cliente.setEmail(
                        rs.getString("email"));

                cliente.setTelefono(
                        rs.getString("telefono"));

                cliente.setDireccion(
                        rs.getString("direccion"));

                venta.setCliente(cliente);

                MetodoPago metodo = new MetodoPago();

                metodo.setIdPago(
                        rs.getInt("id_metodo_pago"));

                metodo.setNombre(
                        rs.getString("metodo_pago"));

                venta.setMetodoPago(metodo);

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return venta;

    }
    
    /*BUSCAR*/

    public List<Venta> buscarPedidosWeb(String texto) {

        List<Venta> lista
                = new ArrayList<>();

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_buscar_pedidos_web(?)}");

            cs.setString(
                    1,
                    texto);

            ResultSet rs
                    = cs.executeQuery();

            while (rs.next()) {

                Venta venta = new Venta();

                venta.setIdVenta(rs.getInt("id_venta"));
                venta.setFechaVenta(rs.getTimestamp("fecha_venta"));
                venta.setNumeroComprobante(rs.getString("numero_comprobante"));
                venta.setTotal(rs.getDouble("total"));
                venta.setEstado(rs.getString("estado"));
                venta.setEstadoPedido(rs.getString("estado_pedido"));

                Cliente cliente = new Cliente();

                cliente.setIdCliente(rs.getInt("id_cliente"));
                cliente.setNombres(rs.getString("nombres"));
                cliente.setApellidos(rs.getString("apellidos"));

                venta.setCliente(cliente);

                lista.add(venta);

            }

        } catch (Exception e) {

            System.out.println(
                    e.getMessage());
        }

        return lista;
    }
    
    
    //ULTIMO
    public ResumenPedidos resumenPedidos() {

    ResumenPedidos r = new ResumenPedidos();

    try {

        Connection cn =
                Conexion.getConexion();

        CallableStatement cs =
                cn.prepareCall(
                        "{CALL sp_resumen_pedidos()}");

        ResultSet rs =
                cs.executeQuery();

        if (rs.next()) {

            r.setPendientes(
                    rs.getInt("pendientes"));

            r.setConfirmados(
                    rs.getInt("confirmados"));

            r.setPreparando(
                    rs.getInt("preparando"));

            r.setEnviados(
                    rs.getInt("enviados"));

            r.setEntregados(
                    rs.getInt("entregados"));

            r.setCancelados(
                    rs.getInt("cancelados"));

            r.setTotal(
                    rs.getInt("total"));

        }

    } catch (Exception e) {

        e.printStackTrace();

    }

    return r;

}
    
    /* PARA EL CLIENTE*/
    public List<Venta> listarPedidosCliente(
        int idCliente) {

    List<Venta> lista =
            new ArrayList<>();

    try {

        Connection cn =
                Conexion.getConexion();

        CallableStatement cs =
                cn.prepareCall(
                        "{CALL sp_listar_pedidos_cliente(?)}");

        cs.setInt(
                1,
                idCliente);

        ResultSet rs =
                cs.executeQuery();

        while (rs.next()) {

            Venta venta =
                    new Venta();

            venta.setIdVenta(
                    rs.getInt("id_venta"));

            venta.setFechaVenta(
                    rs.getTimestamp("fecha_venta"));

            venta.setNumeroComprobante(
                    rs.getString("numero_comprobante"));

            venta.setTotal(
                    rs.getDouble("total"));

            venta.setEstado(
                    rs.getString("estado"));

            venta.setEstadoPedido(
                    rs.getString("estado_pedido"));

            lista.add(venta);

        }

    } catch (Exception e) {

        e.printStackTrace();

    }

    return lista;

}
    
    /*public List<DetalleVenta> listarDetallePedido(
        int idVenta) {

    List<DetalleVenta> lista =
            new ArrayList<>();

    try {

        Connection cn =
                Conexion.getConexion();

        CallableStatement cs =
                cn.prepareCall(
                        "{CALL sp_listar_detalle_pedido(?)}");

        cs.setInt(
                1,
                idVenta);

        ResultSet rs =
                cs.executeQuery();

        while (rs.next()) {

            DetalleVenta detalle =
                    new DetalleVenta();

            detalle.setIdDetalleVenta(
                    rs.getInt("id_detalle_venta"));

            detalle.setIdVariante(
                    rs.getInt("id_variante"));

            detalle.setCantidad(
                    rs.getInt("cantidad"));

            detalle.setPrecio(
                    rs.getDouble("precio"));

            detalle.setSubtotal(
                    rs.getDouble("subtotal"));

            // Producto
            detalle.setProducto(
                    rs.getString("producto"));

            // Talla
            detalle.setTalla(
                    rs.getString("talla"));

            // Color
            detalle.setColor(
                    rs.getString("color"));

            // Imagen principal
            detalle.setImagenPrincipal(
                    rs.getString("imagen_principal"));

            lista.add(
                    detalle);

        }

        rs.close();
        cs.close();
        cn.close();

    } catch (Exception e) {

        e.printStackTrace();

    }

    return lista;

}*/
    
    public List<DetalleVenta> listarDetallePedido(
        int idVenta) {

    List<DetalleVenta> lista =
            new ArrayList<>();

    try {

        Connection cn =
                Conexion.getConexion();

        CallableStatement cs =
                cn.prepareCall(
                        "{CALL sp_listar_detalle_pedido(?)}");

        cs.setInt(
                1,
                idVenta);

        ResultSet rs =
                cs.executeQuery();

        while (rs.next()) {

            DetalleVenta detalle =
                    new DetalleVenta();

            detalle.setIdDetalleVenta(
                    rs.getInt("id_detalle_venta"));

            detalle.setIdVariante(
                    rs.getInt("id_variante"));

            detalle.setCantidad(
                    rs.getInt("cantidad"));

            detalle.setPrecio(
                    rs.getDouble("precio"));

            detalle.setSubtotal(
                    rs.getDouble("subtotal"));

            detalle.setProducto(
                    rs.getString("producto"));

            detalle.setTalla(
                    rs.getString("talla"));

            detalle.setColor(
                    rs.getString("color"));

            /*detalle.setImagenPrincipal(
                    rs.getString("imagen_principal"));*/
            detalle.setImagenPrincipal(
        rs.getString("imagen_principal"));

            lista.add(
                    detalle);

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
    public Venta buscarPedidoCliente(
        int idVenta,
        int idCliente) {

    Venta venta = null;

    try {

        Connection cn =
                Conexion.getConexion();

        CallableStatement cs =
                cn.prepareCall(
                        "{CALL sp_buscar_pedido_cliente(?,?)}");

        cs.setInt(
                1,
                idVenta);

        cs.setInt(
                2,
                idCliente);

        ResultSet rs =
                cs.executeQuery();

        if (rs.next()) {

            venta = new Venta();

            venta.setIdVenta(
                    rs.getInt("id_venta"));

            venta.setFechaVenta(
                    rs.getTimestamp("fecha_venta"));

            venta.setTipoComprobante(
                    rs.getString("tipo_comprobante"));

            venta.setSerie(
                    rs.getString("serie"));

            venta.setCorrelativo(
                    rs.getString("correlativo"));

            venta.setNumeroComprobante(
                    rs.getString("numero_comprobante"));

            venta.setSubtotal(
                    rs.getDouble("subtotal"));

            venta.setIgv(
                    rs.getDouble("igv"));

            venta.setDescuento(
                    rs.getDouble("descuento"));

            venta.setTotal(
                    rs.getDouble("total"));

            venta.setEstado(
                    rs.getString("estado"));

            venta.setEstadoPedido(
                    rs.getString("estado_pedido"));

            // ======================
            // Cliente
            // ======================

            Cliente cliente =
                    new Cliente();

            cliente.setIdCliente(
                    rs.getInt("id_cliente"));

            cliente.setNombres(
                    rs.getString("nombres"));

            cliente.setApellidos(
                    rs.getString("apellidos"));

            cliente.setEmail(
                    rs.getString("email"));

            cliente.setTelefono(
                    rs.getString("telefono"));

            cliente.setDireccion(
                    rs.getString("direccion"));

            venta.setCliente(
                    cliente);

            // ======================
            // Método de Pago
            // ======================

            MetodoPago metodo =
                    new MetodoPago();

            metodo.setIdPago(
                    rs.getInt("id_metodo_pago"));

            metodo.setNombre(
                    rs.getString("metodo_pago"));

            venta.setMetodoPago(
                    metodo);

            // ======================
            // Detalle del pedido
            // ======================

            venta.setDetalles(
                    listarDetallePedido(
                            idVenta));

        }

        rs.close();
        cs.close();
        cn.close();

    } catch (Exception e) {

        e.printStackTrace();

    }

    return venta;

}

}
