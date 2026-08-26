package config;

/*import java.sql.Connection;

public class TestConexion {

    public static void main(String[] args) {

        Connection cn =
                Conexion.getConexion();

        if(cn != null){

            System.out.println(
                    "BD Conectada"
            );

        }else{

            System.out.println(
                    "No se pudo conectar"
            );
        }
    }
}*/
import java.sql.Connection;

public class TestConexion {

    public static void main(String[] args) {

        Connection cn =
                Conexion.getConexion();

        if(cn != null){

            System.out.println(
                    "Conexión Exitosa"
            );

        }else{

            System.out.println(
                    "Error de conexión"
            );
        }
    }
}