package runners;

import org.junit.platform.suite.api.*;


@Suite
@IncludeEngines("cucumber")
@SelectPackages("features")
@ConfigurationParameter(key = "cucumber.glue", value = "stepsdefinitions, hooks")
@ConfigurationParameter(key = "cucumber.publish.quiet", value = "true")
@ConfigurationParameter(key = "cucumber.plugin", value = "pretty, utils.reporting.ExtentCucumberListener")
public class TestRunner {
}