package model;

import java.sql.Timestamp;

public class Usuario {

    private int idUsuario;

    private Rol rol;

    private String nombres;
    private String apellidos;

    private String username;
    private String password;

    private String email;
    private String telefono;

    private boolean estado;

    private Timestamp fechaCreacion;

    public Usuario() {
    }

    public Usuario(int idUsuario, Rol rol, String nombres,
            String apellidos, String username,
            String password, String email,
            String telefono, boolean estado,
            Timestamp fechaCreacion) {

        this.idUsuario = idUsuario;
        this.rol = rol;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.username = username;
        this.password = password;
        this.email = email;
        this.telefono = telefono;
        this.estado = estado;
        this.fechaCreacion = fechaCreacion;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public Rol getRol() {
        return rol;
    }

    public void setRol(Rol rol) {
        this.rol = rol;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    /**
     * La contraseña almacenada será un hash generado con BCrypt.
     */
    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    public Timestamp getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(Timestamp fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getNombreCompleto() {
        return nombres + " " + apellidos;
    }

    @Override
    public String toString() {
        return "Usuario{"
                + "idUsuario=" + idUsuario
                + ", rol=" + rol
                + ", nombres='" + nombres + '\''
                + ", apellidos='" + apellidos + '\''
                + ", username='" + username + '\''
                + ", email='" + email + '\''
                + ", telefono='" + telefono + '\''
                + ", estado=" + estado
                + '}';
    }
}

/*
package model;

public class Usuario {

    private int idUsuario;

    private Rol rol;

    private String nombres;
    private String apellidos;
    private String username;
    private String password;
    private String email;
    private String telefono;

    private boolean estado;

    public Usuario() {
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(
            int idUsuario) {

        this.idUsuario = idUsuario;
    }

    public Rol getRol() {
        return rol;
    }

    public void setRol(
            Rol rol) {

        this.rol = rol;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(
            String nombres) {

        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(
            String apellidos) {

        this.apellidos = apellidos;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(
            String username) {

        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(
            String password) {

        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(
            String email) {

        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(
            String telefono) {

        this.telefono = telefono;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(
            boolean estado) {

        this.estado = estado;
    }
}
*/
