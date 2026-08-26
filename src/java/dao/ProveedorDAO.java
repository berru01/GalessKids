package dao;

import config.Conexion;
import interfaces.IProveedorDAO;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Proveedor;

public class ProveedorDAO implements IProveedorDAO {

    @Override
    public String registrar(
            Proveedor proveedor) {

        String resultado
                = "ERROR";

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_registrar_proveedor(?,?,?,?,?)}"
                    );

            cs.setString(
                    1,
                    proveedor.getRazonSocial()
            );

            cs.setString(
                    2,
                    proveedor.getRuc()
            );

            cs.setString(
                    3,
                    proveedor.getTelefono()
            );

            cs.setString(
                    4,
                    proveedor.getDireccion()
            );

            cs.setString(
                    5,
                    proveedor.getEmail()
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
    public List<Proveedor> listar() {

        List<Proveedor> lista
                = new ArrayList<>();

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_listar_proveedores()}"
                    );

            ResultSet rs
                    = cs.executeQuery();

            while (rs.next()) {

                Proveedor proveedor
                        = new Proveedor();

                proveedor.setIdProveedor(
                        rs.getInt(
                                "id_proveedor"
                        )
                );

                proveedor.setRazonSocial(
                        rs.getString(
                                "razon_social"
                        )
                );

                proveedor.setRuc(
                        rs.getString(
                                "ruc"
                        )
                );

                proveedor.setTelefono(
                        rs.getString(
                                "telefono"
                        )
                );

                proveedor.setDireccion(
                        rs.getString(
                                "direccion"
                        )
                );

                proveedor.setEmail(
                        rs.getString(
                                "email"
                        )
                );

                proveedor.setEstado(
                        rs.getBoolean(
                                "estado"
                        )
                );

                lista.add(
                        proveedor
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
    public List<Proveedor> buscar(
            String busqueda) {

        List<Proveedor> lista
                = new ArrayList<>();

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_buscar_proveedor(?)}"
                    );

            cs.setString(
                    1,
                    busqueda
            );

            ResultSet rs
                    = cs.executeQuery();

            while (rs.next()) {

                Proveedor proveedor
                        = new Proveedor();

                proveedor.setIdProveedor(
                        rs.getInt(
                                "id_proveedor"
                        )
                );

                proveedor.setRazonSocial(
                        rs.getString(
                                "razon_social"
                        )
                );

                proveedor.setRuc(
                        rs.getString(
                                "ruc"
                        )
                );

                proveedor.setTelefono(
                        rs.getString(
                                "telefono"
                        )
                );

                proveedor.setDireccion(
                        rs.getString(
                                "direccion"
                        )
                );

                proveedor.setEmail(
                        rs.getString(
                                "email"
                        )
                );

                proveedor.setEstado(
                        rs.getBoolean(
                                "estado"
                        )
                );

                lista.add(
                        proveedor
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
    public Proveedor buscarPorId(
            int idProveedor) {

        Proveedor proveedor
                = null;

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_buscar_proveedor_id(?)}"
                    );

            cs.setInt(
                    1,
                    idProveedor
            );

            ResultSet rs
                    = cs.executeQuery();

            if (rs.next()) {

                proveedor
                        = new Proveedor();

                proveedor.setIdProveedor(
                        rs.getInt(
                                "id_proveedor"
                        )
                );

                proveedor.setRazonSocial(
                        rs.getString(
                                "razon_social"
                        )
                );

                proveedor.setRuc(
                        rs.getString(
                                "ruc"
                        )
                );

                proveedor.setTelefono(
                        rs.getString(
                                "telefono"
                        )
                );

                proveedor.setDireccion(
                        rs.getString(
                                "direccion"
                        )
                );

                proveedor.setEmail(
                        rs.getString(
                                "email"
                        )
                );

                proveedor.setEstado(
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

        return proveedor;
    }

    @Override
    public String actualizar(
            Proveedor proveedor) {

        String resultado
                = "OK";

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_actualizar_proveedor(?,?,?,?,?,?)}"
                    );

            cs.setInt(
                    1,
                    proveedor.getIdProveedor()
            );

            cs.setString(
                    2,
                    proveedor.getRazonSocial()
            );

            cs.setString(
                    3,
                    proveedor.getRuc()
            );

            cs.setString(
                    4,
                    proveedor.getTelefono()
            );

            cs.setString(
                    5,
                    proveedor.getDireccion()
            );

            cs.setString(
                    6,
                    proveedor.getEmail()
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
            int idProveedor) {

        String resultado
                = "OK";

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_cambiar_estado_proveedor(?)}"
                    );

            cs.setInt(
                    1,
                    idProveedor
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
    public List<Proveedor> listarPaginado(
            int inicio,
            int limite) {

        List<Proveedor> lista
                = new ArrayList<>();

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_listar_proveedores_paginado(?,?)}"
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

                Proveedor proveedor
                        = new Proveedor();

                proveedor.setIdProveedor(
                        rs.getInt(
                                "id_proveedor"
                        )
                );

                proveedor.setRazonSocial(
                        rs.getString(
                                "razon_social"
                        )
                );

                proveedor.setRuc(
                        rs.getString(
                                "ruc"
                        )
                );

                proveedor.setTelefono(
                        rs.getString(
                                "telefono"
                        )
                );

                proveedor.setDireccion(
                        rs.getString(
                                "direccion"
                        )
                );

                proveedor.setEmail(
                        rs.getString(
                                "email"
                        )
                );

                proveedor.setEstado(
                        rs.getBoolean(
                                "estado"
                        )
                );

                lista.add(
                        proveedor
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
    public int contarProveedores() {

        int total = 0;

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_contar_proveedores()}"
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
