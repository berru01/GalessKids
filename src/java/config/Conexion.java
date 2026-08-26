/*package config;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {

    private static final String URL =
            "jdbc:mysql://localhost:3306/galess_kids"
            + "?useSSL=true"
            + "&serverTimezone=America/Lima";

    private static final String USER = "root";

    private static final String PASSWORD = "123456";

    public static Connection getConexion() {

        Connection cn = null;

        try {

            Class.forName(
                "com.mysql.cj.jdbc.Driver"
            );

            cn = DriverManager.getConnection(
                    URL,
                    USER,
                    PASSWORD
            );

            System.out.println(
                    "Conexión Exitosa con la Base de Datos Galess KiDs "
            );

        } catch (Exception e) {

            System.out.println(
                    "Error de conexión: "
                    + e.getMessage()
            );
        }

        return cn;
    }
}*/

/*package config;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {

    public static Connection getConexion() {

        Connection cn = null;

        try {

            Class.forName(
                    "com.mysql.cj.jdbc.Driver"
            );

            // =====================================================
            // DETECTAR SI ESTAMOS EN RAILWAY
            // =====================================================

            String host =
                    System.getenv("MYSQLHOST");

            String port =
                    System.getenv("MYSQLPORT");

            String database =
                    System.getenv("MYSQLDATABASE");

            String user =
                    System.getenv("MYSQLUSER");

            String password =
                    System.getenv("MYSQLPASSWORD");


            // =====================================================
            // CONEXIÓN LOCAL
            // =====================================================

            if (host == null
                    || host.isEmpty()) {

                host = "localhost";
                port = "3306";
                database = "galess_kids";
                user = "root";
                password = "123456";

            }


            // =====================================================
            // URL DE CONEXIÓN
            // =====================================================

            String URL =
                    "jdbc:mysql://"
                    + host
                    + ":"
                    + port
                    + "/"
                    + database
                    + "?useSSL=true"
                    + "&serverTimezone=America/Lima"
                    + "&allowPublicKeyRetrieval=true";


            // =====================================================
            // CONECTAR
            // =====================================================

            cn = DriverManager.getConnection(
                    URL,
                    user,
                    password
            );


            System.out.println(
                    "Conexión Exitosa con la Base de Datos Galess KiDs"
            );


        } catch (Exception e) {

            System.out.println(
                    "Error de conexión: "
                    + e.getMessage()
            );

        }

        return cn;
    }
}*/


package config;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {

    public static Connection getConexion() {

        Connection cn = null;

        try {

            Class.forName(
                    "com.mysql.cj.jdbc.Driver"
            );

            // VARIABLES DE RAILWAY
            String host =
                    System.getenv("MYSQLHOST");

            String port =
                    System.getenv("MYSQLPORT");

            String database =
                    System.getenv("MYSQLDATABASE");

            String user =
                    System.getenv("MYSQLUSER");

            String password =
                    System.getenv("MYSQLPASSWORD");


            /*
             * SI ESTAMOS EN RAILWAY
             */
            String url;

            if (host != null
                    && port != null
                    && database != null
                    && user != null
                    && password != null) {

                url =
                        "jdbc:mysql://"
                        + host
                        + ":"
                        + port
                        + "/"
                        + database
                        + "?useSSL=false"
                        + "&serverTimezone=America/Lima";

            } else {

                /*
                 * CONEXIÓN LOCAL
                 */
                url =
                        "jdbc:mysql://localhost:3306/galess_kids"
                        + "?useSSL=false"
                        + "&serverTimezone=America/Lima";

                user = "root";

                password = "123456";
            }


            cn = DriverManager.getConnection(
                    url,
                    user,
                    password
            );

            System.out.println(
                    "Conexión Exitosa con la Base de Datos Galess KiDs"
            );

        } catch (Exception e) {

            System.out.println(
                    "Error de conexión: "
                    + e.getMessage()
            );
        }

        return cn;
    }
}
