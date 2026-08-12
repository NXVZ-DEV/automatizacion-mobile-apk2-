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
 * SauceLabsLoginScreen
 * ---------------------
 * Pantalla de login de la app movil My Demo App (mda-2.0.2-23.apk).
 * <p>
 * Su UNICA responsabilidad es interactuar con los elementos de esta
 * pantalla (navegar al menú de login, escribir usuario/clave, hacer clic
 * en LOGIN y verificar que el login fue exitoso).
 */
public class SauceLabsLoginScreen {

    private static final Duration TIMEOUT = Duration.ofSeconds(20);

    // 1. Elementos para navegar desde la pantalla principal al Login
    private final By btnMenu =
           AppiumBy.accessibilityId("View menu"); // o AppiumBy.id("com.saucelabs.mydemoapp.android:id/menuIV")

    private final By btnOpciónLogin =
            AppiumBy.xpath("//android.widget.TextView[@text='Log In']");

    // 2. Formulario de Login
    private final By txtUsuario =
            AppiumBy.id("com.saucelabs.mydemoapp.android:id/nameET");

    private final By txtClave =
            AppiumBy.id("com.saucelabs.mydemoapp.android:id/passwordET");

    private final By btnLogin =
            AppiumBy.id("com.saucelabs.mydemoapp.android:id/loginBtn");

    // Elemento que valida que ingresaste correctamente (el título "Products" en la pantalla principal)
    private final By tituloProductos =
            AppiumBy.id("com.saucelabs.mydemoapp.android:id/productTV");

    public void navegarAlLogin() {
        System.out.println("[SauceLabsLoginScreen] Abriendo menu para ir al Login...");

        AndroidDriver driver = getDriver();
        WebDriverWait wait = new WebDriverWait(driver, TIMEOUT);

        WebElement menu = wait.until(ExpectedConditions.presenceOfElementLocated(btnMenu));
        menu.click();

        WebElement opciónLogin = wait.until(ExpectedConditions.presenceOfElementLocated(btnOpciónLogin));
        opciónLogin.click();
    }

    public void escribirUsuario(String usuario) {
        System.out.println("[SauceLabsLoginScreen] Escribiendo usuario: " + usuario);

        AndroidDriver driver = getDriver();
        WebDriverWait wait = new WebDriverWait(driver, TIMEOUT);

        WebElement campoUsuario = wait.until(ExpectedConditions.presenceOfElementLocated(txtUsuario));
        campoUsuario.sendKeys(usuario);
    }

    public void escribirClave(String clave) {
        System.out.println("[SauceLabsLoginScreen] Escribiendo clave...");

        AndroidDriver driver = getDriver();
        WebDriverWait wait = new WebDriverWait(driver, TIMEOUT);

        WebElement campoClave = wait.until(ExpectedConditions.presenceOfElementLocated(txtClave));
        campoClave.sendKeys(clave);
    }

    public void clicEnLogin() {
        System.out.println("[SauceLabsLoginScreen] Haciendo clic en el boton LOGIN");

        AndroidDriver driver = getDriver();
        WebDriverWait wait = new WebDriverWait(driver, TIMEOUT);

        WebElement botonLogin = wait.until(ExpectedConditions.presenceOfElementLocated(btnLogin));
        botonLogin.click();
    }

    public boolean estaEnPantallaDeProductos() {
        System.out.println("[SauceLabsLoginScreen] Validando que se llego a la pantalla de productos...");

        AndroidDriver driver = getDriver();
        WebDriverWait wait = new WebDriverWait(driver, TIMEOUT);

        WebElement titulo = wait.until(ExpectedConditions.presenceOfElementLocated(tituloProductos));
        boolean visible = titulo.isDisplayed();

        System.out.println("[SauceLabsLoginScreen] Pantalla de productos visible: " + visible);
        return visible;
    }
}