package dao;

import config.Conexion;
import interfaces.IRolDAO;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import model.Rol;

public class RolDAO
        implements IRolDAO {

    @Override
    public String registrar(
            Rol rol) {

        String resultado = "ERROR";

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_registrar_rol(?,?)}"
                    );

            cs.setString(
                    1,
                    rol.getNombre()
            );

            cs.setString(
                    2,
                    rol.getDescripcion()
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

    @Override
    public List<Rol> listar() {

        List<Rol> lista
                = new ArrayList<>();

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_listar_roles()}"
                    );

            ResultSet rs
                    = cs.executeQuery();

            while (rs.next()) {

                Rol rol
                        = new Rol();

                rol.setIdRol(
                        rs.getInt(
                                "id_rol"
                        )
                );

                rol.setNombre(
                        rs.getString(
                                "nombre"
                        )
                );

                rol.setDescripcion(
                        rs.getString(
                                "descripcion"
                        )
                );

                rol.setEstado(
                        rs.getBoolean(
                                "estado"
                        )
                );

                lista.add(
                        rol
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
    public List<Rol> buscar(
            String busqueda) {

        List<Rol> lista
                = new ArrayList<>();

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_buscar_rol(?)}"
                    );

            cs.setString(
                    1,
                    busqueda
            );

            ResultSet rs
                    = cs.executeQuery();

            while (rs.next()) {

                Rol rol
                        = new Rol();

                rol.setIdRol(
                        rs.getInt(
                                "id_rol"
                        )
                );

                rol.setNombre(
                        rs.getString(
                                "nombre"
                        )
                );

                rol.setDescripcion(
                        rs.getString(
                                "descripcion"
                        )
                );

                rol.setEstado(
                        rs.getBoolean(
                                "estado"
                        )
                );

                lista.add(
                        rol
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
    public Rol buscarPorId(
            int idRol) {

        Rol rol = null;

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_buscar_rol_id(?)}"
                    );

            cs.setInt(
                    1,
                    idRol
            );

            ResultSet rs
                    = cs.executeQuery();

            if (rs.next()) {

                rol
                        = new Rol();

                rol.setIdRol(
                        rs.getInt(
                                "id_rol"
                        )
                );

                rol.setNombre(
                        rs.getString(
                                "nombre"
                        )
                );

                rol.setDescripcion(
                        rs.getString(
                                "descripcion"
                        )
                );

                rol.setEstado(
                        rs.getBoolean(
                                "estado"
                        )
                );
            }

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }

        return rol;
    }

    @Override
    public String actualizar(
            Rol rol) {

        String resultado = "OK";

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_actualizar_rol(?,?,?)}"
                    );

            cs.setInt(
                    1,
                    rol.getIdRol()
            );

            cs.setString(
                    2,
                    rol.getNombre()
            );

            cs.setString(
                    3,
                    rol.getDescripcion()
            );

            cs.executeUpdate();

        } catch (Exception e) {

            resultado = "ERROR";

            System.out.println(
                    e.getMessage()
            );
        }

        return resultado;
    }

    @Override
    public String cambiarEstado(
            int idRol) {

        String resultado = "OK";

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_cambiar_estado_rol(?)}"
                    );

            cs.setInt(
                    1,
                    idRol
            );

            cs.executeUpdate();

        } catch (Exception e) {

            resultado = "ERROR";

            System.out.println(
                    e.getMessage()
            );
        }

        return resultado;
    }

    @Override
    public List<Rol> listarPaginado(
            int inicio,
            int limite) {

        List<Rol> lista
                = new ArrayList<>();

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_listar_roles_paginado(?,?)}"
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

                Rol rol
                        = new Rol();

                rol.setIdRol(
                        rs.getInt(
                                "id_rol"
                        )
                );

                rol.setNombre(
                        rs.getString(
                                "nombre"
                        )
                );

                rol.setDescripcion(
                        rs.getString(
                                "descripcion"
                        )
                );

                rol.setEstado(
                        rs.getBoolean(
                                "estado"
                        )
                );

                lista.add(
                        rol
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
    public int contarRoles() {

        int total = 0;

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_contar_roles()}"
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
