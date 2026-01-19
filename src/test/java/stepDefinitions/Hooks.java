package stepDefinitions;

import com.automation.driver.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {

    @Before
    public void setUp(Scenario scenario) throws Exception {
        System.out.println("Starting scenario: " + scenario.getName());
        DriverManager.initializeDriver();
    }

//    @After
//    public void tearDown(Scenario scenario) {
//        if (scenario.isFailed()) {
//            System.out.println("Scenario failed: " + scenario.getName());
//        }
//        DriverManager.quitDriver();
//        System.out.println("Finished scenario: " + scenario.getName());
//    }
}
