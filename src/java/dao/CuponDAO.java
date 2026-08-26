package dao;

import interfaces.ICuponDAO;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.List;
import model.Cupon;
import java.sql.*;
import config.Conexion;
import java.util.ArrayList;

public class CuponDAO implements ICuponDAO {

    @Override
    public String registrar(Cupon cupon) {

        String resultado = "ERROR";

        try {

            Connection cn =
                    Conexion.getConexion();

            CallableStatement cs =
                    cn.prepareCall(
                            "{CALL sp_registrar_cupon(?,?,?,?,?,?,?,?)}"
                    );

            cs.setString(
                    1,
                    cupon.getCodigo()
            );

            cs.setString(
                    2,
                    cupon.getDescripcion()
            );

            cs.setString(
                    3,
                    cupon.getTipoDescuento()
            );

            cs.setDouble(
                    4,
                    cupon.getValorDescuento()
            );

            cs.setDate(5, (Date) cupon.getFechaInicio());

            cs.setDate(6, (Date) cupon.getFechaFin());

            cs.setInt(
                    7,
                    cupon.getCantidadUsos()
            );

            cs.setBoolean(
                    8,
                    cupon.isActivo()
            );

            ResultSet rs =
                    cs.executeQuery();

            if (rs.next()) {

                resultado =
                        rs.getString(
                                "resultado"
                        );
            }

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }

        return resultado;
    }

    @Override
public List<Cupon> listar() {

    List<Cupon> lista =
            new ArrayList<>();

    try {

        Connection cn =
                Conexion.getConexion();

        CallableStatement cs =
                cn.prepareCall(
                        "{CALL sp_listar_cupones()}"
                );

        ResultSet rs =
                cs.executeQuery();

        while (rs.next()) {

            Cupon cupon =
                    new Cupon();

            cupon.setIdCupon(
                    rs.getInt(
                            "id_cupon"
                    )
            );

            cupon.setCodigo(
                    rs.getString(
                            "codigo"
                    )
            );

            cupon.setDescripcion(
                    rs.getString(
                            "descripcion"
                    )
            );

            cupon.setTipoDescuento(
                    rs.getString(
                            "tipo_descuento"
                    )
            );

            cupon.setValorDescuento(
                    rs.getDouble(
                            "valor_descuento"
                    )
            );

            cupon.setFechaInicio(
                    rs.getDate(
                            "fecha_inicio"
                    )
            );

            cupon.setFechaFin(
                    rs.getDate(
                            "fecha_fin"
                    )
            );

            cupon.setCantidadUsos(
                    rs.getInt(
                            "cantidad_usos"
                    )
            );

            cupon.setUsosRealizados(
                    rs.getInt(
                            "usos_realizados"
                    )
            );

            cupon.setActivo(
                    rs.getBoolean(
                            "activo"
                    )
            );

            lista.add(cupon);
        }

    } catch (Exception e) {

        System.out.println(
                e.getMessage()
        );
    }

    return lista;
}

    @Override
public Cupon buscarPorId(int idCupon) {

    Cupon cupon = null;

    try {

        Connection cn =
                Conexion.getConexion();

        CallableStatement cs =
                cn.prepareCall(
                        "{CALL sp_buscar_cupon_id(?)}"
                );

        cs.setInt(
                1,
                idCupon
        );

        ResultSet rs =
                cs.executeQuery();

        if (rs.next()) {

            cupon = new Cupon();

            cupon.setIdCupon(
                    rs.getInt(
                            "id_cupon"
                    )
            );

            cupon.setCodigo(
                    rs.getString(
                            "codigo"
                    )
            );

            cupon.setDescripcion(
                    rs.getString(
                            "descripcion"
                    )
            );

            cupon.setTipoDescuento(
                    rs.getString(
                            "tipo_descuento"
                    )
            );

            cupon.setValorDescuento(
                    rs.getDouble(
                            "valor_descuento"
                    )
            );

            cupon.setFechaInicio(
                    rs.getDate(
                            "fecha_inicio"
                    )
            );

            cupon.setFechaFin(
                    rs.getDate(
                            "fecha_fin"
                    )
            );

            cupon.setCantidadUsos(
                    rs.getInt(
                            "cantidad_usos"
                    )
            );

            cupon.setUsosRealizados(
                    rs.getInt(
                            "usos_realizados"
                    )
            );

            cupon.setActivo(
                    rs.getBoolean(
                            "activo"
                    )
            );
        }

    } catch (Exception e) {

        System.out.println(
                e.getMessage()
        );
    }

    return cupon;
}

   @Override
public Cupon buscarPorCodigo(String codigo) {

    Cupon cupon = null;

    try {

        Connection cn =
                Conexion.getConexion();

        CallableStatement cs =
                cn.prepareCall(
                        "{CALL sp_buscar_cupon_codigo(?)}"
                );

        cs.setString(
                1,
                codigo
        );

        ResultSet rs =
                cs.executeQuery();

        if (rs.next()) {

            cupon = new Cupon();

            cupon.setIdCupon(
                    rs.getInt("id_cupon")
            );

            cupon.setCodigo(
                    rs.getString("codigo")
            );

            cupon.setDescripcion(
                    rs.getString("descripcion")
            );

            cupon.setTipoDescuento(
                    rs.getString("tipo_descuento")
            );

            cupon.setValorDescuento(
                    rs.getDouble("valor_descuento")
            );

            cupon.setFechaInicio(
                    rs.getDate("fecha_inicio")
            );

            cupon.setFechaFin(
                    rs.getDate("fecha_fin")
            );

            cupon.setCantidadUsos(
                    rs.getInt("cantidad_usos")
            );

            cupon.setUsosRealizados(
                    rs.getInt("usos_realizados")
            );

            cupon.setActivo(
                    rs.getBoolean("activo")
            );
        }

    } catch (Exception e) {

        System.out.println(
                e.getMessage()
        );
    }

    return cupon;
}

    @Override
public String actualizar(Cupon cupon) {

    String resultado = "ERROR";

    try {

        Connection cn =
                Conexion.getConexion();

        CallableStatement cs =
                cn.prepareCall(
                        "{CALL sp_actualizar_cupon(?,?,?,?,?,?,?,?,?)}"
                );

        cs.setInt(
                1,
                cupon.getIdCupon()
        );

        cs.setString(
                2,
                cupon.getCodigo()
        );

        cs.setString(
                3,
                cupon.getDescripcion()
        );

        cs.setString(
                4,
                cupon.getTipoDescuento()
        );

        cs.setDouble(
                5,
                cupon.getValorDescuento()
        );

        cs.setDate(6, (Date) cupon.getFechaInicio());

        cs.setDate(7, (Date) cupon.getFechaFin());

        cs.setInt(
                8,
                cupon.getCantidadUsos()
        );

        cs.setBoolean(
                9,
                cupon.isActivo()
        );

        ResultSet rs =
                cs.executeQuery();

        if (rs.next()) {

            resultado =
                    rs.getString(
                            "resultado"
                    );
        }

    } catch (Exception e) {

        System.out.println(
                e.getMessage()
        );
    }

    return resultado;
}
    @Override
public String eliminar(int idCupon) {

    String resultado = "ERROR";

    try {

        Connection cn =
                Conexion.getConexion();

        CallableStatement cs =
                cn.prepareCall(
                        "{CALL sp_eliminar_cupon(?)}"
                );

        cs.setInt(
                1,
                idCupon
        );

        ResultSet rs =
                cs.executeQuery();

        if (rs.next()) {

            resultado =
                    rs.getString(
                            "resultado"
                    );
        }

    } catch (Exception e) {

        System.out.println(
                e.getMessage()
        );
    }

    return resultado;
}

    @Override
public String registrarUso(int idCupon) {

    String resultado = "ERROR";

    try {

        Connection cn =
                Conexion.getConexion();

        CallableStatement cs =
                cn.prepareCall(
                        "{CALL sp_registrar_uso_cupon(?)}"
                );

        cs.setInt(
                1,
                idCupon
        );

        ResultSet rs =
                cs.executeQuery();

        if (rs.next()) {

            resultado =
                    rs.getString(
                            "resultado"
                    );
        }

    } catch (Exception e) {

        System.out.println(
                e.getMessage()
        );
    }

    return resultado;
}

@Override
public String cambiarEstado(
        int idCupon
) {

    String resultado = "ERROR";

    try {

        Connection cn =
                Conexion.getConexion();

        CallableStatement cs =
                cn.prepareCall(
                        "{CALL sp_cambiar_estado_cupon(?)}"
                );

        cs.setInt(
                1,
                idCupon
        );

        ResultSet rs =
                cs.executeQuery();

        if (rs.next()) {

            resultado =
                    rs.getString(
                            "resultado"
                    );
        }

    } catch (Exception e) {

        System.out.println(
                e.getMessage()
        );
    }

    return resultado;
}

   @Override
public List<Cupon> listarPaginado(
        int inicio,
        int registrosPorPagina) {

    List<Cupon> lista =
            new ArrayList<>();

    try {

        Connection cn =
                Conexion.getConexion();

        CallableStatement cs =
                cn.prepareCall(
                        "{CALL sp_listar_cupones_paginado(?,?)}"
                );

        cs.setInt(
                1,
                inicio
        );

        cs.setInt(
                2,
                registrosPorPagina
        );

        ResultSet rs =
                cs.executeQuery();

        while (rs.next()) {

            Cupon cupon =
                    new Cupon();

            cupon.setIdCupon(
                    rs.getInt("id_cupon")
            );

            cupon.setCodigo(
                    rs.getString("codigo")
            );

            cupon.setDescripcion(
                    rs.getString("descripcion")
            );

            cupon.setTipoDescuento(
                    rs.getString("tipo_descuento")
            );

            cupon.setValorDescuento(
                    rs.getDouble("valor_descuento")
            );

            cupon.setFechaInicio(
                    rs.getDate("fecha_inicio")
            );

            cupon.setFechaFin(
                    rs.getDate("fecha_fin")
            );

            cupon.setCantidadUsos(
                    rs.getInt("cantidad_usos")
            );

            cupon.setUsosRealizados(
                    rs.getInt("usos_realizados")
            );

            cupon.setActivo(
                    rs.getBoolean("activo")
            );

            lista.add(cupon);
        }

    } catch (Exception e) {

        System.out.println(
                e.getMessage()
        );
    }

    return lista;
}

   @Override
public int totalCupones() {

    int total = 0;

    try {

        Connection cn =
                Conexion.getConexion();

        CallableStatement cs =
                cn.prepareCall(
                        "{CALL sp_total_cupones()}"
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
public List<Cupon> buscarPorCodigoParcial(
        String codigo) {

    List<Cupon> lista =
            new ArrayList<>();

    try {

        Connection cn =
                Conexion.getConexion();

        CallableStatement cs =
                cn.prepareCall(
                        "{CALL sp_buscar_cupon(?)}"
                );

        cs.setString(
                1,
                codigo
        );

        ResultSet rs =
                cs.executeQuery();

        while (rs.next()) {

            Cupon cupon =
                    new Cupon();

            cupon.setIdCupon(
                    rs.getInt("id_cupon")
            );

            cupon.setCodigo(
                    rs.getString("codigo")
            );

            cupon.setDescripcion(
                    rs.getString("descripcion")
            );

            cupon.setTipoDescuento(
                    rs.getString("tipo_descuento")
            );

            cupon.setValorDescuento(
                    rs.getDouble("valor_descuento")
            );

            cupon.setFechaInicio(
                    rs.getDate("fecha_inicio")
            );

            cupon.setFechaFin(
                    rs.getDate("fecha_fin")
            );

            cupon.setCantidadUsos(
                    rs.getInt("cantidad_usos")
            );

            cupon.setUsosRealizados(
                    rs.getInt("usos_realizados")
            );

            cupon.setActivo(
                    rs.getBoolean("activo")
            );

            lista.add(cupon);
        }

    } catch (Exception e) {

        System.out.println(
                e.getMessage()
        );
    }

    return lista;
}


//
@Override
public List<Cupon> listarActivos() {

    List<Cupon> lista = new ArrayList<>();

    try {

        Connection cn =
                Conexion.getConexion();

        CallableStatement cs =
                cn.prepareCall(
                        "{CALL sp_listar_cupones_activos()}"
                );

        ResultSet rs =
                cs.executeQuery();

        while (rs.next()) {

            Cupon cupon = new Cupon();

            cupon.setIdCupon(
                    rs.getInt("id_cupon"));

            cupon.setCodigo(
                    rs.getString("codigo"));

            cupon.setDescripcion(
                    rs.getString("descripcion"));

            cupon.setTipoDescuento(
                    rs.getString("tipo_descuento"));

            /*cupon.setValorDescuento(
                    rs.getBigDecimal("valor_descuento"));*/

            lista.add(cupon);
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
/*public void registrarUso(int idCupon) {

    try {

        Connection cn =
                Conexion.getConexion();

        CallableStatement cs =
                cn.prepareCall(
                        "{CALL sp_registrar_uso_cupon(?)}");

        cs.setInt(
                1,
                idCupon);

        cs.executeUpdate();

    } catch (Exception e) {

        System.out.println(
                e.getMessage());

    }

}*/

}