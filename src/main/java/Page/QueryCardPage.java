package Page;


import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import lombok.Getter;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

import static utilities.Driver.getAppiumDriver;

@Getter
public class QueryCardPage {
    public QueryCardPage() {
        PageFactory.initElements(new AppiumFieldDecorator(getAppiumDriver()), this);

    }

    @AndroidFindBy(xpath = "(//android.widget.ImageView[1])[1]")
    private WebElement queryCardLogoElement;

    @AndroidFindBy(xpath = "(//android.widget.ImageView[1])[2]")
    private WebElement searchBoxElement;

    @AndroidFindBy(uiAutomator = "new UiSelector().description(\"Sign In\").instance(1)")
    private WebElement signInLoginButton;

    @AndroidFindBy(uiAutomator = "new UiSelector().description(\"Sign In\")")
    private WebElement signInButton;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.EditText\").instance(0)")
    private WebElement phoneAndEmailTextBox;

    @AndroidFindBy(xpath = "//*[@content-desc='*Use Email Instead']")
    private WebElement useEmailInsteadButton;

    @AndroidFindBy(accessibility = "See All")
    private WebElement seeAllIconElement;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.EditText\").instance(1)")
    private WebElement passwordTextBox;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.ImageView\").instance(2)")
    private WebElement rememberMeCheckBox;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.view.View\").instance(4)")
    private WebElement addWishListToast;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.view.View\").instance(9)")
    private List<WebElement> categories;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.EditText\")")
    private WebElement forgotPssPhoneBox;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.EditText\").instance(0)")
    private WebElement newPasswordBox;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.EditText\").instance(1)")
    private WebElement confirmPasswordBox;

    @AndroidFindBy(xpath = "(//*[@class='android.view.View'])[7]")
    private WebElement emailTextInProfile;

    //-----------------------------
    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Remember me\"]")
    private WebElement rememberMeWriting;

    @AndroidFindBy(xpath = "(//*[@class='android.view.View'])[13]")
    private WebElement forgotPasswordWriting;

    @AndroidFindBy(uiAutomator = "new UiSelector().description(\"Sign Up\")") //signInden sıgnUpa geciş
    private WebElement SinginINSignup;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Let's create your account\"]")
    private WebElement letsCreateAccountWriting;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Sign in to continue shopping\"]") // dogrulama için
    private WebElement sigIntoContinueShooping;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.ImageView\").instance(2)")
    private WebElement rememberClickBox;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Error\n" +
            "Invalid credentials or you are blocked\"]")  //hatalı giriş mesajı
    private WebElement errorMesaj;

    @AndroidFindBy(xpath = "(//*[@class='android.widget.EditText'])[1]")
    private WebElement emailBox;

    @AndroidFindBy(xpath = "(//*[@class='android.widget.EditText'])[2]")
    private WebElement passwordBox;

    @AndroidFindBy(uiAutomator = "new UiSelector().description(\"Sign In\").instance(1)") //2. giris kutusu
    private WebElement singInTextBox2;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"*Use Email Instead\"]") //email box'a gecis
    private WebElement useEmailInstead;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Success\n" +
            "Login Successfully.\"]")
    private WebElement succesWrite;


    public WebElement getElement(String elementName) {
        switch (elementName.toLowerCase()) {

            case "signinbutton":
                return signInButton;
            case "signinloginbutton":
                return signInLoginButton;
            case "querycardlogoelement":
                return queryCardLogoElement;


            default:
                throw new IllegalArgumentException("Gecersiz Element: " + elementName);
        }
    }

}






