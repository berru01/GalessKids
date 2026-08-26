package interfaces;

import java.util.List;
import model.Rol;

public interface IRolDAO {

    List<Rol> listar();

    List<Rol> buscar(
            String busqueda);

    Rol buscarPorId(
            int idRol);

    String registrar(
            Rol rol);

    String actualizar(
            Rol rol);

    String cambiarEstado(
            int idRol);

    List<Rol> listarPaginado(
            int inicio,
            int limite);

    int contarRoles();
}
