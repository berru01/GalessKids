package dao;

import interfaces.IMetodoPagoDAO;
import java.util.ArrayList;
import java.util.List;

import config.Conexion;
import model.MetodoPago;
import java.sql.*;

public class MetodoPagoDAO implements IMetodoPagoDAO{
    
    
    @Override
    public List<MetodoPago> listar() {
        List<MetodoPago> lista
                = new ArrayList<>();

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_listar_pagos()}"
                    );

            ResultSet rs
                    = cs.executeQuery();

            while (rs.next()) {

                MetodoPago c
                        = new MetodoPago();

                c.setIdPago(
                        rs.getInt("id_metodo_pago")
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
    public String registrar(MetodoPago metodopago) {
        String resultado = "ERROR";

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_registrar_pago(?)}"
                    );

            cs.setString(
                    1,
                    metodopago.getNombre()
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

  
    @Override
    public MetodoPago buscarPorId(int idPago) {

        MetodoPago metodopago = null;

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_buscar_pago(?)}"
                    );

            cs.setInt(
                    1,
                    idPago
            );

            ResultSet rs
                    = cs.executeQuery();

            if (rs.next()) {

                metodopago
                        = new MetodoPago();

                metodopago.setIdPago(
                        rs.getInt("id_metodo_pago")
                );

                metodopago.setNombre(
                        rs.getString("nombre")
                );

                metodopago.setEstado(
                        rs.getBoolean("estado")
                );
            }

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }

        return metodopago;
    }

    @Override
    public void cambiarEstado(
            int idPago) {

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_cambiar_estado_pago(?)}"
                    );

            cs.setInt(
                    1,
                    idPago
            );

            cs.executeUpdate();

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }
    }

    @Override
    public void actualizar(MetodoPago metodopago) {
        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_actualizar_pago(?,?)}"
                    );

            cs.setInt(
                    1,
                    metodopago.getIdPago()
            );

            cs.setString(
                    2,
                    metodopago.getNombre()
            );

            cs.executeUpdate();

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }
    }

 
    public List<MetodoPago> buscarPorNombre(
            String nombre) {

        List<MetodoPago> lista
                = new ArrayList<>();

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_buscar_pagos_nombre(?)}"
                    );

            cs.setString(
                    1,
                    nombre
            );

            ResultSet rs
                    = cs.executeQuery();

            while (rs.next()) {

                MetodoPago m
                        = new MetodoPago();

                m.setIdPago(
                        rs.getInt(
                                "id_metodo_pago"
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

    public List<MetodoPago> listarPaginado(
            int inicio,
            int limite) {

        List<MetodoPago> lista
                = new ArrayList<>();

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_listar_pagos_paginado(?,?)}"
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

                MetodoPago m
                        = new MetodoPago();

                m.setIdPago(
                        rs.getInt("id_metodo_pago")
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
                            "{CALL sp_total_pagos()}"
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
