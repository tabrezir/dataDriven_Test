package stepDefinition;

import config.BaseClass;
import io.cucumber.java.After;
import io.cucumber.java.Before;


import java.io.IOException;


public class Hooks {

    @Before
    public void launchBrowser() throws InterruptedException, IOException {
        BaseClass.setDriver();

    }

    @After
    public void tearDown() {
        BaseClass.quitDriver();
    }


}
