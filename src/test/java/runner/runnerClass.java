package runner;

import Basepackage.Baseclass;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.runner.RunWith;


@RunWith(Cucumber.class)
@CucumberOptions(features = "src/test/java/Folder/Final.feature",glue = "StepDef",tags="@2")
public class runnerClass extends Baseclass {

    @BeforeClass
    public static void first() {
        lanch();
        maximize();

    }

    @AfterClass
    public static void last() throws InterruptedException {
//        quit();
    }

}
