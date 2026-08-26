/*package dao;


public class DashboardDAO {
    
}*/
package dao;

import config.Conexion;
import interfaces.IDashboardDAO;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.Dashboard;
import model.PedidoReciente;
import model.ProductoStock;
import model.VentaMensual;

public class DashboardDAO
        implements IDashboardDAO {

    @Override
    public Dashboard obtenerResumen() {

        Dashboard dashboard
                = new Dashboard();

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_dashboard_resumen()}"
                    );

            ResultSet rs
                    = cs.executeQuery();

            if (rs.next()) {

                dashboard.setFacturasProcesando(
                        rs.getInt(
                                "facturas_procesando"
                        )
                );

                dashboard.setFacturasPagadas(
                        rs.getInt(
                                "facturas_pagadas"
                        )
                );

                dashboard.setPedidosPendientes(
                        rs.getInt(
                                "pedidos_pendientes"
                        )
                );

                dashboard.setPedidosCompletados(
                        rs.getInt(
                                "pedidos_completados"
                        )
                );

                dashboard.setBajoStock(
                        rs.getInt(
                                "bajo_stock"
                        )
                );

                dashboard.setStockDisponible(
                        rs.getInt(
                                "stock_disponible"
                        )
                );

                dashboard.setIngresosHoy(
                        rs.getDouble(
                                "ingresos_hoy"
                        )
                );

                dashboard.setIngresosMes(
                        rs.getDouble(
                                "ingresos_mes"
                        )
                );

            }

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );

        }

        return dashboard;

    }

    @Override
    public List<VentaMensual> listarVentasMensuales() {

        return new ArrayList<>();

    }

    @Override
    public List<PedidoReciente> listarPedidosRecientes() {

        return new ArrayList<>();

    }

    @Override
    public List<ProductoStock> listarProductosBajoStock() {

        return new ArrayList<>();

    }

}