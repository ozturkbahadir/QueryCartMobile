package Page;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import lombok.Getter;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

import static utilities.Driver.getAppiumDriver;

@Getter
public class WishlistPage {

    public WishlistPage() {

        PageFactory.initElements(new AppiumFieldDecorator(getAppiumDriver()), this);
    }

    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Wishlist']")
    private WebElement wishlistText;

    @AndroidFindBy (xpath = "(//*[@class='android.view.View'])[14]")
    private WebElement WLUrunVarMi;

    @AndroidFindBy (xpath = "new UiSelector().className(\"android.view.View\").instance(3)")
    private List<WebElement> WLProducts;

    //______________________________________________________________ SEMA _________________________________________________________________________

    // -------------------- Locators --------------------


    @AndroidFindBy(xpath = "(//*[@class='android.widget.ImageView'])[3]")
    private WebElement wishlistButtonOne;  // ANA EKRANDAKİ WİSHLİST

    @AndroidFindBy(xpath = "(//*[@class='android.widget.ImageView'])[22]")
    private WebElement wishlistButton;  // NAVBARDAKİ LOCATE

    @AndroidFindBy(xpath = "(//*[@class='android.view.View'])[9]")
    private WebElement navigateToWishlist;  // FAVORİLERE EKLENEN ÜRÜN

    @AndroidFindBy(xpath = "(//*[@class='android.view.View'])[8]")
    private WebElement WishlistProductList;  //   EKLENEN ÜRÜNLER


    //______________________________________________________________ SEMA _________________________________________________________________________


    @AndroidFindBy (uiAutomator = "new UiSelector().className(\"android.widget.ImageView\").instance(23)")
    private WebElement removeWL;

    @AndroidFindBy (xpath = "(//*[@class='android.view.View'])[14]")
    private WebElement tshirt;

    @AndroidFindBy ( uiAutomator = "new UiSelector().className(\"android.widget.ImageView\").instance(12)")
    private WebElement shopping;

    @AndroidFindBy (xpath = "(//*[@class='android.view.View'])[10]")
    private WebElement laptopBag;

    @AndroidFindBy (uiAutomator = "new UiSelector().description(\"Black\")")
    private WebElement black;

    @AndroidFindBy (xpath = "(//*[@class='android.widget.ImageView'])[11]")
    private  WebElement addToCardButton;


    @AndroidFindBy (xpath = "(//*[@class='android.view.View'])[19]")
    private WebElement size;


    @AndroidFindBy (uiAutomator = "new UiSelector().description(\"(3  Products Found)\")")
    private WebElement controlProducts;

    @AndroidFindBy (xpath = "(//*[@package='com.wise.querycart'])[13]")
    private WebElement ProductsWl;


    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc, '$')]")
    private List<WebElement> WLP;

    @AndroidFindBy (xpath =  "(//*[@class='android.view.View'])[7]")
    private WebElement productsFoundText;





}
