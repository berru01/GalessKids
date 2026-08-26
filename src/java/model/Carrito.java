package model;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Carrito {

    private List<CarritoItem> items;

    //
    //private double descuento = 0;
    private Cupon cupon;

    public Carrito() {

        items = new ArrayList<>();

    }

    public List<CarritoItem> getItems() {

        return items;

    }

    public void setItems(List<CarritoItem> items) {

        this.items = items;

    }

    public boolean agregarProducto(
            CarritoItem nuevo,
            int stockDisponible) {

        for (CarritoItem item : items) {

            if (item.getIdVariante()
                    == nuevo.getIdVariante()) {

                int nuevaCantidad
                        = item.getCantidad()
                        + nuevo.getCantidad();

                if (nuevaCantidad > stockDisponible) {

                    return false;

                }

                item.setCantidad(
                        nuevaCantidad
                );

                return true;

            }

        }

        if (nuevo.getCantidad() > stockDisponible) {

            return false;

        }

        items.add(nuevo);

        return true;

    }

    /*ACTUALIZAR*/
    public boolean actualizarCantidad(
            int idVariante,
            int cambio,
            int stockDisponible) {

        Iterator<CarritoItem> it = items.iterator();

        while (it.hasNext()) {

            CarritoItem item = it.next();

            if (item.getIdVariante() == idVariante) {

                int nuevaCantidad
                        = item.getCantidad() + cambio;

                // Si queda en 0 o menos, eliminar
                if (nuevaCantidad <= 0) {

                    it.remove();
                    return true;

                }

                // Si supera el stock
                if (nuevaCantidad > stockDisponible) {

                    return false;

                }

                item.setCantidad(nuevaCantidad);

                return true;

            }

        }

        return false;

    }

    /*
     Eliminar
     */
    public void eliminarProducto(int idVariante) {

        Iterator<CarritoItem> it = items.iterator();

        while (it.hasNext()) {

            CarritoItem item = it.next();

            if (item.getIdVariante() == idVariante) {

                it.remove();

                break;

            }

        }

    }

    /*
     Vaciar carrito
     */
    public void vaciar() {

        items.clear();

    }

    /*
     Total de productos
     */
    public int getCantidadItems() {

        int total = 0;

        for (CarritoItem item : items) {

            total += item.getCantidad();

        }

        return total;

    }

    /*
     Total dinero
     */
    /*public double getTotal() {

        double total = 0;

        for (CarritoItem item : items) {

            total += item.getSubtotal();

        }

        total -= descuento;

        if (total < 0) {

            total = 0;

        }

        return total;

    }*/
    public double getTotal() {

    double total = getSubtotal();

    total -= getDescuento();

    if (total < 0) {

        total = 0;

    }

    return total;

}

    /*public boolean aplicarCupon(Cupon nuevoCupon) {

        // Ya existe un cupón aplicado
        if (this.cupon != null) {

            return false;

        }

        this.cupon = nuevoCupon;

        double subtotal = 0;

        for (CarritoItem item : items) {

            subtotal += item.getSubtotal();

        }

        if ("PORCENTAJE".equals(nuevoCupon.getTipoDescuento())) {

            descuento
                    = subtotal
                    * nuevoCupon.getValorDescuento()
                    / 100;

        } else {

            descuento
                    = nuevoCupon.getValorDescuento();

        }

        if (descuento > subtotal) {

            descuento = subtotal;

        }

        return true;

    }*/
    public boolean aplicarCupon(Cupon nuevoCupon) {

    if (this.cupon != null) {

        return false;

    }

    this.cupon = nuevoCupon;

    return true;

}

    //NUEVO
    /*public double getSubtotal() {

        double subtotal = 0;

        for (CarritoItem item : items) {

            subtotal += item.getSubtotal();

        }

        return subtotal;

    }*/
    public double getSubtotal() {

    double subtotal = 0;

    for (CarritoItem item : items) {

        subtotal += item.getSubtotal();

    }

    return subtotal;

}

    /*public double getDescuento() {
        return descuento;
    }*/
    /*public double getDescuento() {

        if (cupon == null) {

            return 0;

        }

        double subtotal = getSubtotal();

        double descuento;

        if ("PORCENTAJE".equals(cupon.getTipoDescuento())) {

            descuento
                    = subtotal
                    * cupon.getValorDescuento()
                    / 100;

        } else {

            descuento
                    = cupon.getValorDescuento();

        }

        if (descuento > subtotal) {

            descuento = subtotal;

        }

        return descuento;

    }*/
    
    public double getDescuento() {

    if (cupon == null) {

        return 0;

    }

    double subtotal = getSubtotal();

    double descuentoCalculado;

    if ("PORCENTAJE".equals(cupon.getTipoDescuento())) {

        descuentoCalculado =
                subtotal
                * cupon.getValorDescuento()
                / 100;

    } else {

        descuentoCalculado =
                cupon.getValorDescuento();

    }

    if (descuentoCalculado > subtotal) {

        descuentoCalculado = subtotal;

    }

    return descuentoCalculado;

}

    /*public void setDescuento(double descuento) {
        this.descuento = descuento;
    }*/
    public void quitarCupon() {

    cupon = null;

}
    //si hay
    public boolean tieneCupon() {

    return cupon != null;

}

    public Cupon getCupon() {
        return cupon;
    }

    public void setCupon(Cupon cupon) {
        this.cupon = cupon;
    }

}
