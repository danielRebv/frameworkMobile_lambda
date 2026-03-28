package utils.reporting;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import io.cucumber.plugin.ConcurrentEventListener;
import io.cucumber.plugin.event.EventPublisher;
import io.cucumber.plugin.event.TestCaseStarted;
import io.cucumber.plugin.event.TestStepFinished;
import io.cucumber.plugin.event.TestRunFinished;
import io.cucumber.plugin.event.PickleStepTestStep;
import driver.DriverManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import java.util.Base64;
import config.ExecutionConfig;

public class ExtentCucumberListener implements ConcurrentEventListener {

    private static final ExtentReports extent = ExtentManager.getInstance();
    private static final ThreadLocal<ExtentTest> featureNode = new ThreadLocal<>();
    private static final ThreadLocal<ExtentTest> scenarioNode = new ThreadLocal<>();

    @Override
    public void setEventPublisher(EventPublisher publisher) {

        publisher.registerHandlerFor(TestCaseStarted.class, this::handleTestCaseStarted);
        publisher.registerHandlerFor(TestStepFinished.class, this::handleTestStepFinished);
        publisher.registerHandlerFor(TestRunFinished.class, event -> extent.flush());
    }

    private void handleTestCaseStarted(TestCaseStarted event) {


        String uri = event.getTestCase().getUri().toString();
        String featureName =
                event.getTestCase()
                        .getUri()
                        .toString()
                        .substring(event.getTestCase()
                                .getUri()
                                .toString()
                                .lastIndexOf("/") + 1);

        String scenarioName = event.getTestCase().getName();


        ExtentTest feature = extent.createTest(featureName);
        featureNode.set(feature);

        ExtentTest scenario = feature.createNode(scenarioName);
        scenarioNode.set(scenario);

        String execution = ExecutionConfig.getExecutionType().name();
        String env = "QA";
        String platform = ExecutionConfig.getPlatform();
        String device = ExecutionConfig.getDeviceName();

        scenario.assignCategory(execution);
        scenario.assignCategory(env);
        scenario.assignCategory(platform);
        scenario.assignDevice(device);

    }


    private void handleTestStepFinished(TestStepFinished event) {
        long duration = event.getResult().getDuration().toMillis();

        if (event.getTestStep() instanceof PickleStepTestStep step) {

            String stepText = step.getStep().getKeyword() + step.getStep().getText();

            ExtentTest stepNode = scenarioNode.get().createNode(stepText);

            io.cucumber.plugin.event.Status cucumberStatus = event.getResult().getStatus();

            switch (cucumberStatus) {
                case PASSED -> {
                    stepNode.pass("Step passed");
                    stepNode.info("Duration: " + duration + " ms");
                    stepNode.info(
                            "Scenario: " + event.getTestCase().getName());
                    attachScreenshot(stepNode);
                }
                case FAILED -> {
                    stepNode.fail(event.getResult().getError());
                    stepNode.info("Duration: " + duration + " ms");
                    attachScreenshot(stepNode);
                }
                case SKIPPED -> stepNode.skip("Step skipped");
                default -> stepNode.info("Step executed");
            }
        }
    }


    private void attachScreenshot(ExtentTest stepNode) {
        try {
            byte[] screenshot = ((TakesScreenshot) DriverManager.getDriver())
                    .getScreenshotAs(OutputType.BYTES);

            String base64 = Base64.getEncoder().encodeToString(screenshot);

            stepNode.addScreenCaptureFromBase64String(base64, "");

        } catch (Exception e) {
            stepNode.warning("Could not attach screenshot: " + e.getMessage());
        }
    }

}