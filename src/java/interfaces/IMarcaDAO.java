package interfaces;

import java.util.List;
import model.Marca;

public interface IMarcaDAO {

    List<Marca> listar();

    String registrar(Marca marca);

    Marca buscarPorId(
            int idMarca
    );

    void actualizar(
            Marca marca
    );

    void cambiarEstado(
            int idMarca
    );

}
