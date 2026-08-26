package dao;

import config.Conexion;
import model.Cliente;
import java.sql.*;

import interfaces.IClienteDAO;
import java.util.ArrayList;
import java.util.List;
import config.Conexion;
import model.Cliente;

public class ClienteDAO implements IClienteDAO {

    public Cliente validarCliente(
            String email,
            String password) {

        Cliente cliente = null;

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_validar_cliente(?,?)}"
                    );

            cs.setString(1, email);
            cs.setString(2, password);

            ResultSet rs
                    = cs.executeQuery();

            if (rs.next()) {

                cliente = new Cliente();

                cliente.setIdCliente(
                        rs.getInt("id_cliente")
                );

                cliente.setNombres(
                        rs.getString("nombres")
                );

                cliente.setApellidos(
                        rs.getString("apellidos")
                );

                cliente.setEmail(
                        rs.getString("email")
                );
            }

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }

        return cliente;
    }

    public String registrarCliente(
            Cliente cliente) {

        String resultado = "ERROR";

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_registrar_cliente(?,?,?,?,?,?,?)}"
                    );

            cs.setString(
                    1,
                    cliente.getNombres()
            );

            cs.setString(
                    2,
                    cliente.getApellidos()
            );

            cs.setString(
                    3,
                    cliente.getDni()
            );

            cs.setString(
                    4,
                    cliente.getEmail()
            );

            cs.setString(
                    5,
                    cliente.getPassword()
            );

            cs.setString(
                    6,
                    cliente.getTelefono()
            );

            cs.setString(
                    7,
                    cliente.getDireccion()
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

    /*nuevos*/
    @Override
    public List<Cliente> listar() {

        List<Cliente> lista
                = new ArrayList<>();

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_listar_clientes()}"
                    );

            ResultSet rs
                    = cs.executeQuery();

            while (rs.next()) {

                Cliente cliente
                        = new Cliente();

                cliente.setIdCliente(
                        rs.getInt(
                                "id_cliente"
                        )
                );

                cliente.setNombres(
                        rs.getString(
                                "nombres"
                        )
                );

                cliente.setApellidos(
                        rs.getString(
                                "apellidos"
                        )
                );

                cliente.setDni(
                        rs.getString(
                                "dni"
                        )
                );

                cliente.setEmail(
                        rs.getString(
                                "email"
                        )
                );

                cliente.setTelefono(
                        rs.getString(
                                "telefono"
                        )
                );

                cliente.setDireccion(
                        rs.getString(
                                "direccion"
                        )
                );

                cliente.setEstado(
                        rs.getBoolean(
                                "estado"
                        )
                );

                lista.add(
                        cliente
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
    public List<Cliente> buscar(
            String busqueda) {

        List<Cliente> lista
                = new ArrayList<>();

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_buscar_cliente(?)}"
                    );

            cs.setString(
                    1,
                    busqueda
            );

            ResultSet rs
                    = cs.executeQuery();

            while (rs.next()) {

                Cliente cliente
                        = new Cliente();

                cliente.setIdCliente(
                        rs.getInt(
                                "id_cliente"
                        )
                );

                cliente.setNombres(
                        rs.getString(
                                "nombres"
                        )
                );

                cliente.setApellidos(
                        rs.getString(
                                "apellidos"
                        )
                );

                cliente.setDni(
                        rs.getString(
                                "dni"
                        )
                );

                cliente.setEmail(
                        rs.getString(
                                "email"
                        )
                );

                cliente.setTelefono(
                        rs.getString(
                                "telefono"
                        )
                );

                cliente.setDireccion(
                        rs.getString(
                                "direccion"
                        )
                );

                cliente.setEstado(
                        rs.getBoolean(
                                "estado"
                        )
                );

                lista.add(
                        cliente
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
    public Cliente buscarPorId(
            int idCliente) {

        Cliente cliente
                = null;

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_buscar_cliente_id(?)}"
                    );

            cs.setInt(
                    1,
                    idCliente
            );

            ResultSet rs
                    = cs.executeQuery();

            if (rs.next()) {

                cliente
                        = new Cliente();

                cliente.setIdCliente(
                        rs.getInt(
                                "id_cliente"
                        )
                );

                cliente.setNombres(
                        rs.getString(
                                "nombres"
                        )
                );

                cliente.setApellidos(
                        rs.getString(
                                "apellidos"
                        )
                );

                cliente.setDni(
                        rs.getString(
                                "dni"
                        )
                );

                cliente.setEmail(
                        rs.getString(
                                "email"
                        )
                );

                cliente.setTelefono(
                        rs.getString(
                                "telefono"
                        )
                );

                cliente.setDireccion(
                        rs.getString(
                                "direccion"
                        )
                );
            }

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }

        return cliente;

    }
    
    /*public Cliente buscarPorId(
        int idCliente) {

    Cliente cliente = null;

    try {

        Connection cn =
                Conexion.getConexion();

        CallableStatement cs =
                cn.prepareCall(
                        "{CALL sp_buscar_cliente_id(?)}");

        cs.setInt(
                1,
                idCliente);

        ResultSet rs =
                cs.executeQuery();

        if (rs.next()) {

            cliente = new Cliente();

            cliente.setIdCliente(
                    rs.getInt("id_cliente"));

            cliente.setNombres(
                    rs.getString("nombres"));

            cliente.setApellidos(
                    rs.getString("apellidos"));

            cliente.setDni(
                    rs.getString("dni"));

            cliente.setEmail(
                    rs.getString("email"));

            cliente.setTelefono(
                    rs.getString("telefono"));

            cliente.setDireccion(
                    rs.getString("direccion"));

            cliente.setEstado(
                    rs.getBoolean("estado"));

        }

    } catch (Exception e) {

        e.printStackTrace();

    }

    return cliente;

}*/

    @Override
    public String actualizar(
            Cliente cliente) {

        String resultado
                = "ERROR";

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_actualizar_cliente(?,?,?,?,?,?,?)}"
                    );

            cs.setInt(
                    1,
                    cliente.getIdCliente()
            );

            cs.setString(
                    2,
                    cliente.getNombres()
            );

            cs.setString(
                    3,
                    cliente.getApellidos()
            );

            cs.setString(
                    4,
                    cliente.getDni()
            );

            cs.setString(
                    5,
                    cliente.getEmail()
            );

            cs.setString(
                    6,
                    cliente.getTelefono()
            );

            cs.setString(
                    7,
                    cliente.getDireccion()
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
            int idCliente) {

        String resultado
                = "ERROR";

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_cambiar_estado_cliente(?)}"
                    );

            cs.setInt(
                    1,
                    idCliente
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
    public List<Cliente> listarPaginado(
            int inicio,
            int limite) {

        List<Cliente> lista
                = new ArrayList<>();

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_listar_clientes_paginado(?,?)}"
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

                Cliente cliente
                        = new Cliente();

                cliente.setIdCliente(
                        rs.getInt(
                                "id_cliente"
                        )
                );

                cliente.setNombres(
                        rs.getString(
                                "nombres"
                        )
                );

                cliente.setApellidos(
                        rs.getString(
                                "apellidos"
                        )
                );

                cliente.setDni(
                        rs.getString(
                                "dni"
                        )
                );

                cliente.setEmail(
                        rs.getString(
                                "email"
                        )
                );

                cliente.setTelefono(
                        rs.getString(
                                "telefono"
                        )
                );

                cliente.setDireccion(
                        rs.getString(
                                "direccion"
                        )
                );

                cliente.setEstado(
                        rs.getBoolean(
                                "estado"
                        )
                );

                lista.add(
                        cliente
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
    public int contarClientes() {

        int total = 0;

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_contar_clientes()}"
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
    
    
    /* para cambiar contraseña*/
    public boolean cambiarPassword(
        int idCliente,
        String passwordActual,
        String passwordNueva) {

    boolean cambiado = false;

    try {

        Connection cn =
                Conexion.getConexion();

        CallableStatement cs =
                cn.prepareCall(
                        "{CALL sp_cambiar_password_cliente(?,?,?)}");

        cs.setInt(
                1,
                idCliente);

        cs.setString(
                2,
                passwordActual);

        cs.setString(
                3,
                passwordNueva);

        ResultSet rs =
                cs.executeQuery();

        if (rs.next()) {

            cambiado =
                    rs.getInt("filas") > 0;

        }

        rs.close();
        cs.close();
        cn.close();

    } catch (Exception e) {

        e.printStackTrace();

    }

    return cambiado;

}
    
    
    public Cliente obtenerPerfil(
        int idCliente) {

    Cliente cliente = null;

    try {

        Connection cn =
                Conexion.getConexion();

        CallableStatement cs =
                cn.prepareCall(
                        "{CALL sp_obtener_perfil_cliente(?)}");

        cs.setInt(
                1,
                idCliente);

        ResultSet rs =
                cs.executeQuery();

        if (rs.next()) {

            cliente = new Cliente();

            cliente.setIdCliente(
                    rs.getInt("id_cliente"));

            cliente.setNombres(
                    rs.getString("nombres"));

            cliente.setApellidos(
                    rs.getString("apellidos"));

            cliente.setDni(
                    rs.getString("dni"));

            cliente.setEmail(
                    rs.getString("email"));

            cliente.setTelefono(
                    rs.getString("telefono"));

            cliente.setDireccion(
                    rs.getString("direccion"));

            // Temporal para depurar

            System.out.println("===== PERFIL CLIENTE =====");
            System.out.println("ID: " + cliente.getIdCliente());
            System.out.println("DNI: " + cliente.getDni());
            System.out.println("Telefono: " + cliente.getTelefono());
            System.out.println("Direccion: " + cliente.getDireccion());
            System.out.println("==========================");

        }

    } catch (Exception e) {

        e.printStackTrace();

    }

    return cliente;

}
    
    
    
    public boolean actualizarPerfil(
        Cliente cliente) {

    try {

        Connection cn =
                Conexion.getConexion();

        CallableStatement cs =
                cn.prepareCall(
                        "{CALL sp_actualizar_perfil_cliente(?,?,?,?,?,?)}");

        cs.setInt(1, cliente.getIdCliente());
        cs.setString(2, cliente.getNombres());
        cs.setString(3, cliente.getApellidos());
        cs.setString(4, cliente.getDni());
        cs.setString(5, cliente.getTelefono());
        cs.setString(6, cliente.getDireccion());

        return cs.executeUpdate() > 0;

    } catch (Exception e) {

        e.printStackTrace();
    }

    return false;
}

}
