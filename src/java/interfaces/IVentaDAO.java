package interfaces;
import java.util.List;
import model.Cupon;
import model.Venta;


public interface IVentaDAO {

    String registrar(Venta venta);

    String anular(int idVenta);

    Venta buscarPorId(int idVenta);

    List<Venta> listar();

    List<Venta> buscar(String texto);

    List<Venta> listarPaginado(
            int inicio,
            int registrosPorPagina);

    int totalRegistros();
    
    
    //List<Cupon> listarActivos();
}