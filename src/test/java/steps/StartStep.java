package steps;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.Keys;

import static com.codeborne.selenide.Selenide.$x;

public class StartStep {

    private final SelenideElement closeWindowButton = $x("//input[@value = 'Закрыть']");
    private final SelenideElement clickStartButton = $x("//a[@id='host_start']");
    private final SelenideElement typeFocus = $x("//span[@id='typefocus']");
    private final SelenideElement inputField = $x ("//input[@id = 'inputtext']");
    private final SelenideElement afterFocusWord = $x("//span[@id='afterfocus']");

    private String getCurrentWord () {
        return typeFocus.getText().replaceAll("с", "c").replaceAll("o", "о");

    }

    @When("Бот начинает игру")
    public void startGame() {
        Selenide.$(closeWindowButton).click();
        if (clickStartButton.isDisplayed()){
            clickStartButton.click();
        }
    }

    @And("Ждем начало игры")
    public void waitForStartGame() {
        typeFocus.click();

    }

    @And("Вводим подсвченое слово в цикле")
    public void playGame() {
while (true){

    String currentWord = getCurrentWord();
    String afterFocusSymbol = afterFocusWord.getText();
    inputField.sendKeys(currentWord);

    if(afterFocusSymbol.equals(".")){
    inputField.sendKeys(".");
    break;

            }
    inputField.sendKeys(Keys.SPACE);

        }
    }

    @Then("Фиксируем, что игра завершена и символов в минту больше чем {int}")
    public void endGame(int minValues) {


    }
}
