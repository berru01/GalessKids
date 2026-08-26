package dao;

import interfaces.IMarcaDAO;
import java.util.ArrayList;
import java.util.List;

import config.Conexion;
import model.Marca;
import java.sql.*;

/**
 *
 * @author joebe
 */
public class MarcaDAO implements IMarcaDAO {

    @Override
    public List<Marca> listar() {
        List<Marca> lista
                = new ArrayList<>();

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_listar_marcas()}"
                    );

            ResultSet rs
                    = cs.executeQuery();

            while (rs.next()) {

                Marca c
                        = new Marca();

                c.setIdMarca(
                        rs.getInt("id_marca")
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

    @Override
    public String registrar(Marca marca) {
        String resultado = "ERROR";

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_registrar_marca(?)}"
                    );

            cs.setString(
                    1,
                    marca.getNombre()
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

    //PENDIENTES
    @Override
    /*public void actualizar(Categoria categoria) {
        
    }*/
    public Marca buscarPorId(int idMarca) {

        Marca marca = null;

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_buscar_marca(?)}"
                    );

            cs.setInt(
                    1,
                    idMarca
            );

            ResultSet rs
                    = cs.executeQuery();

            if (rs.next()) {

                marca
                        = new Marca();

                marca.setIdMarca(
                        rs.getInt("id_marca")
                );

                marca.setNombre(
                        rs.getString("nombre")
                );

                marca.setEstado(
                        rs.getBoolean("estado")
                );
            }

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }

        return marca;
    }

    @Override
    public void cambiarEstado(
            int idMarca) {

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_cambiar_estado_marca(?)}"
                    );

            cs.setInt(
                    1,
                    idMarca
            );

            cs.executeUpdate();

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }
    }

    @Override
    public void actualizar(Marca marca) {
        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_actualizar_marca(?,?)}"
                    );

            cs.setInt(
                    1,
                    marca.getIdMarca()
            );

            cs.setString(
                    2,
                    marca.getNombre()
            );

            cs.executeUpdate();

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }
    }

    /* NUEVOS*/
    public List<Marca> buscarPorNombre(
            String nombre) {

        List<Marca> lista
                = new ArrayList<>();

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_buscar_marcas_nombre(?)}"
                    );

            cs.setString(
                    1,
                    nombre
            );

            ResultSet rs
                    = cs.executeQuery();

            while (rs.next()) {

                Marca m
                        = new Marca();

                m.setIdMarca(
                        rs.getInt(
                                "id_marca"
                        )
                );

                m.setNombre(
                        rs.getString(
                                "nombre"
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

    public List<Marca> listarPaginado(
            int inicio,
            int limite) {

        List<Marca> lista
                = new ArrayList<>();

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_listar_marcas_paginado(?,?)}"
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

                Marca m
                        = new Marca();

                m.setIdMarca(
                        rs.getInt("id_marca")
                );

                m.setNombre(
                        rs.getString("nombre")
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

    public int totalMarcas() {

        int total = 0;

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_total_marcas()}"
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
