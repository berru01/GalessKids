package interfaces;

import java.util.List;
import model.ImagenProducto;

public interface IImagenProductoDAO {

    List<ImagenProducto> listarPorProducto(
            int idProducto);

    String registrar(
            ImagenProducto imagen);

    String eliminar(
            int idImagen);
    
    
    
}