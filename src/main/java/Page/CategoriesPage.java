package Page;

import io.appium.java_client.pagefactory.AndroidBy;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import lombok.Getter;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import static utilities.Driver.getAppiumDriver;

@Getter
public class CategoriesPage {

    public CategoriesPage() {

        PageFactory.initElements(new AppiumFieldDecorator(getAppiumDriver()), this);
    }
    // --------------------NESLIHAN---------------------------------------------

    @AndroidFindBy(accessibility = "Categories")
    private WebElement categoriesText;


    @AndroidFindBy(uiAutomator = "AppiumBy.accessibilityId(\"Categories\")")
    public WebElement category;

    @AndroidFindBy(accessibility = "Men T-Shirt")
    private WebElement MenTshirts;


    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc,'Golf Mens 2023 Ultimate365')]")
    private WebElement menPoloTshirt;

    @AndroidFindBy(accessibility = "M")
    private WebElement menPoloMSize;

    @AndroidFindBy(accessibility = "Add To Cart")
    private WebElement AddToCartt;



    @AndroidFindBy(uiAutomator = "new UiSelector().description(\"Success Product added to cart\")")
    public WebElement successMessage;

    @AndroidBy(uiAutomator = "new UiSelector().className(\"android.widget.ImageView\").instance(17)")
    private WebElement TShirtLikeButton;


    @AndroidFindBy(accessibility = "(5 Products Found)")
    private WebElement MenTshirtProducktText;


    @AndroidFindBy(xpath = "//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.ImageView")
    private WebElement AddCartButton;

    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc, 'Golf Mens 2023')]")
    private WebElement productInCart;

    @AndroidBy(uiAutomator = "new UiSelector().description(\"Categories\")")
    private WebElement CategoriesText;

    @AndroidBy(uiAutomator = "new UiSelector().description(\"Men Boots\")")
    private WebElement MenBoots;

    @AndroidBy(uiAutomator = "new UiSelector().description(\"Women\")")
    private WebElement Women;

    @AndroidBy(uiAutomator = "new UiSelector().description(\"Women Watch\")")
    private WebElement WomanWatch;


    @AndroidBy(uiAutomator = "new UiSelector().description(\"Juniors Bags\")")
    private WebElement JuniorsBags;


    @AndroidBy(xpath = "(//*[@class='android.view.View'])[14]")
    private WebElement MenTshirt;


    @AndroidBy(xpath = "(//*[@class='android.view.View'])[18]")
    private WebElement MenTshirtSize;

    @AndroidBy(xpath = "(//*[@class='android.view.View'])[21]")
    private WebElement MenShirtsColor;


    @AndroidBy(uiAutomator = "new UiSelector().description(\"Add To Cart\")")
    private WebElement AddToCart;

    @AndroidBy(xpath = "(//*[@class='android.view.View'])[6]")
    private WebElement SuccessMessage;
    // --------------------NESLIHAN---------------------------------------------

// -----------------------AHMET FURKAN----------------------------------
/*
    @AndroidFindBy(uiAutomator = "new UiSelector().description(\"Success\n" +
            "Product added to cart\")")
    private WebElement SuccessMessage;

    @AndroidFindBy(xpath = "(//*[@class='android.view.View'])[14]")
    private WebElement MenTshirt;

 */

    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Men\"]")
    private WebElement CategoriesMan;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Juniors\"]")
    private WebElement CategoriesJunior;

    @AndroidFindBy(xpath = "//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.ImageView\n")
    private WebElement FilterPart;


    @AndroidFindBy(uiAutomator = "//new UiSelector().description(\"color\")")
    private WebElement colorRenk;



    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc=\"Sort By\"]\n")
    private WebElement SortBy;

    @AndroidFindBy(xpath = "//android.widget.RadioButton[@content-desc=\"Newest\"]")
    private WebElement Newest;
    @AndroidFindBy(uiAutomator = "new UiSelector().description(\"Men's Athletic Cushioned Quarter Socks with Arch Compression (6 Pairs)\n" +
            "0 (0  Reviews)\n" +
            "$12.00\")")
    private WebElement MenAthleticQuartersocks;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"M\"]")
    private WebElement SizeM;

    @AndroidFindBy(uiAutomator = "new UiSelector().description(\"Add To Cart\")")
    private WebElement AddtoCart1;

    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc=\"Add To Cart\"]")
    private WebElement AddtoCartButton;


    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Categories\"]")
    private WebElement Categories; // Men kategorisi görünür dogrulamak icin.

    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Men Clothing\"]")
    private WebElement MenClothing;

    @AndroidFindBy(uiAutomator = "new UiSelector().description(\"Waterproof Raincoat\n" +
            "0 (0  Reviews)\n" +
            "$100.00\")")
    private WebElement LastProductRaincoat;


    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc=\"Brands\"]")
    private WebElement Brands;

    @AndroidFindBy(xpath = "//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[2]/android.widget.ImageView[3]")
    private WebElement UrbanCasuals;

    @AndroidFindBy(xpath = "//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.widget.ImageView\n")
    private WebElement FilterSortingExit; // carpıya tıklayıp filterdan cıkma

    @AndroidFindBy(uiAutomator = "new UiSelector().description(\"Classic Cotton T-Shirt\n" +
            "0 (0  Reviews)\n" +
            "$20.00\")")
    private WebElement ClassicCotonTshirt;

    @AndroidFindBy(uiAutomator = "new UiSelector().description(\"S\")")
    private WebElement SizeS;

    @AndroidFindBy(uiAutomator = "new UiSelector().description(\"Black\")")
    private WebElement BlackColor;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.ImageView\").instance(9)")
    private WebElement UrunSayısınıArtırma; // birden fazla ürün almak icin tıklanan simge

    @AndroidFindBy(xpath = "(//*[@class='android.view.View'])[14]")
    private WebElement Junior;

    @AndroidFindBy(xpath = "(//*[@class='android.view.View'])[10]")
    private WebElement MickeyMouseProduct;



    @AndroidFindBy(uiAutomator = "new UiSelector().description(\"Juniors Clothing\")")
    private WebElement JuniorClothing;

    @AndroidFindBy(xpath = "(//*[@class='android.widget.ImageView'])[4]")
    private WebElement Color;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.ImageView\").instance(4)")
    private WebElement Blue;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.ImageView\").instance(5))")
    private WebElement red;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.ImageView\").instance(10)")
    private WebElement white;

    @AndroidFindBy(uiAutomator = "new UiSelector().description(\"(5-6 Years) Disney Mickey Mouse Pyjamas Boys T-shirt Shorts Set\n" +
            "0 (0  Reviews)\n" +
            "$15.00\")")
    private WebElement mickeyMouse;



    @AndroidFindBy(accessibility = "Blue")
    private WebElement Blue1;


    @AndroidFindBy(accessibility = "US Polo Assn Girls Dress\\n0 (0  Reviews)\\n$75.00")
    private WebElement JuniorFavoriteClothes1;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.ImageView\").instance(32)")
    private WebElement JuniorFavoriteClothes2;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.ImageView\").instance(0)")
    private WebElement filterCarpıTıkla;

    @AndroidFindBy(uiAutomator = "new UiSelector().description(\"Add\n" +
            "Added to Wishlist\")")
    private WebElement addToWishList;


    // -------------------------------AHMET FURKAN--------------------------------


    // --------------------- ANIL ----------------------------- //


    @AndroidFindBy(accessibility = "Men")
    private WebElement menCategory;

    @AndroidFindBy(accessibility = "Women")
    private WebElement womenCategory;

    @AndroidFindBy(accessibility = "Juniors")
    private WebElement juniorsCategory;

    @AndroidFindBy(xpath = "(//*[@class='android.view.View'])[6]")
    private WebElement allCategories;


    public WebElement getElement(String elementName) {
        switch (elementName.toLowerCase()) {
            case "men":
                return menCategory;
            case "women":
                return womenCategory;
            case "juniors":
                return juniorsCategory;

            default:
                throw new IllegalArgumentException("Gecersiz Element: " + elementName);
        }
    }
}
