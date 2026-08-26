/*package model;

public class Dashboard {

    private int facturasProcesando;
    private int facturasPagadas;

    private int pedidosPendientes;
    private int pedidosCompletados;

    private int bajoStock;
    private int stockDisponible;

    private double ingresosHoy;
    private double ingresosMes;
    
    //getters y setters

    public int getFacturasProcesando() {
        return facturasProcesando;
    }

    public void setFacturasProcesando(int facturasProcesando) {
        this.facturasProcesando = facturasProcesando;
    }

    public int getFacturasPagadas() {
        return facturasPagadas;
    }

    public void setFacturasPagadas(int facturasPagadas) {
        this.facturasPagadas = facturasPagadas;
    }

    public int getPedidosPendientes() {
        return pedidosPendientes;
    }

    public void setPedidosPendientes(int pedidosPendientes) {
        this.pedidosPendientes = pedidosPendientes;
    }

    public int getPedidosCompletados() {
        return pedidosCompletados;
    }

    public void setPedidosCompletados(int pedidosCompletados) {
        this.pedidosCompletados = pedidosCompletados;
    }

    public int getBajoStock() {
        return bajoStock;
    }

    public void setBajoStock(int bajoStock) {
        this.bajoStock = bajoStock;
    }

    public int getStockDisponible() {
        return stockDisponible;
    }

    public void setStockDisponible(int stockDisponible) {
        this.stockDisponible = stockDisponible;
    }

    public double getIngresosHoy() {
        return ingresosHoy;
    }

    public void setIngresosHoy(double ingresosHoy) {
        this.ingresosHoy = ingresosHoy;
    }

    public double getIngresosMes() {
        return ingresosMes;
    }

    public void setIngresosMes(double ingresosMes) {
        this.ingresosMes = ingresosMes;
    }
    

}*/

package model;

import java.util.List;

public class Dashboard {

    // FACTURAS
    private int facturasProcesando;
    private int facturasPagadas;

    // PEDIDOS
    private int pedidosPendientes;
    private int pedidosCompletados;

    // STOCK
    private int bajoStock;
    private int stockDisponible;

    // INGRESOS
    private double ingresosHoy;
    private double ingresosMes;

    // GRÁFICO
    private List<VentaMensual> ventasMensuales;

    // TABLA PEDIDOS
    private List<PedidoReciente> pedidosRecientes;

    // PRODUCTOS CON BAJO STOCK
    private List<ProductoStock> productosBajoStock;

    public Dashboard() {
    }

    public int getFacturasProcesando() {
        return facturasProcesando;
    }

    public void setFacturasProcesando(int facturasProcesando) {
        this.facturasProcesando = facturasProcesando;
    }

    public int getFacturasPagadas() {
        return facturasPagadas;
    }

    public void setFacturasPagadas(int facturasPagadas) {
        this.facturasPagadas = facturasPagadas;
    }

    public int getPedidosPendientes() {
        return pedidosPendientes;
    }

    public void setPedidosPendientes(int pedidosPendientes) {
        this.pedidosPendientes = pedidosPendientes;
    }

    public int getPedidosCompletados() {
        return pedidosCompletados;
    }

    public void setPedidosCompletados(int pedidosCompletados) {
        this.pedidosCompletados = pedidosCompletados;
    }

    public int getBajoStock() {
        return bajoStock;
    }

    public void setBajoStock(int bajoStock) {
        this.bajoStock = bajoStock;
    }

    public int getStockDisponible() {
        return stockDisponible;
    }

    public void setStockDisponible(int stockDisponible) {
        this.stockDisponible = stockDisponible;
    }

    public double getIngresosHoy() {
        return ingresosHoy;
    }

    public void setIngresosHoy(double ingresosHoy) {
        this.ingresosHoy = ingresosHoy;
    }

    public double getIngresosMes() {
        return ingresosMes;
    }

    public void setIngresosMes(double ingresosMes) {
        this.ingresosMes = ingresosMes;
    }

    public List<VentaMensual> getVentasMensuales() {
        return ventasMensuales;
    }

    public void setVentasMensuales(List<VentaMensual> ventasMensuales) {
        this.ventasMensuales = ventasMensuales;
    }

    public List<PedidoReciente> getPedidosRecientes() {
        return pedidosRecientes;
    }

    public void setPedidosRecientes(List<PedidoReciente> pedidosRecientes) {
        this.pedidosRecientes = pedidosRecientes;
    }

    public List<ProductoStock> getProductosBajoStock() {
        return productosBajoStock;
    }

    public void setProductosBajoStock(List<ProductoStock> productosBajoStock) {
        this.productosBajoStock = productosBajoStock;
    }

}
