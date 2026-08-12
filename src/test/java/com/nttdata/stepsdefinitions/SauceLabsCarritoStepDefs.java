package com.nttdata.stepsdefinitions;

import com.nttdata.steps.AppConfigSteps;
import com.nttdata.steps.SauceLabsCarritoSteps;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;

public class SauceLabsCarritoStepDefs {

    private final AppConfigSteps appConfigSteps = new AppConfigSteps();
    private final SauceLabsCarritoSteps carritoSteps = new SauceLabsCarritoSteps();

    @Dado("estoy en la aplicación de SauceLabs")
    public void estoy_en_la_aplicacion_de_saucelabs() {
        System.out.println("[SauceLabsCarritoStepDefs] Iniciando aplicación...");
        appConfigSteps.iniciarAplicacion("saucelabs.properties");
    }

    @Y("valido que carguen correctamente los productos en la galeria")
    public void valido_que_carguen_correctamente_los_productos_en_la_galeria() {
        carritoSteps.validarCargaGaleria();
    }

    @Cuando("agrego {int} del siguiente producto {string}")
    public void agrego_unidades_del_siguiente_producto(int unidades, String producto) {
        carritoSteps.agregarProductoConUnidades(producto, unidades);
    }

    @Entonces("valido el carrito de compra actualice correctamente")
    public void valido_el_carrito_de_compra_actualice_correctamente() {
        carritoSteps.validarActualizacionCarrito();
    }
}