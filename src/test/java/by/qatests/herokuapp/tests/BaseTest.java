package by.qatests.herokuapp.tests;

import by.qatests.herokuapp.driver.DriverSingleton;
import org.testng.annotations.AfterMethod;

public class BaseTest {

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverSingleton.closeDriver();
    }
}
