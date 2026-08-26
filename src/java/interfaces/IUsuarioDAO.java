package interfaces;

import model.Usuario;
import java.util.List;

public interface IUsuarioDAO {

    public Usuario validarLogin(
            String username,
            String password
    );

    public Usuario buscarPorUsername(
            String username
    );

    //nuevos
    List<Usuario> listar();

    List<Usuario> buscar(
            String busqueda);

    Usuario buscarPorId(
            int idUsuario);

    String registrar(
            Usuario usuario);

    String actualizar(
            Usuario usuario);

    String cambiarEstado(
            int idUsuario);

    List<Usuario> listarPaginado(
            int inicio,
            int limite);

    int contarUsuarios();

}

/*
package dao;

import java.util.List;
import model.Usuario;

public interface IUsuarioDAO {

    List<Usuario> listar();

    List<Usuario> buscar(
            String busqueda);

    Usuario buscarPorId(
            int idUsuario);

    String registrar(
            Usuario usuario);

    String actualizar(
            Usuario usuario);

    String cambiarEstado(
            int idUsuario);

    List<Usuario> listarPaginado(
            int inicio,
            int limite);

    int contarUsuarios();
}
*/
