package steps;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.WebDriverRunner;
import io.cucumber.java.After;

public class AfterStep {
    @After
    public void teerDown() {
        WebDriverRunner.getWebDriver().quit();
    }

    @io.cucumber.java.AfterStep
    public void makeScreenShort (){
        Selenide.screenshot(System.currentTimeMillis() + "steps");
    }
}
