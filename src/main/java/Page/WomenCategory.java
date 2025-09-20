package Page;

import io.appium.java_client.pagefactory.AndroidBy;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import lombok.Getter;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import static utilities.Driver.getAppiumDriver;

@Getter
public class WomenCategory {

    public WomenCategory() {

        PageFactory.initElements(new AppiumFieldDecorator(getAppiumDriver()), this);
    }

    @AndroidFindBy(accessibility = "Categories")
    private WebElement categoriesText;

    @AndroidFindBy(accessibility = "Women")
    private WebElement WomenCategoryButton;

    @AndroidFindBy(uiAutomator = "new UiSelector().description(\"Women\")")
    private WebElement womenCategoryButton2;

    @AndroidFindBy(uiAutomator = "new UiSelector().description(\"Women\")")
    private WebElement UiWomenCategoryButton;


    @AndroidFindBy(accessibility = "Women Clothing")
    private WebElement womenClothing;

    @AndroidFindBy(accessibility = "Women Casual Shoes")
    private WebElement WomenShoesButton;

    @AndroidFindBy(accessibility = "Women Accessories")
    private WebElement WomenAccessories;

    @AndroidFindBy(accessibility = "Women Casual Shoes")
    private WebElement WomenCasualShoes;

    @AndroidFindBy(uiAutomator = "new UiSelector().description(\"Casual Women Shoes\n" +
            "0 (0  Reviews)\n" +
            "$250.00\")")
    private WebElement PinkCasualShoes;

    @AndroidFindBy(uiAutomator = "new UiSelector().description(\"White\")")
    private WebElement WhiteColorButton;


    @AndroidFindBy(uiAutomator = "new UiSelector().description(\"Add To Cart\")")
    private WebElement AddToCardButton;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='Add To Cart']")
    private WebElement addToCartButtonXP;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Add To Cart\")")
    private WebElement addToCartButtonText;

    @AndroidFindBy(xpath = "//*[@text='Add To Cart']")
    private WebElement addToCartButtonXP2;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.ImageView\").instance(10)")
    private WebElement addToCartButton12;

    @AndroidFindBy(xpath = "(//*[@class='android.widget.ImageView'])[13]\n")
    private WebElement addToCartButton13;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.ImageView\").clickable(true)")
    private WebElement addToCartButton14;


    @AndroidFindBy(uiAutomator = "new UiSelector().description(\"Success\n" +
            "Product added to cart\")")
    private WebElement AddToCardSuccessMessage;


    @AndroidFindBy(uiAutomator = "new UiSelector().descriptionContains(\"Add To Cart\")")
    private WebElement addToCartDynamic;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.ImageView\").instance(10)")
    private WebElement ShoppingCartButtonu;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.ImageView\").instance(6)")
    private WebElement addToCartIcon;

    @AndroidFindBy(xpath = "//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.ImageView")
    private WebElement AdddCartIconXp;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Casual Women Shoes\n" +
            "White\n" +
            "$250.00\n" +
            "1\"]")
    private WebElement PinkCasualShoesAddToCard;


    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc=\"Wishlist\"]")
    private WebElement Wishlist1;

    @AndroidFindBy(accessibility = "Wishlist")
    private WebElement wishlist2;

    @AndroidFindBy(uiAutomator = "new UiSelector().description(\"Add\n" +
            "Added to Wishlist\")")
    private WebElement FavoriteSuccessMessage;

    @AndroidFindBy(uiAutomator = "new UiSelector().description(\"Casual Women Shoes\n" +
            "0 (0  Reviews)\n" +
            "$250.00\")")
    private WebElement WishListCasualPinkShoes;


    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.ImageView\").instance(2)")
    private WebElement FilterIconsButton;

    @AndroidFindBy(accessibility = "Sort By")
    private WebElement filterSortByButton;

    @AndroidFindBy(accessibility = "Brands")
    private WebElement filterBrandButton;

    @AndroidFindBy(accessibility = "color")
    private WebElement filterColorButton;

    @AndroidFindBy(accessibility = "Newest")
    private WebElement filterNewestButton;

    @AndroidFindBy(uiAutomator = "new UiSelector().description(\"Sort By\")")
    private WebElement ShortByButton;


    @AndroidFindBy(accessibility = "(12 Products Found)")
    private WebElement filterShortByNewestProducts;

    @AndroidFindBy(uiAutomator = "new UiSelector().description(\"(12 Products Found)\")")
    private WebElement filterShortByNewestProducts1;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc='(12 Products Found)']")
    private WebElement filterShortByNewestProducts2;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc='(12 Products Found)']")
    private WebElement productsFoundText;

    @AndroidFindBy(xpath = "(//android.view.View[@content-desc='(12 Products Found)'])[1]")
    private WebElement productsFoundText2;

    @AndroidFindBy(uiAutomator = "new UiSelector().description(\"Brands\")")
    private WebElement BrandsButton;

    @AndroidFindBy(uiAutomator = "new UiSelector().description(\"Vans\")")
    private WebElement VansSelectFilter;


    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.ImageView\").instance(12)")
    private WebElement BlueColorButton;


    @AndroidFindBy(xpath = "//android.view.View[@content-desc='(3 Products Found)']")
    private WebElement CasualShoesproductsFoundLabel;

    @AndroidFindBy(uiAutomator = "new UiSelector().description(\"(3 Products Found)\")")
    private WebElement CasualShoesproductsFoundLabel1;


    @AndroidBy(uiAutomator = "new UiSelector().description(\"Category\")")
    private WebElement BoydCategoryButton;

    @AndroidBy(uiAutomator = "new UiSelector().className(\"android.widget.ImageView\").instance(3)")
    private WebElement WomenArrow;


    @AndroidBy(uiAutomator = "new UiSelector().description(\"Women\")")
    private WebElement WomenPage;

    @AndroidBy(uiAutomator = "new UiSelector().description(\"Dr. Martens 1460 Smooth Leather Boots\n" +
            "0 (0  Reviews)\n" +
            "$200.00\")")
    private WebElement DrMartensBoots;

    @AndroidBy(uiAutomator = "new UiSelector().className(\"android.widget.ImageView\").instance(24)")
    private WebElement DrMartensFavoriteButton;


    @AndroidBy(uiAutomator = "new UiSelector().description(\"Black\")")
    private WebElement DrMartensBlackColorButton;


    @AndroidBy(uiAutomator = "new UiSelector().description(\"Proceed to Checkout\")")
    private WebElement ProceedToCheckoutButton;

    @AndroidBy(uiAutomator = "new UiSelector().description(\"Wishlist\")")
    private WebElement WishListButton;

    @AndroidBy(uiAutomator = "new UiSelector().description(\"(1  Products Found)\")")
    private WebElement WishListVisibleProduct;

    @AndroidBy(uiAutomator = "new UiSelector().className(\"android.widget.ImageView\").instance(2)")
    private WebElement FilterButton;

    @AndroidBy(uiAutomator = "new UiSelector().className(\"android.widget.ScrollView\")")
    private WebElement AllFilterVisible;


}
