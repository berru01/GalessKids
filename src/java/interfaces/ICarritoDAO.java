package interfaces;



import java.util.List;
import model.CarritoItem;

public interface ICarritoDAO {

    int obtenerCarritoActivo(int idCliente);

    int crearCarrito(int idCliente);

    void agregarProducto(
            int idCarrito,
            int idVariante,
            int cantidad,
            double precio);

    void actualizarCantidad(
            int idCarrito,
            int idVariante,
            int cantidad);

    void eliminarProducto(
            int idCarrito,
            int idVariante);

    void vaciarCarrito(
            int idCarrito);

    List<CarritoItem> listarItems(
            int idCarrito);

}