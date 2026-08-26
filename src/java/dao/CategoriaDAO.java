package dao;
import interfaces.ICategoriaDAO;
import java.util.ArrayList;
import java.util.List;
import config.Conexion;
import model.Categoria;
import java.sql.*;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


public class CategoriaDAO implements ICategoriaDAO {

    @Override
    public List<Categoria> listar() {
        List<Categoria> lista
                = new ArrayList<>();

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_listar_categorias()}"
                    );

            ResultSet rs
                    = cs.executeQuery();

            while (rs.next()) {

                Categoria c
                        = new Categoria();

                c.setIdCategoria(
                        rs.getInt("id_categoria")
                );

                c.setNombre(
                        rs.getString("nombre")
                );

                c.setDescripcion(
                        rs.getString("descripcion")
                );

                c.setEstado(
                        rs.getBoolean("estado")
                );

                lista.add(c);
            }

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }

        return lista;
    }

    
    
    @Override
    public String registrar(Categoria categoria) {
        String resultado = "ERROR";

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_registrar_categoria(?,?)}"
                    );

            cs.setString(
                    1,
                    categoria.getNombre()
            );

            cs.setString(
                    2,
                    categoria.getDescripcion()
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

    //buscar
    @Override
    public Categoria buscarPorId(int idCategoria) {

        Categoria categoria = null;

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_buscar_categoria(?)}"
                    );

            cs.setInt(
                    1,
                    idCategoria
            );

            ResultSet rs
                    = cs.executeQuery();

            if (rs.next()) {

                categoria
                        = new Categoria();

                categoria.setIdCategoria(
                        rs.getInt("id_categoria")
                );

                categoria.setNombre(
                        rs.getString("nombre")
                );

                categoria.setDescripcion(
                        rs.getString("descripcion")
                );

                categoria.setEstado(
                        rs.getBoolean("estado")
                );
            }

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }

        return categoria;
    }
    
    /* Actualizar*/
    
    @Override
    public void actualizar(Categoria categoria) {
        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_actualizar_categoria(?,?,?)}"
                    );

            cs.setInt(
                    1,
                    categoria.getIdCategoria()
            );

            cs.setString(
                    2,
                    categoria.getNombre()
            );

            cs.setString(
                    3,
                    categoria.getDescripcion()
            );

            cs.executeUpdate();

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }
    }


/* Cambiar Estado */
    @Override
    public void cambiarEstado(
            int idCategoria) {

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_cambiar_estado_categoria(?)}"
                    );

            cs.setInt(
                    1,
                    idCategoria
            );

            cs.executeUpdate();

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }
    }
    
    
    
    ////

public List<Categoria> buscarPorNombre(
        String nombre){

    List<Categoria> lista =
            new ArrayList<>();

    try{

        Connection cn =
                Conexion.getConexion();

        CallableStatement cs =
                cn.prepareCall(
                "{CALL sp_buscar_categorias_nombre(?)}"
                );

        cs.setString(
                1,
                nombre
        );

        ResultSet rs =
                cs.executeQuery();

        while(rs.next()){

            Categoria c =
                    new Categoria();

            c.setIdCategoria(
                    rs.getInt(
                            "id_categoria"
                    )
            );

            c.setNombre(
                    rs.getString(
                            "nombre"
                    )
            );

            c.setDescripcion(
                    rs.getString(
                            "descripcion"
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



public List<Categoria> listarPaginado(
        int inicio,
        int limite){

    List<Categoria> lista =
            new ArrayList<>();

    try{

        Connection cn =
                Conexion.getConexion();

        CallableStatement cs =
                cn.prepareCall(
                "{CALL sp_listar_categorias_paginado(?,?)}"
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

            Categoria c =
                    new Categoria();

            c.setIdCategoria(
                    rs.getInt("id_categoria")
            );

            c.setNombre(
                    rs.getString("nombre")
            );

            c.setDescripcion(
                    rs.getString("descripcion")
            );

            c.setEstado(
                    rs.getBoolean("estado")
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


public int totalCategorias(){

    int total = 0;

    try{

        Connection cn =
                Conexion.getConexion();

        CallableStatement cs =
                cn.prepareCall(
                "{CALL sp_total_categorias()}"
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
public List<Categoria> listarActivas() {

    List<Categoria> lista = new ArrayList<>();

    try {

        Connection cn = Conexion.getConexion();

        CallableStatement cs = cn.prepareCall(
                "{CALL sp_listar_categorias_activas()}"
        );

        ResultSet rs = cs.executeQuery();

        while (rs.next()) {

            Categoria categoria = new Categoria();

            categoria.setIdCategoria(
                    rs.getInt("id_categoria")
            );

            categoria.setNombre(
                    rs.getString("nombre")
            );

            categoria.setDescripcion(
                    rs.getString("descripcion")
            );

            categoria.setEstado(
                    rs.getBoolean("estado")
            );

            lista.add(categoria);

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
