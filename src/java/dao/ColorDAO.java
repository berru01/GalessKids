package dao;

import interfaces.IColorDAO;
import java.util.ArrayList;
import java.util.List;

import config.Conexion;
import model.Color;
import java.sql.*;

public class ColorDAO implements IColorDAO {

    /* Listar Talla*/
    @Override
    public List<Color> listar() {
        List<Color> lista
                = new ArrayList<>();

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_listar_colores()}"
                    );

            ResultSet rs
                    = cs.executeQuery();

            while (rs.next()) {

                Color c
                        = new Color();

                c.setIdColor(
                        rs.getInt("id_color")
                );

                c.setNombre(
                        rs.getString("nombre")
                );

                c.setEstado(
                        rs.getBoolean("estado")
                );

                lista.add(c);
            }

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }

        return lista;
    }

    /* Registrar Talla*/
    @Override
    public String registrar(Color color) {
        String resultado = "ERROR";

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_registrar_color(?)}"
                    );

            cs.setString(
                    1,
                    color.getNombre()
            );

            ResultSet rs
                    = cs.executeQuery();

            if (rs.next()) {

                resultado
                        = rs.getString(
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

    /* Buscar Talla*/
    @Override
    public Color buscarPorId(int idColor) {

        Color color = null;

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_buscar_color(?)}"
                    );

            cs.setInt(
                    1,
                    idColor
            );

            ResultSet rs
                    = cs.executeQuery();

            if (rs.next()) {

                color
                        = new Color();

                color.setIdColor(
                        rs.getInt("id_color")
                );

                color.setNombre(
                        rs.getString("nombre")
                );

                color.setEstado(
                        rs.getBoolean("estado")
                );
            }

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }

        return color;
    }

    /* Actualizar Talla*/
    @Override
    public void actualizar(Color color) {
        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_actualizar_color(?,?)}"
                    );

            cs.setInt(
                    1,
                    color.getIdColor()
            );

            cs.setString(
                    2,
                    color.getNombre()
            );

            cs.executeUpdate();

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }
    }

    @Override
    public void cambiarEstado(
            int idColor) {

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_cambiar_estado_color(?)}"
                    );

            cs.setInt(
                    1,
                    idColor
            );

            cs.executeUpdate();

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }
    }

    /*Nuevos*/
    public List<Color> buscarPorNombre(
            String nombre) {

        List<Color> lista
                = new ArrayList<>();

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_buscar_colores_nombre(?)}"
                    );

            cs.setString(
                    1,
                    nombre
            );

            ResultSet rs
                    = cs.executeQuery();

            while (rs.next()) {

                Color c
                        = new Color();

                c.setIdColor(
                        rs.getInt(
                                "id_color"
                        )
                );

                c.setNombre(
                        rs.getString(
                                "nombre"
                        )
                );

                c.setEstado(
                        rs.getBoolean(
                                "estado"
                        )
                );

                lista.add(c);
            }

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }

        return lista;
    }

    public List<Color> listarPaginado(
            int inicio,
            int limite) {

        List<Color> lista
                = new ArrayList<>();

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_listar_colores_paginado(?,?)}"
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

                Color c
                        = new Color();

                c.setIdColor(
                        rs.getInt("id_color")
                );

                c.setNombre(
                        rs.getString("nombre")
                );

                c.setEstado(
                        rs.getBoolean("estado")
                );

                lista.add(c);
            }

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }

        return lista;
    }

    public int totalColores() {

        int total = 0;

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_total_colores()}"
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
    //
    @Override
public List<Color> listarPorProducto(int idProducto) {

    List<Color> lista = new ArrayList<>();

    try {

        Connection cn = Conexion.getConexion();

        CallableStatement cs = cn.prepareCall(
                "{CALL sp_listar_colores_producto(?)}"
        );

        cs.setInt(1, idProducto);

        ResultSet rs = cs.executeQuery();

        while (rs.next()) {

            Color color = new Color();

            color.setIdColor(
                    rs.getInt("id_color")
            );

            color.setNombre(
                    rs.getString("nombre")
            );

            lista.add(color);

        }

        rs.close();
        cs.close();
        cn.close();

    } catch (Exception e) {

        e.printStackTrace();

    }

    return lista;

}

}
