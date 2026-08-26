package interfaces;
import java.util.List;
import model.Compra;

public interface ICompraDAO {
    String registrar(Compra compra);

    String anular(int idCompra, String motivo);

    Compra buscarPorId(int idCompra);

    List<Compra> listar();

    List<Compra> buscar(String texto);

    List<Compra> listarPaginado(
            int inicio,
            int registrosPorPagina);

    int totalRegistros();
}