package interfaces;
import java.util.List;
import model.Categoria;

public interface ICategoriaDAO {

    List<Categoria> listar();

    String registrar(Categoria categoria);
    
   Categoria buscarPorId(
        int idCategoria
);

void actualizar(
        Categoria categoria
);


void cambiarEstado(
        int idCategoria
);

//
List<Categoria> listarActivas();

}
