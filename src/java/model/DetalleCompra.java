package model;
public class DetalleCompra {

    private int idDetalleCompra;
    private int idCompra;
    private int idVariante;
    private int cantidad;
    private double precio;
    private double subtotal;

    public DetalleCompra() {
    }

    public DetalleCompra(int idDetalleCompra, int idCompra,
            int idVariante, int cantidad,
            double precio, double subtotal) {

        this.idDetalleCompra = idDetalleCompra;
        this.idCompra = idCompra;
        this.idVariante = idVariante;
        this.cantidad = cantidad;
        this.precio = precio;
        this.subtotal = subtotal;
    }

    public int getIdDetalleCompra() {
        return idDetalleCompra;
    }

    public void setIdDetalleCompra(int idDetalleCompra) {
        this.idDetalleCompra = idDetalleCompra;
    }

    public int getIdCompra() {
        return idCompra;
    }

    public void setIdCompra(int idCompra) {
        this.idCompra = idCompra;
    }

    public int getIdVariante() {
        return idVariante;
    }

    public void setIdVariante(int idVariante) {
        this.idVariante = idVariante;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }
}
