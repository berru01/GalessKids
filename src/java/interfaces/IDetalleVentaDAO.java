package interfaces;



import java.util.List;
import model.DetalleVenta;

public interface IDetalleVentaDAO {

    List<DetalleVenta> listarPorVenta(
            int idVenta
    );

}