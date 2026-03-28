package driver;

import io.appium.java_client.AppiumDriver;

public class DriverManager {

    private static final ThreadLocal<AppiumDriver> driver = new ThreadLocal<>();

    public static AppiumDriver getDriver() {
        if (driver.get() == null) {
            initDriver(); // 🔥 AUTO INIT
        }
        return driver.get();
    }

    public static void setDriver(AppiumDriver driverInstance) {
        driver.set(driverInstance);
    }

    public static void quitDriver() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }

    private static void initDriver() {
        AppiumDriver driverInstance = MobileDriverFactory.createDriver(); // 👈 usa tu factory
        setDriver(driverInstance);
    }
}