package stepdefinitions.full_tst_011;

import Page.WishlistPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import utilities.CommonMethod;
import utilities.LoggerHelper;

import java.util.List;

public class US_11_Stepdefinition {

    WishlistPage wishlistPage = new WishlistPage();
    private WebDriver driver = new ChromeDriver();
    CommonMethod commonMethod = new  CommonMethod();


    //______________________________________________________________ SEMA -011_________________________________________________________________________


    // İLK BUTON
    @Then("ilk wishlist butonu görünür ve tıklanabilir olmalıdır")
    public void ilkWishlistButonuGorunurVeTiklanabilirOlmalidir() {
        WebElement firstButton = wishlistPage.getWishlistButtonOne();
        commonMethod.loggerMessageAndAssert("İlk wishlist butonu görünür ve tıklanabilir durumdadır","İlk wishlist butonu görünür ve tıklanabilir durumda değildir",firstButton.isDisplayed());
        commonMethod.loggerMessageAndAssert("İlk wishlist butonu görünür ve tıklanabilir durumdadır","İlk wishlist butonu görünür ve tıklanabilir durumda değildir",firstButton.isEnabled());

    }

    @And("kullanıcı ilk wishlist butonuna tıklar")
    public void kullaniciIlkWishlistButonunaTiklar() {
        wishlistPage.getWishlistButtonOne().click();
        LoggerHelper.info("Kullanıcı tarafından ilk wishlist butonuna tıklandı");
    }


    // İKİNCİ BUTON
    @Then("ikinci wishlist butonu görünür ve tıklanabilir olmalıdır")
    public void ikinciWishlistButonuGorunurVeTiklanabilirOlmalidir() {
        WebElement secondButton = wishlistPage.getWishlistButton();
        commonMethod.loggerMessageAndAssert("İkinci wishlist butonu görünür ve tıklanabilir durumdadır","İkinci wishlist butonu görünür ve tıklanabilir durumdadır",secondButton.isDisplayed());
        commonMethod.loggerMessageAndAssert("İkinci wishlist butonu görünür ve tıklanabilir durumdadır","İkinci wishlist butonu görünür ve tıklanabilir durumdadır",secondButton.isEnabled());

    }

    @And("kullanıcı ikinci wishlist butonuna tıklar")
    public void kullaniciIkinciWishlistButonunaTiklar() {
        wishlistPage.getWishlistButton().click();
        LoggerHelper.info("Kullanıcı tarafından ikinci wishlist butonuna tıklandı");
    }


    //  Wishlist sayfasına geçiş
    @Then("kullanıcı wishlist sayfasına gider")
    public void kullaniciWishlistSayfasinaGider() {
        wishlistPage.getNavigateToWishlist();
        LoggerHelper.info("Kullanıcı tarafından wishlist sayfasına gidildi");
    }


    // Doğrulama
    @And("eklenen ürünler wishlist sayfasında görünmelidir")
    public void eklenenUrunlerWishlistSayfasindaGorunmelidir() {
        List<WebElement> wishlistItems = driver.findElements(By.xpath("(//*[@class='android.view.View'])[8]"));
        Assert.assertTrue("Wishlist'te ürün görünmüyor!", wishlistPage.getWishlistProductList().isDisplayed());
        LoggerHelper.info("Kullanıcı tarafından eklenen ürünler wishlist sayfasında görüntülenir");
    }


}
