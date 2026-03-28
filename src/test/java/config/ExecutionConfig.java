package config;

import java.io.InputStream;
import java.util.Locale;
import java.util.Properties;


public class ExecutionConfig {

    private static final Properties properties = new Properties();

    static {
        try (InputStream input = ExecutionConfig.class
                .getClassLoader()
                .getResourceAsStream("config.properties")) {

            if (input != null) {
                properties.load(input);
            }

        } catch (Exception e) {
            throw new RuntimeException("Error cargando config.properties", e);
        }

    }

    public static ExecutionType getExecutionType() {
        return ExecutionType.valueOf(
                System.getProperty("execution", "LOCAL")
                        .toUpperCase(Locale.ROOT)
        );
    }

    private static String get(String key, String defaultValue) {
        String envKey = key.toUpperCase().replace(".", "_");
        String envValue = System.getenv(envKey);

        if (envValue != null && !envValue.isBlank()) {
            return envValue.trim();
        }

        String sysValue = System.getProperty(key);
        if (sysValue != null && !sysValue.isBlank()) {
            return sysValue.trim();
        }

        String propValue = properties.getProperty(key, defaultValue);
        return propValue != null ? propValue.trim() : "";
    }

    public static String getPlatform() {
        return System.getProperty("platform", get("platform", "Android"));
    }

    public static String getDeviceName() {
        return get("deviceName", "emulator-5554");
    }

    public static String getPlatformVersion() {
        return get("platformVersion", "14");
    }

    public static String getAutomationName() {
        return get("automationName", "UiAutomator2");
    }

    public static String getApp() {
        String app = get("app", "");
        if (app.isEmpty()) {
            throw new RuntimeException("La propiedad 'app' es obligatoria");
        }
        return app;
    }

    public static String getAppiumUrl() {
        return get("appiumUrl", "http://127.0.0.1:4723");
    }

    public static String getLtUsername() {
        return System.getenv("LT_USERNAME");
    }

    public static String getLtAccessKey() {
        return System.getenv("LT_ACCESS_KEY");
    }

    public static String getAppId() {
        return get("appId", "");
    }
}