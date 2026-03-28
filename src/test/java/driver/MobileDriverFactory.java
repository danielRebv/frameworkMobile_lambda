package driver;

import config.ExecutionConfig;
import config.ExecutionType;
import hooks.Hooks;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MobileDriverFactory {

    public static AppiumDriver createDriver() {

        try {
            ExecutionType executionType = ExecutionConfig.getExecutionType();

            return switch (executionType) {
                case LOCAL -> createLocalDriver();
                case REMOTE -> createRemoteDriver();
            };

        } catch (Exception e) {
            throw new RuntimeException("Error creando driver mobile", e);
        }
    }

    // 🔹 LOCAL
    public static AppiumDriver createLocalDriver() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options();

        options.setDeviceName("Pixel");
        options.setApp(ExecutionConfig.getApp());
        options.setAutomationName("UiAutomator2");

        return new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
    }


    public static AppiumDriver createRemoteDriver() throws MalformedURLException {
        String date = java.time.LocalDate.now().toString();
        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName(ExecutionConfig.getPlatform());
        options.setDeviceName(ExecutionConfig.getDeviceName());
        options.setPlatformVersion(ExecutionConfig.getPlatformVersion());
        options.setAutomationName(ExecutionConfig.getAutomationName());
        options.setApp(ExecutionConfig.getAppId());
        Map<String, Object> ltOptions = new HashMap<>();
        ltOptions.put("user", ExecutionConfig.getLtUsername());
        ltOptions.put("accessKey", ExecutionConfig.getLtAccessKey());
        ltOptions.put("build", ExecutionConfig.getExecutionType() + " - " + ExecutionConfig.getPlatform() + " - " + "QA " + date );
        ltOptions.put("name", "[" + ExecutionConfig.getPlatform() + "]  - " + Hooks.scenarioName.get());
        ltOptions.put("tags", Hooks.scenarioTags.get());


        ltOptions.put("isRealMobile", true);

        options.setCapability("lt:options", ltOptions);


        return new AndroidDriver(
                new URL("https://mobile-hub.lambdatest.com/wd/hub"),
                options
        );
    }
}