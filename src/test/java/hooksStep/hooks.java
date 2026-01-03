package hooksStep;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import utilsFolder.DriverManager;

public class hooks {
    @Before
    public void setUp() {
        DriverManager.getDriver();
    }
    @After
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
