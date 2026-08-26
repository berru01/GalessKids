package interfaces;

import java.util.List;
import model.MovimientoInventario;

public interface IMovimientoInventarioDAO {

    List<MovimientoInventario> listar();

    List<MovimientoInventario> buscar(
            String nombreProducto
    );

    MovimientoInventario buscarPorId(
            int idMovimiento
    );

    String registrar(
            MovimientoInventario movimiento
    );

    String actualizar(
            MovimientoInventario movimiento
    );

    String anular(
            int idMovimiento,
            String motivo
    );

    List<MovimientoInventario> listarPaginado(
            int inicio,
            int limite
    );

    int totalMovimientos();
}