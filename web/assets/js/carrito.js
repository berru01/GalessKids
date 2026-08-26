function actualizarCarrito(cantidad,total){

    document.getElementById("cantidadCarrito")
            .innerHTML=cantidad;

    document.getElementById("totalCarrito")
            .innerHTML="S/ "+total.toFixed(2);

}