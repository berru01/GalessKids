package interfaces;

import java.util.List;
import model.Color;
public interface IColorDAO {
    
    List<Color> listar();

    String registrar(Color color);

    Color buscarPorId(
            int idColor
    );

    void actualizar(
            Color color
    );

    void cambiarEstado(
            int idColor
    );
    
    //
    List<Color> listarPorProducto(int idProducto);
}
