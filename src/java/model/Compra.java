package model;
import java.util.List;
import java.util.Date;

public class Compra {
    private int idCompra;
    private int idProveedor;
    private int idUsuario;
    private String tipoComprobante;
    private String numeroComprobante;
    private Date fechaCompra;
    private double subtotal;
    private double igv;
    private double total;
    private boolean estado;
    private Date fechaAnulacion;
    private String motivoAnulacion;
    private List<DetalleCompra> detalles;


    public Compra() {
    }

    /*public Compra(int idCompra, int idProveedor, int idUsuario,
            String tipoComprobante, String numeroComprobante,
            Date fechaCompra, double subtotal,
            double igv, double total) {

        this.idCompra = idCompra;
        this.idProveedor = idProveedor;
        this.idUsuario = idUsuario;
        this.tipoComprobante = tipoComprobante;
        this.numeroComprobante = numeroComprobante;
        this.fechaCompra = fechaCompra;
        this.subtotal = subtotal;
        this.igv = igv;
        this.total = total;
        
  
        
    }*/
 /*public Compra(
        int idCompra,
        int idProveedor,
        int idUsuario,
        String tipoComprobante,
        String numeroComprobante,
        Date fechaCompra,
        double subtotal,
        double igv,
        double total,
        boolean estado,
        Date fechaAnulacion,
        String motivoAnulacion,
        List<DetalleCompra> detalles) {

    this.idCompra = idCompra;
    this.idProveedor = idProveedor;
    this.idUsuario = idUsuario;
    this.tipoComprobante = tipoComprobante;
    this.numeroComprobante = numeroComprobante;
    this.fechaCompra = fechaCompra;
    this.subtotal = subtotal;
    this.igv = igv;
    this.total = total;
    this.estado = estado;
    this.fechaAnulacion = fechaAnulacion;
    this.motivoAnulacion = motivoAnulacion;
    this.detalles = detalles;
}*/

 
    public int getIdCompra() {
        return idCompra;
    }

    public void setIdCompra(int idCompra) {
        this.idCompra = idCompra;
    }

    public int getIdProveedor() {
        return idProveedor;
    }

    public void setIdProveedor(int idProveedor) {
        this.idProveedor = idProveedor;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getTipoComprobante() {
        return tipoComprobante;
    }

    public void setTipoComprobante(String tipoComprobante) {
        this.tipoComprobante = tipoComprobante;
    }

    public String getNumeroComprobante() {
        return numeroComprobante;
    }

    public void setNumeroComprobante(String numeroComprobante) {
        this.numeroComprobante = numeroComprobante;
    }

    public Date getFechaCompra() {
        return fechaCompra;
    }

    public void setFechaCompra(Date fechaCompra) {
        this.fechaCompra = fechaCompra;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }

    public double getIgv() {
        return igv;
    }

    public void setIgv(double igv) {
        this.igv = igv;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    public Date getFechaAnulacion() {
        return fechaAnulacion;
    }

    public void setFechaAnulacion(Date fechaAnulacion) {
        this.fechaAnulacion = fechaAnulacion;
    }

    public String getMotivoAnulacion() {
        return motivoAnulacion;
    }

    public void setMotivoAnulacion(String motivoAnulacion) {
        this.motivoAnulacion = motivoAnulacion;
    }

    public List<DetalleCompra> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<DetalleCompra> detalles) {
        this.detalles = detalles;
    }

}
