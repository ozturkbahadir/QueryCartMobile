package Page;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import lombok.Getter;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import utilities.ReusableMethods;

import static utilities.Driver.getAppiumDriver;

@Getter
public class PaymentInformationPage {
    public PaymentInformationPage() {

        PageFactory.initElements(new AppiumFieldDecorator(getAppiumDriver()), this);
    }
    //______________________________________________________________bahadırkara _________________________________________________________________________

    // -------------------- Locators --------------------


    @AndroidFindBy(accessibility = "Cash On Delivery")
    private WebElement CashOnDeliveryButton;
    @AndroidFindBy(accessibility = "Credit")
    private WebElement CreditButton;
    @AndroidFindBy(accessibility = "Stripe")
    private WebElement StripeButton;
    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Confirm Order\"]")
    private WebElement ConfirmOrderButton;
    @AndroidFindBy(xpath = "//android.view.View[@resource-id=\"root\"]/android.view.View/android.view.View/android.view.View[2]")
    private WebElement CardNumberBox;
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id=\"confirmBtn\"]")
    private WebElement ConfirmButton;
    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Go to order details\"]")
    private WebElement getToOrderDetailsButton;
    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Go to shopping\"]")
    private WebElement getToOrderShoppingButton;
    @AndroidFindBy (xpath =  "(//*[@class='android.widget.EditText'])[1]")
    private WebElement cardNumber;
    @AndroidFindBy (xpath =  "(//*[@class='android.widget.EditText'])[2]")
    private WebElement cartDate;
    @AndroidFindBy (xpath =  "(//*[@class='android.widget.EditText'])[3]")
    private WebElement cvCode;
    @AndroidFindBy (xpath =  "//android.view.View[@resource-id=\"root\"]/android.view.View/android.view.View/android.view.View[2]/android.widget.EditText[3]")
    private WebElement zipCode;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.ImageView\").instance(1)")
    private WebElement ThankYouForYourOrderMessage;


    //android.view.View[@content-desc="Go to order details"]
    //android.view.View[@content-desc="Go to shopping"]

    //android.view.View[@content-desc="Order History"]






















    public WebElement getElement(String elementName) {
        switch (elementName.toLowerCase()) {
            case "cashondelivery":
                return CashOnDeliveryButton;
            case "credit":
                return CreditButton;
            case "stripe":
                return StripeButton;
            case "confirmorder":
                return ConfirmOrderButton;
            case "confirm":
                return ConfirmButton;
            case "thankyouforyourordermessage":
                return ThankYouForYourOrderMessage;

            default:
                throw new IllegalArgumentException("Invalid element name: " + elementName);
        }
    }

    public void StripeCardIntroduction(String cartNumber, String cardDate, String cvcCode, String zipCodde) {

        getCardNumberBox().click();
        ReusableMethods.wait(5);
        getCardNumber().sendKeys(cartNumber);
        ReusableMethods.wait(1);
        getCartDate().sendKeys(cardDate);
        ReusableMethods.wait(1);
        getCvCode().sendKeys(cvcCode);
        ReusableMethods.wait(3);
        getZipCode().sendKeys(zipCodde);
        ReusableMethods.wait(1);
    }
}
