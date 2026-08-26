package interfaces;
import java.util.List;
import model.Cliente;
public interface IClienteDAO {

    List<Cliente> listar();

    List<Cliente> buscar(
            String dato);

    Cliente buscarPorId(
            int idCliente);

    String actualizar(
            Cliente cliente);

    String cambiarEstado(
            int idCliente);

    int contarClientes();

    List<Cliente> listarPaginado(
            int inicio,
            int limite);
}