package interfaces;

import java.util.List;
//import model.ItemCarrito;
import model.Producto;

public interface IProductoDAO {

    List<Producto> listar();

    String registrar(
            Producto producto
    );
    
    
    
    
    List<Producto> buscar(
        String nombre
);
    
    
    Producto buscarPorId(
        int idProducto
);

String actualizar(
        Producto producto
);


String cambiarEstado(
        int idProducto
);

//NUEVOS
List<Producto> listarInicio();

List<Producto> listarDestacados();

List<Producto> listarNuevos();

List<Producto> listarOfertas();

//
//List<Producto> listarInicio();
Producto buscaPorId(int idProducto);


//buscar
public List<Producto> buscarCatalogo(
        String texto,
        int idCategoria,
        int idMarca);

}
