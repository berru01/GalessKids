package interfaces;

import java.util.List;
import model.Dashboard;
import model.PedidoReciente;
import model.ProductoStock;
import model.VentaMensual;

public interface IDashboardDAO {

    Dashboard obtenerResumen();

    List<VentaMensual> listarVentasMensuales();

    List<PedidoReciente> listarPedidosRecientes();

    List<ProductoStock> listarProductosBajoStock();

}