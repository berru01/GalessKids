package config;
import dao.UsuarioDAO;
import model.Usuario;

public class TestLogin {

    public static void main(String[] args) {

        UsuarioDAO dao =
                new UsuarioDAO();

        Usuario usuario =
                dao.validarLogin(
                        "admin",
                        "admin123"
                );

        if(usuario != null){

            System.out.println(
                    "Bienvenido "
                    + usuario.getNombreCompleto()
            );

            System.out.println(
                    "Rol: "
                    + usuario.getRol()
                             .getNombre()
            );

        }else{

            System.out.println(
                    "Usuario no encontrado"
            );
        }
    }
}