
package interfaces;

import java.util.List;
import model.Proveedor;

public interface IProveedorDAO {

    List<Proveedor> listar();

    List<Proveedor> buscar(
            String busqueda);

    Proveedor buscarPorId(
            int idProveedor);

    String registrar(
            Proveedor proveedor);

    String actualizar(
            Proveedor proveedor);

    String cambiarEstado(
            int idProveedor);

    List<Proveedor> listarPaginado(
            int inicio,
            int limite);

    int contarProveedores();
}
