package stepdefinitions.full_tst_007;

import Page.HomePage;
import Page.MostPopularPage;
import Page.ShoppingCartPage;
import Page.WishlistPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.openqa.selenium.remote.RemoteWebDriver;
import stepdefinitions.CommonsStepdefinitions;
import utilities.CommonMethod;
import utilities.LoggerHelper;
import utilities.OptionsMet;
import utilities.ReusableMethods;

import javax.sound.midi.InvalidMidiDataException;

import static utilities.Driver.getAppiumDriver;

public class US_027_Stepdefinition {


    CommonsStepdefinitions commonsStepdefinitions = new CommonsStepdefinitions();
    HomePage homePage = new HomePage();
    WishlistPage whishListPage = new WishlistPage();
    MostPopularPage mostPopularPage = new MostPopularPage();
    CommonMethod commonMethod = new CommonMethod();
    ShoppingCartPage shoppingCartPage = new ShoppingCartPage();
    OptionsMet optionsMet = new OptionsMet();


    @Then("sepet ikonunun gorunurlugunu ve aktifligini dogrular")
    public void sepetIkonununGorunurlugunuVeAktifliginiDogrular() {

        commonMethod.logMessageAndAssert("Sepet ikonu görünür durumda.","Sepet ıkonu gorunmuyor.",
                () ->  homePage.getCartButtonBottomBar().isDisplayed());
        commonMethod.logMessageAndAssert("Sepet ikonu aktiftir.","Sepet ikonu aktif degil."
                , () -> homePage.getCartButtonBottomBar().isEnabled());
    }

    @And("Sepet ikonuna tiklar")
    public void sepetIkonunaTiklar() {

        ReusableMethods.wait(3);
        homePage.getCartButtonBottomBar().click();
        LoggerHelper.info("Sepet ikonuna tiklandı.");
    }

    @Then("Sepette urun oldugunu dogrular")
    public void sepetteUrunOldugunuDogrular() {

        homePage.getWishlistButtonBottomBar().click();
        LoggerHelper.info("Wishlist ikonuna tiklandı.");
        whishListPage.getTshirt().click();
        LoggerHelper.info("Tshirte tıklandı.");
        whishListPage.getSize().click();
        LoggerHelper.info("İstenen bedene tiklandı.");
        whishListPage.getAddToCardButton().click();
        LoggerHelper.info("Sepete eklendi");


        commonMethod.logMessageAndAssert("Listede ürün var.",
                "Listede ürün yok.",() -> !mostPopularPage.getAllContent().isEmpty());

        ReusableMethods.wait(1);

    }

    @Then("istenilen bir urunu sepetten siler")
    public void istenilenBirUrunuSepettenSiler() {

        shoppingCartPage.getRemoveButton().click();
        LoggerHelper.info("Wishlistten urun cıkarıldı.");

    }

    @Then("Go to Shopping buton gorunur ve aktif oldugunu dogrular.")
    public void goToShoppingButonGorunurVeAktifOldugunuDogrular() {

        homePage.getCartButtonBottomBar().click();
        LoggerHelper.info("Go to Shopping buton gorunur halde.");
        shoppingCartPage.getGoToShopping().click();
        LoggerHelper.info("Go to Shopping buton aktıftır.");

    }

    @Then("toplam fiyatın gorundugunu dogrular")
    public void toplamFiyatınGorundugunuDogrular() throws InvalidMidiDataException {

        homePage.getWishlistButtonBottomBar().click();
        LoggerHelper.info("Wishlist ikonuna tiklandı.");
        ReusableMethods.wait(3);
        whishListPage.getLaptopBag().click();
        LoggerHelper.info("İstenen ürün olan laptop cantasına tiklandı.");
        ReusableMethods.wait(2);
        whishListPage.getBlack().click();
        LoggerHelper.info("Siyah renge tiklandı.");
        ReusableMethods.dikeyKaydirma((RemoteWebDriver) getAppiumDriver(), 0.8, 0.2, 0.5, 1000);
        whishListPage.getAddToCardButton().click();
        LoggerHelper.info("Sepete eklendi");
        ReusableMethods.wait(2);
        whishListPage.getShopping().click();
        LoggerHelper.info("Sepetikonuna tiklandı.");

        commonMethod.logMessageAndAssert("Toplam fiyat gorunur halde","toplam fiyat gorunmuyor",
                () -> shoppingCartPage.getSubTotal().isDisplayed());

    }

    @Then("Prooceed to Checkout butonu gorunurlugunu dogrular")
    public void prooceedToCheckoutButonuGorunurlugunuDogrular() throws InvalidMidiDataException {

        homePage.getWishlistButtonBottomBar().click();
        LoggerHelper.info("Wishlist ikonuna tiklandı.");
        ReusableMethods.wait(3);
        whishListPage.getLaptopBag().click();
        LoggerHelper.info("İstenen ürün olan laptop cantasına tiklandı.");
        ReusableMethods.wait(2);
        whishListPage.getBlack().click();
        LoggerHelper.info("Siyah renge tiklandı.");
        ReusableMethods.dikeyKaydirma((RemoteWebDriver) getAppiumDriver(), 0.8, 0.2, 0.5, 1000);
        whishListPage.getAddToCardButton().click();
        LoggerHelper.info("Sepete eklendi");
        ReusableMethods.wait(2);
        whishListPage.getShopping().click();
        LoggerHelper.info("Sepet ikonuna tiklandı.");
        ReusableMethods.waitForElementToBeVisible(shoppingCartPage.getProceedButton());

        commonMethod.logMessageAndAssert("Proceed To Button gorunur halde",
                "Proceed To Button gorunur değil.", () -> shoppingCartPage.getProceedButton().isDisplayed());


    }

    @Then("Prooceed to Checkout butonuna tiklandiginda odeme sayfasına yönlendirildigini dogrular")
    public void prooceedToCheckoutButonunaTiklandigindaOdemeSayfasınaYönlendirildiginiDogrular() {

        homePage.getWishlistButtonBottomBar().click();
        LoggerHelper.info("Wishlist ikonuna tiklandı.");
        ReusableMethods.wait(3);
        whishListPage.getLaptopBag().click();
        LoggerHelper.info("İstenen ürün olan laptop cantasına tiklandı.");
        ReusableMethods.wait(2);
        whishListPage.getBlack().click();
        LoggerHelper.info("Siyah renge tiklandı.");
        ReusableMethods.dikeyKaydirma((RemoteWebDriver) getAppiumDriver(), 0.8, 0.2, 0.5, 1000);
        whishListPage.getAddToCardButton().click();
        LoggerHelper.info("Sepete eklendi");
        ReusableMethods.wait(2);
        whishListPage.getShopping().click();
        LoggerHelper.info("Sepetikonuna tiklandı.");
        ReusableMethods.waitForElementToBeVisible(shoppingCartPage.getProceedButton());
        shoppingCartPage.getProceedButton().click();
        LoggerHelper.info("Proceed to butonuna tiklandı.");
        ReusableMethods.wait(2);
        ReusableMethods.dikeyKaydirma((RemoteWebDriver) getAppiumDriver(), 0.8, 0.2, 0.5, 1000);

        commonMethod.logMessageAndAssert("Save&pay butonu gorunur halde",
                "Save&pay Button gorunur değil.", () -> shoppingCartPage.getSavePayButton().isDisplayed());


    }


}
