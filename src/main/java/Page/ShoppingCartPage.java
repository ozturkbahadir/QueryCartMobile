package Page;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import lombok.Getter;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

import static utilities.Driver.getAppiumDriver;

@Getter
public class ShoppingCartPage {

    public ShoppingCartPage(){

        PageFactory.initElements(new AppiumFieldDecorator(getAppiumDriver()), this);
    }

    @AndroidFindBy(xpath = "(//*[@package='com.wise.querycart'])[40]")
    private WebElement shoppingButton;

    @AndroidFindBy (uiAutomator = "new UiSelector().description(\"Proceed to Checkout\")")
    private WebElement proceedButton;

    @AndroidFindBy (xpath = "(//*[@package='com.wise.querycart'])[34]")
    private WebElement savePayButton;

    @AndroidFindBy (xpath = "(//*[@class='android.widget.ImageView'])[6]")
    private WebElement removeButton;

    @AndroidFindBy (uiAutomator = "new UiSelector().className(\"android.view.View\").instance(3)")
    private List<WebElement> AllPAge;

    @AndroidFindBy (uiAutomator = "new UiSelector().description(\"Subtotal\")")
    private WebElement subTotal;

    @AndroidFindBy (uiAutomator = "(//*[@class='android.view.View'])[9]")
    private WebElement goToShopping;





}
