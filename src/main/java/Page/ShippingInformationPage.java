package Page;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import lombok.Getter;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import static utilities.Driver.getAppiumDriver;

@Getter
public class ShippingInformationPage {

    public ShippingInformationPage() {
        PageFactory.initElements(new AppiumFieldDecorator(getAppiumDriver()), this);
    }

    @AndroidFindBy(accessibility = "Wishlist")
    private WebElement homePageWhislistIcon;

    @AndroidFindBy(accessibility = "Floral Print Midi Dress\n0 (0  Reviews)\n$100.00")
    private WebElement productOfWhislist;

    @AndroidFindBy(accessibility = "S")
    private WebElement productOfSize;

    @AndroidFindBy(accessibility = "Add To Cart")
    private WebElement productOfAddToCartButton;

    @AndroidFindBy(xpath = "//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.ImageView")
    private WebElement productOfCartButton; //sepet iconu

    @AndroidFindBy(accessibility = "Proceed to Checkout")
    private WebElement proceedToCheckoutButton;

    @AndroidFindBy(accessibility = "Save & Pay")
    private WebElement savePayButton;

    @AndroidFindBy(accessibility = "Delivery")
    private WebElement deliveryButton;

    @AndroidFindBy(accessibility = "Pick Up")
    private WebElement pickUpButton;

    @AndroidFindBy(uiAutomator = "new UiSelector().description(\"Edit\")")
    private WebElement shippinginformationOfEdit;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.ImageView\").instance(1)")
    private WebElement addressToBeEditedClickButton;

    @AndroidFindBy(uiAutomator = "new UiSelector().description(\"Add\")")
    private WebElement shippiingInformatonOfAdd;

    @AndroidFindBy(xpath = "(//*[@class='android.widget.ImageView'])[4]")
    private WebElement shippiingAddressContents;

    @AndroidFindBy(accessibility = "Order Summary")
    private WebElement orderSummary;

    @AndroidFindBy(accessibility = "Subtotal")
    private WebElement subtotal;

    @AndroidFindBy(accessibility = "Tax")
    private WebElement tax;

    @AndroidFindBy(accessibility = "Shipping Charge")
    private WebElement shippingCharge;

    @AndroidFindBy(accessibility = "Discount")
    private WebElement discount;

     @AndroidFindBy(accessibility = "Total")
    private WebElement total;

    @AndroidFindBy(xpath = "(//*[@package='com.wise.querycart'])[25]")
    private WebElement updateAddressButton;



    public WebElement getElement(String elementName) {
        switch (elementName.toLowerCase()) {
            case "productofwhislist":
                return productOfWhislist;
            case "productofsize":
                return productOfSize;
            case "productofaddtocartbutton":
                return productOfAddToCartButton;
            case "productofcartbutton":
                return productOfCartButton;
            case "proceedtocheckoutbutton":
                return proceedToCheckoutButton;
            case "deliverybutton":
                return deliveryButton;
            case "pickupbutton":
                return pickUpButton;
            case "shippinginformationofedit":
                return shippinginformationOfEdit;
            case "addresstobeeditedclickbutton":
                return addressToBeEditedClickButton;
            case "shippiinginformatonofadd":
                return shippiingInformatonOfAdd;
            case "shippiingaddresscontents":
                return shippiingAddressContents;
            case "ordersummary":
                return orderSummary;
            case "subtotal":
                return subtotal;
            case "tax":
                return tax;
            case "shippingcharge":
                return shippingCharge;
            case "discount":
                return discount;
            case "total":
                return total;
            case "homepagewhislisticon":
                return homePageWhislistIcon;
            case "savepaybutton":
                return savePayButton;
            case "updateaddressbutton":
                return updateAddressButton;


            default:
                throw new IllegalArgumentException("Gecersiz element: " + elementName);
        }
    }
}
