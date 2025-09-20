package Page;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import lombok.Getter;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import static utilities.Driver.getAppiumDriver;

@Getter

public class ProductDetails {


    public ProductDetails() {

        PageFactory.initElements(new AppiumFieldDecorator(getAppiumDriver()), this);
    }

    //______________________________________________________________ SEMA _________________________________________________________________________

    // -------------------- Locators --------------------

    @AndroidFindBy(xpath = "(//*[@class='android.view.View'])[24]")
    private WebElement Details;

    @AndroidFindBy(xpath = "(//*[@class='android.view.View'])[25]")
    private WebElement Videos;

    @AndroidFindBy(xpath = "(//*[@class='android.view.View'])[26]")
    private WebElement Review;

    @AndroidFindBy(xpath = "(//*[@class='android.view.View'])[27]")
    private WebElement Shipping;

    // -------------------- Step Methods Details--------------------


    @AndroidFindBy(xpath = "(//*[@class='android.view.View'])[29]")
    private WebElement DetailsContent;

    @AndroidFindBy(xpath = "(//*[@class='android.view.View'])[28]")
    private WebElement VideosContent;

    @AndroidFindBy(xpath = "(//*[@class='android.view.View'])[31]")
    private WebElement ReviewContent;

    @AndroidFindBy(xpath = "(//*[@class='android.view.View'])[27]")
    private WebElement ShippingContent;

    //______________________________________________________________ SEMA _________________________________________________________________________
    //---------------------------------------------------------------bahadırkara---------------------------------
    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc=\"Add To Cart\"]")
    private WebElement addtocartbutton;

    @AndroidFindBy(xpath = "(//*[@class='android.widget.ImageView'])[13]")
    private WebElement basketIcon;
    public WebElement getElement(String elementName) {
        switch (elementName.toLowerCase()) {
            case "addtocart":
                return addtocartbutton;
            case "basket":
                return basketIcon;
            default:
                throw new IllegalArgumentException("Invalid element name: " + elementName);
        }
    }

}
