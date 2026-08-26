document.addEventListener("DOMContentLoaded", () => {

    const btnAgregar =
            document.getElementById("btnAgregar");

    const tablaDetalle =
            document.querySelector(
                    "#tablaDetalle tbody");

    const subtotalInput =
            document.getElementById("subtotal");

    const igvInput =
            document.getElementById("igv");

    const descuentoInput =
            document.getElementById("descuento");

    const totalInput =
            document.getElementById("total");

    btnAgregar.addEventListener(
            "click",
            agregarProducto);

    descuentoInput.addEventListener(
            "input",
            calcularTotales);

    function agregarProducto() {

        const variante =
                document.getElementById(
                        "variante");

        const cantidad =
                document.getElementById(
                        "cantidad");

        const precio =
                document.getElementById(
                        "precio");

        if (variante.value === "") {

            alert(
                    "Seleccione un producto");

            return;
        }

        if (cantidad.value === ""
                || parseInt(cantidad.value) <= 0) {

            alert(
                    "Ingrese una cantidad válida");

            return;
        }

        if (precio.value === ""
                || parseFloat(precio.value) <= 0) {

            alert(
                    "Ingrese un precio válido");

            return;
        }

        const textoVariante =
                variante.options[
                        variante.selectedIndex
                ].text;

        const subtotal =
                parseInt(cantidad.value)
                * parseFloat(precio.value);

        const fila =
                document.createElement(
                        "tr");

        fila.innerHTML = `

            <td>

                ${textoVariante}

                <input
                    type="hidden"
                    name="idVariante[]"
                    value="${variante.value}">

            </td>

            <td>

                ${cantidad.value}

                <input
                    type="hidden"
                    name="cantidad[]"
                    value="${cantidad.value}">

            </td>

            <td>

                ${parseFloat(precio.value)
                        .toFixed(2)}

                <input
                    type="hidden"
                    name="precioVenta[]"
                    value="${precio.value}">

            </td>

            <td class="subtotal-detalle">

                ${subtotal.toFixed(2)}

            </td>

            <td>

                <button
                    type="button"
                    class="btn-quitar">

                    Quitar

                </button>

            </td>

        `;

        tablaDetalle.appendChild(
                fila);

        fila.querySelector(
                ".btn-quitar")
                .addEventListener(
                        "click",
                        () => {

                    fila.remove();

                    calcularTotales();
                });

        limpiarCampos();

        calcularTotales();
    }

    function limpiarCampos() {

        document.getElementById(
                "variante").selectedIndex = 0;

        document.getElementById(
                "cantidad").value = "";

        document.getElementById(
                "precio").value = "";
    }

    function calcularTotales() {

        let subtotalGeneral = 0;

        document.querySelectorAll(
                ".subtotal-detalle")
                .forEach(td => {

                    subtotalGeneral +=
                            parseFloat(
                                    td.textContent);
                });

        const igv =
                subtotalGeneral * 0.18;

        const descuento =
                parseFloat(
                        descuentoInput.value || 0);

        const total =
                subtotalGeneral
                + igv
                - descuento;

        subtotalInput.value =
                subtotalGeneral.toFixed(2);

        igvInput.value =
                igv.toFixed(2);

        totalInput.value =
                total.toFixed(2);
    }

});
