package model;

public class MetodoPago {
    private int idPago;
    private String nombre;
    private boolean estado;
    
    
     public MetodoPago() {
    }

    public MetodoPago(int idPago,
                     String nombre,
                     boolean estado) {
        this.idPago = idPago;
        this.nombre = nombre;
        this.estado = estado;
    }

    public int getIdPago() {
        return idPago;
    }

    public void setIdPago(int idPago) {
        this.idPago = idPago;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

}
