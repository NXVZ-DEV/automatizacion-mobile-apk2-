package com.nttdata.screens;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static com.nttdata.screens.AppConfigScreen.getDriver;

/**
 * SauceLabsCarritoScreen
 * -----------------------
 * Mapeo exacto basado en la estructura ViewGroup/ImageView de My Demo App.
 */
public class SauceLabsCarritoScreen {

    private static final Duration TIMEOUT = Duration.ofSeconds(20);

    // 1. Galería
    private final By tituloProductos = AppiumBy.id("com.saucelabs.mydemoapp.android:id/productTV");

    // 2. Detalle del Producto
    private final By btnMasUnidades = AppiumBy.id("com.saucelabs.mydemoapp.android:id/plusIV");
    private final By btnAgregarCarrito = AppiumBy.id("com.saucelabs.mydemoapp.android:id/cartBt");

    // 3. Badge/Contador del Carrito
    private final By badgeCarritoTexto = AppiumBy.id("com.saucelabs.mydemoapp.android:id/cartTV");

    public boolean esVisibleGaleria() {
        System.out.println("[SauceLabsCarritoScreen] Verificando carga de la galería de productos...");
        AndroidDriver driver = getDriver();
        WebDriverWait wait = new WebDriverWait(driver, TIMEOUT);
        WebElement titulo = wait.until(ExpectedConditions.presenceOfElementLocated(tituloProductos));
        return titulo.isDisplayed();
    }

    public void seleccionarProducto(String nombreProducto) {
        System.out.println("[SauceLabsCarritoScreen] Buscando y seleccionando el producto: " + nombreProducto);
        AndroidDriver driver = getDriver();
        WebDriverWait wait = new WebDriverWait(driver, TIMEOUT);

        // 1. Scroll automático hasta el texto del producto
        String scrollCommand = "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView("
                + "new UiSelector().text(\"" + nombreProducto + "\"))";
        driver.findElement(AppiumBy.androidUIAutomator(scrollCommand));

        // 2. Clic directo en la imagen (productIV) del mismo ViewGroup donde está el nombre
        By xpathImagenProducto = AppiumBy.xpath(
                "//android.widget.TextView[@text='" + nombreProducto + "']/parent::android.view.ViewGroup/android.widget.ImageView[@resource-id='com.saucelabs.mydemoapp.android:id/productIV']"
                        + " | //android.widget.ImageView[@content-desc='" + nombreProducto + "']"
        );

        WebElement imgProducto = wait.until(ExpectedConditions.elementToBeClickable(xpathImagenProducto));
        imgProducto.click();
    }

    public void establecerCantidad(int unidades) {
        System.out.println("[SauceLabsCarritoScreen] Ajustando cantidad a " + unidades + " unidades...");
        AndroidDriver driver = getDriver();
        WebDriverWait wait = new WebDriverWait(driver, TIMEOUT);

        // Si se requieren más de 1 unidad, presionamos '+' (unidades - 1) veces
        for (int i = 1; i < unidades; i++) {
            WebElement btnPlus = wait.until(ExpectedConditions.elementToBeClickable(btnMasUnidades));
            btnPlus.click();
        }
    }

    public void clicAgregarAlCarrito() {
        System.out.println("[SauceLabsCarritoScreen] Haciendo clic en 'Add to cart'...");
        AndroidDriver driver = getDriver();
        WebDriverWait wait = new WebDriverWait(driver, TIMEOUT);

        WebElement btnAdd = wait.until(ExpectedConditions.elementToBeClickable(btnAgregarCarrito));
        btnAdd.click();
    }

    public int obtenerCantidadBadgeCarrito() {
        System.out.println("[SauceLabsCarritoScreen] Obteniendo valor del contador del carrito...");
        AndroidDriver driver = getDriver();
        WebDriverWait wait = new WebDriverWait(driver, TIMEOUT);

        WebElement badge = wait.until(ExpectedConditions.presenceOfElementLocated(badgeCarritoTexto));
        String textoCantidad = badge.getText().trim();
        return Integer.parseInt(textoCantidad);
    }
}