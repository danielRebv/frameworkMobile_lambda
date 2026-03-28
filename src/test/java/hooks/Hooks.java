package hooks;

import config.ExecutionConfig;
import config.ExecutionType;
import driver.DriverManager;
import driver.MobileDriverFactory;
import io.appium.java_client.AppiumDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.JavascriptExecutor;
import java.util.Collection;
import java.util.stream.Collectors;


public class Hooks {

    private AppiumDriver driver;
    public static ThreadLocal<String> scenarioName = new ThreadLocal<>();
    public static ThreadLocal<java.util.List<String>> scenarioTags = new ThreadLocal<>();

    @Before(order = 1)
    public void setUp(Scenario scenario) {
        scenarioName.set(scenario.getName());
        Collection<String> tags= scenario.getSourceTagNames();
        scenarioTags.set(tags.stream().map(tag-> tag.replace("@","")).collect(Collectors.toList()));
        String scenarioName = scenario.getName();
        System.setProperty("lt.scenarioName", scenarioName);
        driver = MobileDriverFactory.createDriver();
        DriverManager.setDriver(driver);
    }

    @After
    public void tearDown(Scenario scenario) {

        if (ExecutionConfig.getExecutionType() == ExecutionType.REMOTE) {

            String status = scenario.isFailed() ? "failed" : "passed";

            ((JavascriptExecutor) DriverManager.getDriver())
                    .executeScript("lambda-status=" + status);
        }

            driver.quit();
        }
    }
