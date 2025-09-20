package Page;

import io.appium.java_client.pagefactory.AndroidBy;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import lombok.Getter;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import static utilities.Driver.getAppiumDriver;

@Getter
public class ForgotPassword {


   public ForgotPassword(){

        PageFactory.initElements(new AppiumFieldDecorator(getAppiumDriver()), this);
    }

 @AndroidFindBy(uiAutomator = "new UiSelector().description(\"Forgot Password\")")
 private WebElement ForgotPasswordText;

 @AndroidFindBy(uiAutomator = "new UiSelector().description(\"*Use Email Instead\")")
 private WebElement EMailPhoneText;

 @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.EditText\")")
 private WebElement EmailOrPhoneTextBox;

 @AndroidFindBy(uiAutomator = "new UiSelector().description(\"Get OTP\")")
 private WebElement GetOtpButton;

 @AndroidFindBy(uiAutomator = "new UiSelector().description(\"Back to sign in\")")
 private WebElement BackToSignIn;

 @AndroidFindBy(accessibility = "Success\\nThe User verify is successfully.")
 private WebElement EmailSuccessMessage;


 @AndroidFindBy(uiAutomator = "new UiSelector().description(\"Submit\")")
 private WebElement SubmitButton;

 @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.EditText\").instance(0)")
 private WebElement NewPasswordField;

 @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.EditText\").instance(1)")
 private WebElement ConfirmPasswordField;

 @AndroidFindBy(accessibility = "My Account")
 private WebElement MyAccount;

 @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Success\nThe User verify is successfully.\"]")
 private WebElement successToast;


 @AndroidFindBy(accessibility = "Back to sign in")
 private WebElement backToSignInButton;


 @AndroidFindBy(uiAutomator = "new UiSelector().description(\"Sign In\").instance(1)")
 private WebElement SignInButton;

 @AndroidFindBy(accessibility = "Success\\nLogin Successfully.")
 private WebElement succesWrite;


 @AndroidFindBy(xpath = "(//*[@class='android.view.View'])[13]")
 private WebElement forgotPasswordWriting;

 @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.view.View\").instance(4)")
 private WebElement successToast1;

 @AndroidFindBy(xpath = "//android.view.View[@class='android.view.View' and @index='0']")
 private WebElement successToast2;

 @AndroidFindBy(xpath = "//android.view.View[contains(@text, 'Success')]")

 private WebElement successToast3;

 @AndroidFindBy(uiAutomator =
         "new UiSelector().description(\"Error\\nThis email does not exist.\")")
 private WebElement errorToast1;

 @AndroidFindBy(xpath = "//android.view.View[@content-desc='Error\nThis email does not exist.']")
 private WebElement errorToast2;

 @AndroidFindBy(accessibility = "Error\nThis email does not exist.")
 private WebElement errorToast3;

 @AndroidFindBy(xpath = "//android.view.View[@content-desc='Error\nThis email does not exist.']")
 private WebElement emailErrorMessage1;

 @AndroidFindBy(xpath = "//*[contains(@content-desc, 'This email does not exist')]")
 private WebElement emailErrorMessage2;

 @AndroidFindBy(accessibility = "Error\\nThis email does not exist.")
 private WebElement ErrorMessage;

 @AndroidFindBy(uiAutomator = "new UiSelector().description(\"Error\n" +
         "This email does not exist.\")")
 private WebElement ErrorMessageUi;










}
