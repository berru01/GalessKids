package interfaces;
import java.util.List;
import model.Talla;


public interface ITallaDAO {
    
    List<Talla> listar();

    String registrar(Talla talla);

    Talla buscarPorId(
            int idTalla
    );

    void actualizar(
            Talla talla
    );

    void cambiarEstado(
            int idTalla
    );
    
    //
    List<Talla> listarPorProducto(int idProducto);
    
}
