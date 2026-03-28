package utils.reporting;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentManager {

    private static ExtentReports extent;

    public static ExtentReports getInstance() {

        if (extent == null) {
            String reportPath = System.getProperty("user.dir")
                    + "/build/reports/extent-report.html";

            ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
            spark.config().setTheme(Theme.STANDARD);
            spark.config().setReportName("Reporte Automatizacion QA");
            spark.config().setDocumentTitle("UI Automation Results");
            spark.config().setTimeStampFormat("yyyy-MM-dd HH:mm:ss");
            spark.config().setEncoding("utf-8");
            spark.config().thumbnailForBase64(true);


            extent = new ExtentReports();
            extent.attachReporter(spark);
            extent.setSystemInfo("Framework", "Selenium + Cucumber");
            extent.setSystemInfo("Execution", System.getProperty("execution"));
            extent.setSystemInfo("Browser", System.getProperty("browser"));
            extent.setSystemInfo("Environment", "QA");
            extent.setSystemInfo("Java Version", System.getProperty("java.version"));
            extent.setSystemInfo("Java VM", System.getProperty("java.vm.name"));
            extent.setSystemInfo("OS", System.getProperty("os.name"));
            extent.setSystemInfo("OS Version", System.getProperty("os.version"));
            extent.setSystemInfo("OS Arch", System.getProperty("os.arch"));


        }

        return extent;
    }
}
