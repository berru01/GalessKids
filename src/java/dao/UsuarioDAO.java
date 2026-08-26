package dao;

import config.Conexion;
import interfaces.IUsuarioDAO;
import model.Rol;
import model.Usuario;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UsuarioDAO implements IUsuarioDAO {

    @Override
    public Usuario validarLogin(
            String username,
            String password) {

        Usuario usuario = null;

        String sql
                = "SELECT u.*, r.nombre AS rol_nombre, "
                + "r.descripcion AS rol_descripcion "
                + "FROM usuarios u "
                + "INNER JOIN roles r "
                + "ON u.id_rol = r.id_rol "
                + "WHERE u.username=? "
                + "AND u.password=? "
                + "AND u.estado=1";

        try {

            Connection cn
                    = Conexion.getConexion();

            PreparedStatement ps
                    = cn.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs
                    = ps.executeQuery();

            if (rs.next()) {

                Rol rol = new Rol();

                rol.setIdRol(
                        rs.getInt("id_rol")
                );

                rol.setNombre(
                        rs.getString("rol_nombre")
                );

                rol.setDescripcion(
                        rs.getString(
                                "rol_descripcion")
                );

                usuario = new Usuario();

                usuario.setIdUsuario(
                        rs.getInt("id_usuario")
                );

                usuario.setRol(rol);

                usuario.setNombres(
                        rs.getString("nombres")
                );

                usuario.setApellidos(
                        rs.getString("apellidos")
                );

                usuario.setUsername(
                        rs.getString("username")
                );

                usuario.setEmail(
                        rs.getString("email")
                );

                usuario.setTelefono(
                        rs.getString("telefono")
                );

                usuario.setEstado(
                        rs.getBoolean("estado")
                );

            }

        } catch (Exception e) {

            System.out.println(
                    "Error Login: "
                    + e.getMessage()
            );
        }

        return usuario;
    }

    @Override
    public Usuario buscarPorUsername(
            String username) {

        Usuario usuario = null;

        String sql
                = "SELECT * "
                + "FROM usuarios "
                + "WHERE username=?";

        try {

            Connection cn
                    = Conexion.getConexion();

            PreparedStatement ps
                    = cn.prepareStatement(sql);

            ps.setString(1, username);

            ResultSet rs
                    = ps.executeQuery();

            if (rs.next()) {

                usuario = new Usuario();

                usuario.setIdUsuario(
                        rs.getInt("id_usuario")
                );

                usuario.setUsername(
                        rs.getString("username")
                );

                usuario.setNombres(
                        rs.getString("nombres")
                );

                usuario.setApellidos(
                        rs.getString("apellidos")
                );

            }

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }

        return usuario;
    }

    //nuevos
    @Override
    public String registrar(
            Usuario usuario) {

        String resultado
                = "ERROR";

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_registrar_usuario(?,?,?,?,?,?,?)}"
                    );

            cs.setInt(
                    1,
                    usuario.getRol().getIdRol()
            );

            cs.setString(
                    2,
                    usuario.getNombres()
            );

            cs.setString(
                    3,
                    usuario.getApellidos()
            );

            cs.setString(
                    4,
                    usuario.getUsername()
            );

            cs.setString(
                    5,
                    usuario.getPassword()
            );

            cs.setString(
                    6,
                    usuario.getEmail()
            );

            cs.setString(
                    7,
                    usuario.getTelefono()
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
    public List<Usuario> listar() {

        List<Usuario> lista
                = new ArrayList<>();

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_listar_usuarios()}"
                    );

            ResultSet rs
                    = cs.executeQuery();

            while (rs.next()) {

                Usuario usuario
                        = new Usuario();

                usuario.setIdUsuario(
                        rs.getInt(
                                "id_usuario"
                        )
                );

                usuario.setNombres(
                        rs.getString(
                                "nombres"
                        )
                );

                usuario.setApellidos(
                        rs.getString(
                                "apellidos"
                        )
                );

                usuario.setUsername(
                        rs.getString(
                                "username"
                        )
                );

                usuario.setEmail(
                        rs.getString(
                                "email"
                        )
                );

                usuario.setTelefono(
                        rs.getString(
                                "telefono"
                        )
                );

                usuario.setEstado(
                        rs.getBoolean(
                                "estado"
                        )
                );

                Rol rol
                        = new Rol();

                rol.setIdRol(
                        rs.getInt(
                                "id_rol"
                        )
                );

                rol.setNombre(
                        rs.getString(
                                "rol"
                        )
                );

                usuario.setRol(
                        rol
                );

                lista.add(
                        usuario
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
    public Usuario buscarPorId(
            int idUsuario) {

        Usuario usuario = null;

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_buscar_usuario_id(?)}"
                    );

            cs.setInt(
                    1,
                    idUsuario
            );

            ResultSet rs
                    = cs.executeQuery();

            if (rs.next()) {

                usuario
                        = new Usuario();

                usuario.setIdUsuario(
                        rs.getInt(
                                "id_usuario"
                        )
                );

                Rol rol
                        = new Rol();

                rol.setIdRol(
                        rs.getInt(
                                "id_rol"
                        )
                );

                usuario.setRol(
                        rol
                );

                usuario.setNombres(
                        rs.getString(
                                "nombres"
                        )
                );

                usuario.setApellidos(
                        rs.getString(
                                "apellidos"
                        )
                );

                usuario.setUsername(
                        rs.getString(
                                "username"
                        )
                );

                usuario.setEmail(
                        rs.getString(
                                "email"
                        )
                );

                usuario.setTelefono(
                        rs.getString(
                                "telefono"
                        )
                );

                usuario.setEstado(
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

        return usuario;
    }

    @Override
    public String actualizar(
            Usuario usuario) {

        String resultado
                = "OK";

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_actualizar_usuario(?,?,?,?,?,?,?)}"
                    );

            cs.setInt(
                    1,
                    usuario.getIdUsuario()
            );

            cs.setInt(
                    2,
                    usuario.getRol().getIdRol()
            );

            cs.setString(
                    3,
                    usuario.getNombres()
            );

            cs.setString(
                    4,
                    usuario.getApellidos()
            );

            cs.setString(
                    5,
                    usuario.getUsername()
            );

            cs.setString(
                    6,
                    usuario.getEmail()
            );

            cs.setString(
                    7,
                    usuario.getTelefono()
            );

            cs.executeUpdate();

        } catch (Exception e) {

            resultado
                    = "ERROR";

            System.out.println(
                    e.getMessage()
            );
        }

        return resultado;
    }

    @Override
    public String cambiarEstado(
            int idUsuario) {

        String resultado
                = "OK";

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_cambiar_estado_usuario(?)}"
                    );

            cs.setInt(
                    1,
                    idUsuario
            );

            cs.executeUpdate();

        } catch (Exception e) {

            resultado
                    = "ERROR";

            System.out.println(
                    e.getMessage()
            );
        }

        return resultado;
    }

    @Override
    public int contarUsuarios() {

        int total = 0;

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_contar_usuarios()}"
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
    public List<Usuario> buscar(String busqueda) {
        List<Usuario> lista
                = new ArrayList<>();

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_buscar_usuario(?)}"
                    );

            cs.setString(
                    1,
                    busqueda
            );

            ResultSet rs
                    = cs.executeQuery();

            while (rs.next()) {

                Usuario usuario
                        = new Usuario();

                usuario.setIdUsuario(
                        rs.getInt(
                                "id_usuario"
                        )
                );

                usuario.setNombres(
                        rs.getString(
                                "nombres"
                        )
                );

                usuario.setApellidos(
                        rs.getString(
                                "apellidos"
                        )
                );

                usuario.setUsername(
                        rs.getString(
                                "username"
                        )
                );

                usuario.setEmail(
                        rs.getString(
                                "email"
                        )
                );

                usuario.setTelefono(
                        rs.getString(
                                "telefono"
                        )
                );

                usuario.setEstado(
                        rs.getBoolean(
                                "estado"
                        )
                );

                Rol rol
                        = new Rol();

                rol.setIdRol(
                        rs.getInt(
                                "id_rol"
                        )
                );

                rol.setNombre(
                        rs.getString(
                                "rol"
                        )
                );

                usuario.setRol(
                        rol
                );

                lista.add(
                        usuario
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
    public List<Usuario> listarPaginado(int inicio, int limite) {
        List<Usuario> lista
                = new ArrayList<>();

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_listar_usuarios_paginado(?,?)}"
                    );

            cs.setInt(1, inicio);
            cs.setInt(2, limite);

            ResultSet rs
                    = cs.executeQuery();

            while (rs.next()) {

                Usuario usuario
                        = new Usuario();

                usuario.setIdUsuario(
                        rs.getInt(
                                "id_usuario"
                        )
                );

                usuario.setNombres(
                        rs.getString(
                                "nombres"
                        )
                );

                usuario.setApellidos(
                        rs.getString(
                                "apellidos"
                        )
                );

                usuario.setUsername(
                        rs.getString(
                                "username"
                        )
                );

                usuario.setEmail(
                        rs.getString(
                                "email"
                        )
                );

                usuario.setTelefono(
                        rs.getString(
                                "telefono"
                        )
                );

                usuario.setEstado(
                        rs.getBoolean(
                                "estado"
                        )
                );

                Rol rol
                        = new Rol();

                rol.setIdRol(
                        rs.getInt(
                                "id_rol"
                        )
                );

                rol.setNombre(
                        rs.getString(
                                "rol"
                        )
                );

                usuario.setRol(
                        rol
                );

                lista.add(
                        usuario
                );
            }

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }

        return lista;
    }

}
