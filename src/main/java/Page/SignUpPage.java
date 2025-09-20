package Page;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import lombok.Getter;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import static utilities.Driver.getAppiumDriver;

@Getter
public class SignUpPage {

    public SignUpPage() {
        PageFactory.initElements(new AppiumFieldDecorator(getAppiumDriver()), this);
    }

    /*@AndroidFindBy(accessibility = "Sign Up" );
    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Sign Up\"]");
    @AndroidFindBy(uiAutomator = );*/

    @AndroidFindBy(xpath = "(//*[@class=\"android.widget.EditText\"])[1]")
    private WebElement nameField;

    @AndroidFindBy(xpath = "(//*[@class=\"android.widget.EditText\"])[2]")
    private WebElement phoneField;

    @AndroidFindBy(xpath = "(//*[@class=\"android.widget.EditText\"])[3]")
    private WebElement passwordField;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"*Use Email Instead\"]")
    private WebElement useEmailInsteadField;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"*Use Phone Instead\"]")
    private WebElement usePhoneInsteadField;

    @AndroidFindBy(xpath = "(//android.view.View[@content-desc=\"Sign Up\"])[2]")
    private WebElement SignUpButton;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"This field is required\"]")
    private WebElement ThisFieldIsRequiredMessage;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Email is required\"]")
    private WebElement emailIsRequiredMessage;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Passord is required\"]")
    private WebElement passwordIsRequiredMessage;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Sign Up\"]")
    private WebElement firstSignUpButton;

    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc=\"Profile\"]")
    private WebElement HomepageProfileButton;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Success Register Successfully.\"]")
    private WebElement successRegisterMessage;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Enter Valid Email Address\"]")
    private WebElement enterValidEmailAddressMessage;

    @AndroidFindBy(accessibility = "Sign In")
    private WebElement signInButton;

    @AndroidFindBy(uiAutomator = "new UiSelector().description(\"Sign In\").instance(0)")
    private WebElement signInHeader;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Password is short\"]")
    private WebElement passwordIsShortMessage;

    @AndroidFindBy(uiAutomator = "new UiSelector().description(\"Success Register Successfully.\")")
    private WebElement registerSuccessMessage;

    /*@AndroidFindBy(accessibility = "Success\\nRegister Successfully.")
    private WebElement registerSuccessMessage;
*/







}
