package model;
public class Talla {
    private int idTalla;
    private String nombre;
    private boolean estado;
    
    public Talla() {
    }

    public Talla(int idTalla,
                     String nombre,
                     boolean estado) {
        this.idTalla = idTalla;
        this.nombre = nombre;
        this.estado = estado;
    }
    
    
    public int getIdTalla() {
        return idTalla;
    }

    public void setIdTalla(int idTalla) {
        this.idTalla = idTalla;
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
