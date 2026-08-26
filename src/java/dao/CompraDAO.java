package dao;
import config.Conexion;
import interfaces.ICompraDAO;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Compra;
import model.DetalleCompra;



public class CompraDAO implements ICompraDAO {
    
    @Override
public String registrar(
        Compra compra) {

    String resultado = "ERROR";

    Connection cn = null;

    try {

        cn = Conexion.getConexion();

        cn.setAutoCommit(false);

        CallableStatement csCompra =
                cn.prepareCall(
                        "{CALL sp_registrar_compra(?,?,?,?,?,?,?,?)}"
                );

        csCompra.setInt(
                1,
                compra.getIdProveedor()
        );

        csCompra.setInt(
                2,
                compra.getIdUsuario()
        );

        csCompra.setString(
                3,
                compra.getTipoComprobante()
        );

        csCompra.setString(
                4,
                compra.getNumeroComprobante()
        );

        csCompra.setDate(
                5,
                new java.sql.Date(
                        compra.getFechaCompra().getTime()
                )
        );

        csCompra.setDouble(
                6,
                compra.getSubtotal()
        );

        csCompra.setDouble(
                7,
                compra.getIgv()
        );

        csCompra.setDouble(
                8,
                compra.getTotal()
        );

        ResultSet rs =
                csCompra.executeQuery();

        int idCompra = 0;

        if (rs.next()) {

            idCompra =
                    rs.getInt(
                            "id_compra"
                    );
        }

        if (idCompra == 0) {

            throw new Exception(
                    "No se pudo obtener el ID de la compra."
            );
        }

        for (DetalleCompra detalle
                : compra.getDetalles()) {

            CallableStatement csDetalle =
                    cn.prepareCall(
                            "{CALL sp_registrar_detalle_compra(?,?,?,?,?)}"
                    );

            csDetalle.setInt(
                    1,
                    idCompra
            );

            csDetalle.setInt(
                    2,
                    detalle.getIdVariante()
            );

            csDetalle.setInt(
                    3,
                    detalle.getCantidad()
            );

            csDetalle.setDouble(
                    4,
                    detalle.getPrecio()
            );

            csDetalle.setDouble(
                    5,
                    detalle.getSubtotal()
            );

            csDetalle.executeUpdate();

            CallableStatement csMovimiento =
                    cn.prepareCall(
                            "{CALL sp_registrar_movimiento(?,?,?,?)}"
                    );

            csMovimiento.setInt(
                    1,
                    detalle.getIdVariante()
            );

            csMovimiento.setString(
                    2,
                    "ENTRADA"
            );

            csMovimiento.setInt(
                    3,
                    detalle.getCantidad()
            );

            csMovimiento.setString(
                    4,
                    "Compra N° "
                    + compra.getNumeroComprobante()
            );

            csMovimiento.executeUpdate();
        }

        cn.commit();

        resultado = "OK";

    } catch (Exception e) {

        try {

            if (cn != null) {

                cn.rollback();
            }

        } catch (Exception ex) {

            System.out.println(
                    ex.getMessage()
            );
        }

        System.out.println(
                e.getMessage()
        );

    } finally {

        try {

            if (cn != null) {

                cn.setAutoCommit(true);

                cn.close();
            }

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }
    }

    return resultado;
}

    /*Connection cn;
    CallableStatement cs;
    ResultSet rs;
    
    
    @Override
public String registrar(Compra compra) {

    String respuesta = "ERROR";

    Connection cn = null;

    try {

        cn = Conexion.getConexion();

        cn.setAutoCommit(false);

        int idCompra = 0;

        cs = cn.prepareCall(
                "{CALL sp_registrar_compra(?,?,?,?,?,?,?,?)}");

        cs.setInt(1, compra.getIdProveedor());
        cs.setInt(2, compra.getIdUsuario());
        cs.setString(3, compra.getTipoComprobante());
        cs.setString(4, compra.getNumeroComprobante());

        cs.setDate(
                5,
                new java.sql.Date(
                        compra.getFechaCompra().getTime()));

        cs.setDouble(6, compra.getSubtotal());
        cs.setDouble(7, compra.getIgv());
        cs.setDouble(8, compra.getTotal());

        rs = cs.executeQuery();

        if (rs.next()) {
            idCompra = rs.getInt("id_compra");
        }

        for (DetalleCompra d : compra.getDetalles()) {

            CallableStatement csDetalle =
                    cn.prepareCall(
                            "{CALL sp_registrar_detalle_compra(?,?,?,?,?)}");

            csDetalle.setInt(1, idCompra);
            csDetalle.setInt(2, d.getIdVariante());
            csDetalle.setInt(3, d.getCantidad());
            csDetalle.setDouble(4, d.getPrecio());
            csDetalle.setDouble(5, d.getSubtotal());

            csDetalle.execute();

            CallableStatement csMovimiento =
                    cn.prepareCall(
                            "{CALL sp_registrar_movimiento(?,?,?,?)}");

            csMovimiento.setInt(
                    1,
                    d.getIdVariante());

            csMovimiento.setString(
                    2,
                    "ENTRADA");

            csMovimiento.setInt(
                    3,
                    d.getCantidad());

            csMovimiento.setString(
                    4,
                    "Compra N° "
                    + compra.getNumeroComprobante());

            csMovimiento.execute();
        }

        cn.commit();

        respuesta = "OK";

    } catch (Exception e) {

        try {

            if (cn != null) {
                cn.rollback();
            }

        } catch (Exception ex) {
        }

        respuesta = "ERROR";

    } finally {

        try {

            if (cn != null) {
                cn.setAutoCommit(true);
                cn.close();
            }

        } catch (Exception e) {
        }
    }

    return respuesta;
}*/


/*
@Override
public String anular(
        int idCompra,
        String motivo) {

    String respuesta = "ERROR";

    try {

        cn = Conexion.getConexion();

        cs = cn.prepareCall(
                "{CALL sp_anular_compra(?,?)}");

        cs.setInt(1, idCompra);
        cs.setString(2, motivo);

        respuesta =
                cs.executeUpdate() > 0
                ? "OK"
                : "ERROR";

    } catch (Exception e) {

        e.printStackTrace();

    }

    return respuesta;
}



@Override
public Compra buscarPorId(int idCompra) {

    Compra compra = null;

    try {

        cn = Conexion.getConexion();

        cs = cn.prepareCall(
                "{CALL sp_buscar_compra_id(?)}");

        cs.setInt(1, idCompra);

        rs = cs.executeQuery();

        if (rs.next()) {

            compra = new Compra();

            compra.setIdCompra(
                    rs.getInt("id_compra"));

            compra.setIdProveedor(
                    rs.getInt("id_proveedor"));

            compra.setIdUsuario(
                    rs.getInt("id_usuario"));

            compra.setTipoComprobante(
                    rs.getString("tipo_comprobante"));

            compra.setNumeroComprobante(
                    rs.getString("numero_comprobante"));

            compra.setFechaCompra(
                    rs.getDate("fecha_compra"));

            compra.setSubtotal(
                    rs.getDouble("subtotal"));

            compra.setIgv(
                    rs.getDouble("igv"));

            compra.setTotal(
                    rs.getDouble("total"));
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return compra;
}*/

/*@Override
public List<Compra> listar() {

    List<Compra> lista = new ArrayList<>();

    try {

        cn = Conexion.getConexion();

        cs = cn.prepareCall(
                "{CALL sp_listar_compras()}");

        rs = cs.executeQuery();

        while (rs.next()) {

            Compra c = new Compra();

            c.setIdCompra(
                    rs.getInt("id_compra"));

            c.setTipoComprobante(
                    rs.getString("tipo_comprobante"));

            c.setNumeroComprobante(
                    rs.getString("numero_comprobante"));

            c.setFechaCompra(
                    rs.getDate("fecha_compra"));

            c.setSubtotal(
                    rs.getDouble("subtotal"));

            c.setIgv(
                    rs.getDouble("igv"));

            c.setTotal(
                    rs.getDouble("total"));

            lista.add(c);
            
            ///
            c.setEstado(
                    rs.getBoolean("estado"));

            lista.add(c);
            
            
            c.setEstado(
                    rs.getBoolean("estado"));

            lista.add(c);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return lista;
}*/

/*@Override
public List<Compra> listar() {

    List<Compra> lista = new ArrayList<>();

    try {

        cn = Conexion.getConexion();

        cs = cn.prepareCall(
                "{CALL sp_listar_compras()}"
        );

        rs = cs.executeQuery();

        while (rs.next()) {

            Compra compra = new Compra();

            compra.setIdCompra(
                    rs.getInt("id_compra")
            );

            compra.setIdProveedor(
                    rs.getInt("id_proveedor")
            );

            compra.setIdUsuario(
                    rs.getInt("id_usuario")
            );

            compra.setTipoComprobante(
                    rs.getString("tipo_comprobante")
            );

            compra.setNumeroComprobante(
                    rs.getString("numero_comprobante")
            );

            compra.setFechaCompra(
                    rs.getDate("fecha_compra")
            );

            compra.setSubtotal(
                    rs.getDouble("subtotal")
            );

            compra.setIgv(
                    rs.getDouble("igv")
            );

            compra.setTotal(
                    rs.getDouble("total")
            );

            compra.setEstado(
                    rs.getBoolean("estado")
            );

            // PROVEEDOR

            /*Proveedor proveedor =
                    new Proveedor();

            proveedor.setIdProveedor(
                    rs.getInt("id_proveedor")
            );

            proveedor.setRazonSocial(
                    rs.getString("razon_social")
            );

            compra.setProveedor(
                    proveedor
            );*/

            // USUARIO

            /*Usuario usuario =
                    new Usuario();

            usuario.setIdUsuario(
                    rs.getInt("id_usuario")
            );

            usuario.setNombre(
                    rs.getString("nombre")
            );

            compra.setUsuario(
                    usuario
            );

            lista.add(
                    compra
            )
        }

    } catch (Exception e) {

        e.printStackTrace();
    }

    return lista;
}*/

/*
@Override
public List<Compra> buscar(String texto) {

    List<Compra> lista = new ArrayList<>();

    try {

        cn = Conexion.getConexion();

        cs = cn.prepareCall(
                "{CALL sp_buscar_compra(?)}");

        cs.setString(1, texto);

        rs = cs.executeQuery();

        while (rs.next()) {

            Compra c = new Compra();

            c.setIdCompra(
                    rs.getInt("id_compra"));

            c.setTipoComprobante(
                    rs.getString("tipo_comprobante"));

            c.setNumeroComprobante(
                    rs.getString("numero_comprobante"));

            c.setFechaCompra(
                    rs.getDate("fecha_compra"));

            c.setSubtotal(
                    rs.getDouble("subtotal"));

            c.setIgv(
                    rs.getDouble("igv"));

            c.setTotal(
                    rs.getDouble("total"));

            lista.add(c);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return lista;
}

@Override
public List<Compra> listarPaginado(
        int inicio,
        int registrosPorPagina) {

    return new ArrayList<>();
}

@Override
public int totalRegistros() {

    int total = 0;

    try {

        cn = Conexion.getConexion();

        cs = cn.prepareCall(
                "{CALL sp_total_compras()}");

        rs = cs.executeQuery();

        if (rs.next()) {
            total = rs.getInt("total");
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return total;
}*/

@Override
public Compra buscarPorId(
        int idCompra) {

    Compra compra = null;

    try {

        Connection cn =
                Conexion.getConexion();

        CallableStatement cs =
                cn.prepareCall(
                        "{CALL sp_buscar_compra_id(?)}"
                );

        cs.setInt(
                1,
                idCompra
        );

        ResultSet rs =
                cs.executeQuery();

        if (rs.next()) {

            compra =
                    new Compra();

            compra.setIdCompra(
                    rs.getInt(
                            "id_compra"
                    )
            );

            compra.setIdProveedor(
                    rs.getInt(
                            "id_proveedor"
                    )
            );

            compra.setIdUsuario(
                    rs.getInt(
                            "id_usuario"
                    )
            );

            compra.setTipoComprobante(
                    rs.getString(
                            "tipo_comprobante"
                    )
            );

            compra.setNumeroComprobante(
                    rs.getString(
                            "numero_comprobante"
                    )
            );

            compra.setFechaCompra(
                    rs.getDate(
                            "fecha_compra"
                    )
            );

            compra.setSubtotal(
                    rs.getDouble(
                            "subtotal"
                    )
            );

            compra.setIgv(
                    rs.getDouble(
                            "igv"
                    )
            );

            compra.setTotal(
                    rs.getDouble(
                            "total"
                    )
            );

            compra.setEstado(
                    rs.getBoolean(
                            "estado"
                    )
            );

            compra.setFechaAnulacion(
                    rs.getTimestamp(
                            "fecha_anulacion"
                    )
            );

            compra.setMotivoAnulacion(
                    rs.getString(
                            "motivo_anulacion"
                    )
            );
            
            List<DetalleCompra> detalles =
        new ArrayList<>();

CallableStatement csDetalle =
        cn.prepareCall(
                "{CALL sp_listar_detalle_compra(?)}");

csDetalle.setInt(
        1,
        idCompra);

ResultSet rsDetalle =
        csDetalle.executeQuery();

while (rsDetalle.next()) {

    DetalleCompra detalle =
            new DetalleCompra();

    detalle.setIdDetalleCompra(
            rsDetalle.getInt(
                    "id_detalle_compra"));

    detalle.setIdVariante(
            rsDetalle.getInt(
                    "id_variante"));

    detalle.setCantidad(
            rsDetalle.getInt(
                    "cantidad"));

    detalle.setPrecio(
            rsDetalle.getDouble(
                    "precio"));

    detalle.setSubtotal(
            rsDetalle.getDouble(
                    "subtotal"));

    detalles.add(detalle);
}

compra.setDetalles(detalles);
            
        }

    } catch (Exception e) {

        System.out.println(
                e.getMessage()
        );
    }

    return compra;
}



    

@Override
public List<Compra> listar() {

    List<Compra> lista =
            new ArrayList<>();

    try {

        Connection cn =
                Conexion.getConexion();

        CallableStatement cs =
                cn.prepareCall(
                        "{CALL sp_listar_compras()}"
                );

        ResultSet rs =
                cs.executeQuery();
        
        System.out.println("SP ejecutado");

        while (rs.next()) {

            Compra compra =
                    new Compra();
            
             System.out.println(
            "Compra encontrada: "
            + rs.getInt("id_compra")
    );

            compra.setIdCompra(
                    rs.getInt(
                            "id_compra"
                    )
            );

            compra.setIdProveedor(
                    rs.getInt(
                            "id_proveedor"
                    )
            );

            compra.setIdUsuario(
                    rs.getInt(
                            "id_usuario"
                    )
            );

            compra.setTipoComprobante(
                    rs.getString(
                            "tipo_comprobante"
                    )
            );

            compra.setNumeroComprobante(
                    rs.getString(
                            "numero_comprobante"
                    )
            );

            compra.setFechaCompra(
                    rs.getDate(
                            "fecha_compra"
                    )
            );

            compra.setSubtotal(
                    rs.getDouble(
                            "subtotal"
                    )
            );

            compra.setIgv(
                    rs.getDouble(
                            "igv"
                    )
            );

            compra.setTotal(
                    rs.getDouble(
                            "total"
                    )
            );

            compra.setEstado(
                    rs.getBoolean(
                            "estado"
                    )
            );

            lista.add(
                    compra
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
public List<Compra> buscar(
        String texto) {
    
    

    List<Compra> lista =
            new ArrayList<>();

    try {

        Connection cn =
                Conexion.getConexion();

        CallableStatement cs =
                cn.prepareCall(
                        "{CALL sp_buscar_compra(?)}"
                );

        cs.setString(
                1,
                texto
        );

        ResultSet rs =
                cs.executeQuery();

        while (rs.next()) {

            Compra compra =
                    new Compra();

            compra.setIdCompra(
                    rs.getInt(
                            "id_compra"
                    )
            );

            compra.setIdProveedor(
                    rs.getInt(
                            "id_proveedor"
                    )
            );

            compra.setIdUsuario(
                    rs.getInt(
                            "id_usuario"
                    )
            );

            compra.setTipoComprobante(
                    rs.getString(
                            "tipo_comprobante"
                    )
            );

            compra.setNumeroComprobante(
                    rs.getString(
                            "numero_comprobante"
                    )
            );

            compra.setFechaCompra(
                    rs.getDate(
                            "fecha_compra"
                    )
            );

            compra.setSubtotal(
                    rs.getDouble(
                            "subtotal"
                    )
            );

            compra.setIgv(
                    rs.getDouble(
                            "igv"
                    )
            );

            compra.setTotal(
                    rs.getDouble(
                            "total"
                    )
            );

            compra.setEstado(
                    rs.getBoolean(
                            "estado"
                    )
            );

            lista.add(
                    compra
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
public List<Compra> listarPaginado(
        int inicio,
        int limite) {

    List<Compra> lista =
            new ArrayList<>();

    try {

        Connection cn =
                Conexion.getConexion();

        CallableStatement cs =
                cn.prepareCall(
                        "{CALL sp_listar_compras_paginado(?,?)}"
                );

        cs.setInt(
                1,
                inicio
        );

        cs.setInt(
                2,
                limite
        );

        ResultSet rs =
                cs.executeQuery();

        while (rs.next()) {

            Compra compra =
                    new Compra();

            compra.setIdCompra(
                    rs.getInt(
                            "id_compra"
                    )
            );

            compra.setIdProveedor(
                    rs.getInt(
                            "id_proveedor"
                    )
            );

            compra.setIdUsuario(
                    rs.getInt(
                            "id_usuario"
                    )
            );

            compra.setTipoComprobante(
                    rs.getString(
                            "tipo_comprobante"
                    )
            );

            compra.setNumeroComprobante(
                    rs.getString(
                            "numero_comprobante"
                    )
            );

            compra.setFechaCompra(
                    rs.getDate(
                            "fecha_compra"
                    )
            );

            compra.setSubtotal(
                    rs.getDouble(
                            "subtotal"
                    )
            );

            compra.setIgv(
                    rs.getDouble(
                            "igv"
                    )
            );

            compra.setTotal(
                    rs.getDouble(
                            "total"
                    )
            );

            compra.setEstado(
                    rs.getBoolean(
                            "estado"
                    )
            );

            lista.add(
                    compra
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
public int totalRegistros() {

    int total = 0;

    try {

        Connection cn =
                Conexion.getConexion();

        CallableStatement cs =
                cn.prepareCall(
                        "{CALL sp_total_compras()}"
                );

        ResultSet rs =
                cs.executeQuery();

        if (rs.next()) {

            total =
                    rs.getInt(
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
public String anular(
        int idCompra,
        String motivo) {

    String resultado =
            "ERROR";

    try {

        Connection cn =
                Conexion.getConexion();

        CallableStatement cs =
                cn.prepareCall(
                        "{CALL sp_anular_compra(?,?)}"
                );

        cs.setInt(
                1,
                idCompra
        );

        cs.setString(
                2,
                motivo
        );

        cs.executeUpdate();

        resultado =
                "OK";

    } catch (Exception e) {

        System.out.println(
                e.getMessage()
        );
    }

    return resultado;
}

}
