package interfaces;

import java.util.List;
import model.MetodoPago;
public interface IMetodoPagoDAO {
    
     List<MetodoPago> listar();

    String registrar(MetodoPago metodopago);

    MetodoPago buscarPorId(
            int idPago
    );

    void actualizar(
            MetodoPago metodopago
    );

    void cambiarEstado(
            int idPago
    );
    
}
