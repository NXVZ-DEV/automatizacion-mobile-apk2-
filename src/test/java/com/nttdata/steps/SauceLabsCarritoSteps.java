package com.nttdata.steps;

import com.nttdata.screens.SauceLabsCarritoScreen;
import org.junit.Assert;

/**
 * SauceLabsCarritoSteps
 * ----------------------
 * Lógica de negocio para los pasos del flujo del carrito de compras.
 * Delega la interacción directa con la interfaz a {@link SauceLabsCarritoScreen}.
 */
public class SauceLabsCarritoSteps {

    private final SauceLabsCarritoScreen screen = new SauceLabsCarritoScreen();
    private int unidadesEsperadas = 0;

    public void validarCargaGaleria() {
        System.out.println("[SauceLabsCarritoSteps] Validando la carga de la galería de productos...");
        boolean esVisible = screen.esVisibleGaleria();
        Assert.assertTrue("La galería de productos no cargó correctamente.", esVisible);
    }

    public void agregarProductoConUnidades(String producto, int unidades) {
        System.out.println("[SauceLabsCarritoSteps] Agregando " + unidades + " unidad(es) del producto: " + producto);
        this.unidadesEsperadas = unidades;

        screen.seleccionarProducto(producto);
        screen.establecerCantidad(unidades);
        screen.clicAgregarAlCarrito();
    }

    public void validarActualizacionCarrito() {
        System.out.println("[SauceLabsCarritoSteps] Validando actualización del carrito...");
        int cantidadObtenida = screen.obtenerCantidadBadgeCarrito();
        System.out.println("[SauceLabsCarritoSteps] Cantidad en badge: " + cantidadObtenida + " | Cantidad esperada: " + unidadesEsperadas);

        Assert.assertEquals("El número de productos en el carrito no coincide.", unidadesEsperadas, cantidadObtenida);
    }
}