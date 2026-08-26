package interfaces;

import java.util.List;
import model.Cupon;

public interface ICuponDAO {

    String registrar(Cupon cupon);

    List<Cupon> listar();

    List<Cupon> listarPaginado(
            int inicio,
            int registrosPorPagina
    );

    int totalCupones();

    Cupon buscarPorId(
            int idCupon
    );

    Cupon buscarPorCodigo(
            String codigo
    );

    List<Cupon> buscarPorCodigoParcial(
            String codigo
    );

    String actualizar(
            Cupon cupon
    );

    String eliminar(
            int idCupon
    );

    String cambiarEstado(
            int idCupon
    );

    String registrarUso(
            int idCupon
    );
    
    List<Cupon> listarActivos();
}