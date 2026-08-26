package interfaces;

import java.util.List;
import model.CarritoItem;
import model.ProductoVariante;

public interface IProductoVarianteDAO {

    List<ProductoVariante> listar();

    String registrar(
            ProductoVariante variante
    );

    List<ProductoVariante> buscar(
            String nombre
    );

    ProductoVariante buscarPorId(
            int idVariante
    );

    String actualizar(
            ProductoVariante variante
    );
    
    //NEW RECIEN
    List<ProductoVariante> listarParaCompra();
    
    List<ProductoVariante> listarParaVenta();
    
    List<ProductoVariante> listarPorProducto(int idProducto);
    
    
    //
    ProductoVariante buscarVariante(
        int idProducto,
        int idTalla,
        int idColor
);
    
    ///
    ProductoVariante buscarParaCarrito(int idVariante);

}
