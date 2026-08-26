package model;

public class Color {

    private int idColor;
    private String nombre;
    private boolean estado;

    public Color() {
    }

    public Color(int idColor,
            String nombre,
            boolean estado) {

        this.idColor = idColor;
        this.nombre = nombre;
        this.estado = estado;
    }

    public int getIdColor() {
        return idColor;
    }

    public void setIdColor(int idColor) {
        this.idColor = idColor;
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
