package stepdefinitions;

import io.cucumber.java.After;
import utilities.LoggerHelper;

import static utilities.Driver.quitAppiumDriver;

public class Hooks {

    @After
    public void driver_turns_off() {
        quitAppiumDriver();
        LoggerHelper.info("Driver kapatıldı.");
    }
}
