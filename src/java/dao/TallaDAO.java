package dao;
import interfaces.ITallaDAO;
import java.util.ArrayList;
import java.util.List;

import config.Conexion;
import model.Talla;
import java.sql.*;

public class TallaDAO implements ITallaDAO {
    
    /* Listar Talla*/
    @Override
    public List<Talla> listar() {
        List<Talla> lista
                = new ArrayList<>();

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_listar_tallas()}"
                    );

            ResultSet rs
                    = cs.executeQuery();

            while (rs.next()) {

                Talla t
                        = new Talla();

                t.setIdTalla(
                        rs.getInt("id_talla")
                );

                t.setNombre(
                        rs.getString("nombre")
                );

                t.setEstado(
                        rs.getBoolean("estado")
                );

                lista.add(t);
            }

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }

        return lista;
    }
    
    
    /* Registrar Talla*/
    @Override
    public String registrar(Talla talla) {
        String resultado = "ERROR";

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_registrar_talla(?)}"
                    );

            cs.setString(
                    1,
                    talla.getNombre()
            );

            ResultSet rs
                    = cs.executeQuery();

            if (rs.next()) {

                resultado
                        = rs.getString(
                                "resultado"
                        );
            }

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }

        return resultado;
    }

    /* Buscar Talla*/
    @Override
    public Talla buscarPorId(int idTalla) {

        Talla talla = null;

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_buscar_talla(?)}"
                    );

            cs.setInt(
                    1,
                    idTalla
            );

            ResultSet rs
                    = cs.executeQuery();

            if (rs.next()) {

                talla
                        = new Talla();

                talla.setIdTalla(
                        rs.getInt("id_talla")
                );

                talla.setNombre(
                        rs.getString("nombre")
                );

                talla.setEstado(
                        rs.getBoolean("estado")
                );
            }

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }

        return talla;
    }
    
    
    /* Actualizar Talla*/
    @Override
    public void actualizar(Talla talla) {
        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_actualizar_talla(?,?)}"
                    );

            cs.setInt(
                    1,
                    talla.getIdTalla()
            );

            cs.setString(
                    2,
                    talla.getNombre()
            );

            cs.executeUpdate();

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }
    }

    @Override
    public void cambiarEstado(
            int idTalla) {

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_cambiar_estado_talla(?)}"
                    );

            cs.setInt(
                    1,
                    idTalla
            );

            cs.executeUpdate();

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }
    }
    
    
    public List<Talla> buscarPorNombre(
        String nombre){

    List<Talla> lista =
            new ArrayList<>();

    try{

        Connection cn =
                Conexion.getConexion();

        CallableStatement cs =
                cn.prepareCall(
                "{CALL sp_buscar_tallas_nombre(?)}"
                );

        cs.setString(
                1,
                nombre
        );

        ResultSet rs =
                cs.executeQuery();

        while(rs.next()){

            Talla c =
                    new Talla();

            c.setIdTalla(
                    rs.getInt(
                            "id_talla"
                    )
            );

            c.setNombre(
                    rs.getString(
                            "nombre"
                    )
            );


            c.setEstado(
                    rs.getBoolean(
                            "estado"
                    )
            );

            lista.add(c);
        }

    }catch(Exception e){

        System.out.println(
                e.getMessage()
        );
    }

    return lista;
}
    
    
    
    public List<Talla> listarPaginado(
        int inicio,
        int limite){

    List<Talla> lista =
            new ArrayList<>();

    try{

        Connection cn =
                Conexion.getConexion();

        CallableStatement cs =
                cn.prepareCall(
                "{CALL sp_listar_tallas_paginado(?,?)}"
                );

        cs.setInt(
                1,
                inicio
        );

        cs.setInt(
                2,
                limite
        );

        ResultSet rs =
                cs.executeQuery();

        while(rs.next()){

            Talla t =
                    new Talla();

            t.setIdTalla(
                    rs.getInt("id_talla")
            );

            t.setNombre(
                    rs.getString("nombre")
            );


            t.setEstado(
                    rs.getBoolean("estado")
            );

            lista.add(t);
        }

    }catch(Exception e){

        System.out.println(
                e.getMessage()
        );
    }

    return lista;
}
    
    
    
    public int totalTallas(){

    int total = 0;

    try{

        Connection cn =
                Conexion.getConexion();

        CallableStatement cs =
                cn.prepareCall(
                "{CALL sp_total_tallas()}"
                );

        ResultSet rs =
                cs.executeQuery();

        if(rs.next()){

            total =
                    rs.getInt(
                            "total"
                    );
        }

    }catch(Exception e){

        System.out.println(
                e.getMessage()
        );
    }

    return total;
}
    
    //
    @Override
public List<Talla> listarPorProducto(int idProducto) {

    List<Talla> lista = new ArrayList<>();

    try {

        Connection cn = Conexion.getConexion();

        CallableStatement cs = cn.prepareCall(
                "{CALL sp_listar_tallas_producto(?)}"
        );

        cs.setInt(1, idProducto);

        ResultSet rs = cs.executeQuery();

        while (rs.next()) {

            Talla talla = new Talla();

            talla.setIdTalla(
                    rs.getInt("id_talla")
            );

            talla.setNombre(
                    rs.getString("nombre")
            );

            lista.add(talla);

        }

        rs.close();
        cs.close();
        cn.close();

    } catch (Exception e) {

        e.printStackTrace();

    }

    return lista;

}

}
