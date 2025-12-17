package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions
        (
             features = "C:\\Users\\admin\\IdeaProjects\\Say_l\\src\\test\\java\\Feature_files\\Featurefile.feature",
             glue = {"Core","Stepdef"}
            // tags=""

        )

public class Test_runner extends AbstractTestNGCucumberTests {
}
