package dao;

import config.Conexion;
import interfaces.IImagenProductoDAO;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.ImagenProducto;
import model.Producto;

public class ImagenProductoDAO
        implements IImagenProductoDAO {

    @Override
    public List<ImagenProducto> listarPorProducto(
            int idProducto) {

        List<ImagenProducto> lista
                = new ArrayList<>();

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_listar_imagenes_producto(?)}"
                    );

            cs.setInt(
                    1,
                    idProducto
            );

            ResultSet rs
                    = cs.executeQuery();

            while (rs.next()) {

                ImagenProducto imagen
                        = new ImagenProducto();

                imagen.setIdImagen(
                        rs.getInt(
                                "id_imagen"
                        )
                );

                Producto producto
                        = new Producto();

                producto.setIdProducto(
                        rs.getInt(
                                "id_producto"
                        )
                );

                imagen.setProducto(
                        producto
                );

                imagen.setRutaImagen(
                        rs.getString(
                                "ruta_imagen"
                        )
                );

                lista.add(
                        imagen
                );
            }

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }

        return lista;
    }

    @Override
    public String registrar(
            ImagenProducto imagen) {

        String resultado
                = "ERROR";

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_registrar_imagen_producto(?,?)}"
                    );

            cs.setInt(
                    1,
                    imagen.getProducto()
                            .getIdProducto()
            );

            cs.setString(
                    2,
                    imagen.getRutaImagen()
            );

            cs.executeUpdate();

            resultado
                    = "OK";

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }

        return resultado;
    }

    @Override
    public String eliminar(
            int idImagen) {

        String resultado
                = "ERROR";

        try {

            Connection cn
                    = Conexion.getConexion();

            CallableStatement cs
                    = cn.prepareCall(
                            "{CALL sp_eliminar_imagen_producto(?)}"
                    );

            cs.setInt(
                    1,
                    idImagen
            );

            cs.executeUpdate();

            resultado
                    = "OK";

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }

        return resultado;
    }
}
