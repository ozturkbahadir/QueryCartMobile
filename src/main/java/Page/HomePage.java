package Page;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import lombok.Getter;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

import static utilities.Driver.getAppiumDriver;

@Getter
public class HomePage {

    public HomePage() {

        PageFactory.initElements(new AppiumFieldDecorator(getAppiumDriver()), this);
    }

    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc=\"Home\"]")
    private WebElement homeButtonBottomBar;

    @AndroidFindBy(accessibility = "Category")
    private WebElement categoryButtonBottomBar;

    @AndroidFindBy(xpath = "(//*[@class='android.widget.ImageView'])[19]")
    private WebElement cartButtonBottomBar;

    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc=\"Wishlist\"]")
    private WebElement wishlistButtonBottomBar;

    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc=\"Profile\"]")
    private WebElement profileButtonBottomBar;

    @AndroidFindBy(xpath = "(//*[@class='android.widget.ImageView'])[2]")
    private WebElement homePageSearchIkon;

    @AndroidFindBy(xpath = "//*[@class='android.widget.EditText']")
    private WebElement searchBox;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Search Results']")
    private WebElement searchResults;

    @AndroidFindBy(xpath = "(//*[@class='android.view.View'])[17]")
    private WebElement mostPopular;

    @AndroidFindBy(xpath = "(//*[@class='android.view.View'])[18]")
    private WebElement seeAll;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.view.View\").instance(8)")
    private List<WebElement> allContent;

    //______________________________________________________________ SEMA _________________________________________________________________________

    // --------------------Product  Locators --------------------

    @AndroidFindBy(xpath = "(//*[@class='android.view.View'])[19]")
    private WebElement productBoxOne;   // İLK CLİCK YAPILACAK OLAN

    @AndroidFindBy(xpath = "(//*[@class='android.view.View'])[6]")
    private WebElement productBox;

    @AndroidFindBy(xpath = "(//*[@class='android.view.View'])[9]")
    private WebElement productName;

    @AndroidFindBy(xpath = "(//*[@class='android.view.View'])[10]")
    private WebElement productPrice;

    // ------------------------ Body and Custom------------------------

    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"S\"]")
    private WebElement sizeS;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"M\"]")
    private WebElement sizeM;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"L\"]")
    private WebElement sizeL;

    @AndroidFindBy(xpath = "//android.widget.ScrollView/android.widget.ImageView[2]")
    private WebElement quantityIncreaseButton;

    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc='quantity']")
    private WebElement quantityText;

    // ------------------------ Basket ------------------------

    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc=\"Add To Cart\"]")
    private WebElement addToCartButton;

    //______________________________________________________________ SEMA _________________________________________________________________________

    //----Serat----
    @AndroidFindBy(xpath = "//*[@content-desc='Popular Brands']")
    private WebElement popularBrandsTitle;

    @AndroidFindBy(xpath = "//*[@content-desc='Blossom Boutique']")
    private WebElement blossomBoutiqueBrand;

    @AndroidFindBy(xpath = "//*[@content-desc='Adidas']")
    private WebElement adidasBrand;

    //-------Ceren
    @AndroidFindBy(accessibility = "Profile")
    private WebElement profileButtonBottomNavBar;

    //---------------------------BAHADIR KARA-------------------------------
    @AndroidFindBy(xpath = "(//*[@class='android.widget.ImageView'])[1]")
    private WebElement homePageLogo;

    @AndroidFindBy(xpath = "(//*[@class='android.widget.ImageView'])[3]")
    private WebElement favoriteIconOnProduct;

    @AndroidFindBy(xpath = "(//*[@class='android.view.View'])[5]")
    private WebElement windowOfProduct;


    public WebElement getElement(String elementName) {
        switch (elementName.toLowerCase()) {
            case "homebutton":
                return homeButtonBottomBar;
            case "categorybutton":
                return categoryButtonBottomBar;
            case "cartbutton":
                return cartButtonBottomBar;
            case "wishlistbutton":
                return wishlistButtonBottomBar;
            case "profilebutton":
                return profileButtonBottomBar;
            case "searchicon":
                return homePageSearchIkon;
            case "searchbox":
                return searchBox;
            case "searchresults":
                return searchResults;
            case "mostpopular":
                return mostPopular;
            case "seeall":
                return seeAll;
            case "profilebuttonbottomnavbar":
                return profileButtonBottomNavBar;
            case "homepagelogo":
                return homePageLogo;

            default:
                throw new IllegalArgumentException("Gecersiz Element: " + elementName);
        }
    }
}
