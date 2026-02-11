package testRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(

        features = "D:\\QA\\IntelliJ\\unsecured_app\\src\\test\\java\\features\\unsecuredApplication.feature",
        glue="stepDefinition"
        //plugin = {"pretty", "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"}
)


public class RunCucumberTest extends AbstractTestNGCucumberTests {

}
