package edu.pe.cibertec.ciberbank.drivers;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.MalformedURLException;
import java.net.URL;

public class DriverFactory {

    private static AndroidDriver driver;

    public static AndroidDriver getDriver() throws MalformedURLException {
        if (driver == null) {
            DesiredCapabilities caps = new DesiredCapabilities();
            caps.setCapability("platformName", "Android");
            caps.setCapability("appium:deviceName", "NBA75PEACA002380");
            caps.setCapability("appium:automationName", "UiAutomator2");
            caps.setCapability("appium:appPackage", "edu.pe.cibertec.ciberbank");
            caps.setCapability("appium:appActivity", ".ui.SplashActivity");
            caps.setCapability("appium:app", "D:\\Adriana\\Cibertec2026\\PRUEBAS_DE_SOFTWARE\\appium-ciberbank\\app\\ciberbank-debug.apk");
            caps.setCapability("appium:autoGrantPermissions", true);
            caps.setCapability("appium:newCommandTimeout", 300);

            // Timeouts extendidos para evitar errores de inicialización
            caps.setCapability("appium:uiautomator2ServerInstallTimeout", 120000);
            caps.setCapability("appium:uiautomator2ServerLaunchTimeout", 120000);

            driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), caps);
        }
        return driver;
    }

    public static void quitDriver() {
        if (driver != null) {
            try {
                driver.quit();
            } catch (org.openqa.selenium.NoSuchSessionException e) {
                System.out.println("⚠️ La sesión ya estaba cerrada o no se inició correctamente.");
            } finally {
                driver = null;
            }
        }
    }

    // Método auxiliar para verificar si el driver está activo
    public static boolean isDriverActive() {
        return driver != null;
    }
}
