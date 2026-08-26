package model;

public class Marca {
    private int idMarca;
    private String nombre;
    private boolean estado;
    
    public Marca() {
    }

    public Marca(int idMarca,
                     String nombre,
                     boolean estado) {

        this.idMarca = idMarca;
        this.nombre = nombre;
        this.estado = estado;
    }
    
    

    public int getIdMarca() {
        return idMarca;
    }

    public void setIdMarca(int idMarca) {
        this.idMarca = idMarca;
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
