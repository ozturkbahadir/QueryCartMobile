package stepdefinitions.full_tst_008;

import Page.CategoriesPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import utilities.CommonMethod;
import utilities.Driver;
import utilities.LoggerHelper;
import utilities.ReusableMethods;

import java.time.Duration;
import java.util.Collections;

import static org.junit.Assert.assertTrue;


public class US_04_Stepdefinition {

    CategoriesPage categoriesPage = new CategoriesPage();
    CommonMethod commonMethod = new CommonMethod();


    @Given("Kullanici ana sayfada oldugunu dogrular")
    public void kullanici_ana_sayfada_oldugunu_dogrular() {
        ReusableMethods.wait(2);

        commonMethod.loggerMessageAndAssert("Kullanici ana sayfada oldugunu dogruladi",
                "Kullanici ana sayfada oldugunu dogrulayamadi", categoriesPage.getCategoriesText().isDisplayed());

        assertTrue(categoriesPage.getCategoriesText().isDisplayed());
        ReusableMethods.wait(2);
    }


    @When("Kullanici {string} bölümünü görmek icin  kaydirir")
    public void kullanici_bolumunu_gormek_icin_kaydirir(String kategori) {
        ReusableMethods.scrollWithUiScrollable(kategori);
        LoggerHelper.info("Kullanici kategori bolumunu gormek icin kaydirdi");
        ReusableMethods.wait(2);

    }

    @Then("Kullanici {string} baslıgının görünür oldugunu dogrular")
    public void kullanici_basliginin_gorunur_oldugunu_dogrular(String string) {

        commonMethod.loggerMessageAndAssert("Kullanici categories basligini gorunur oldugunu dogruladi",
                "Kullanici categories basligini gorunur oldugunu dogrulamadi", categoriesPage.getCategoriesText().isDisplayed());
        Assert.assertTrue(categoriesPage.getCategoriesText().isDisplayed());
        ReusableMethods.wait(2);

    }

    @Then("Kullanici {string} gibi kategori isimlerinin göründügünü dogrular")
    public void kullanici_kategori_isimlerinin_gorundugunu_dogrular(String string) {
        commonMethod.loggerMessageAndAssert("Kullanici Men Tshirt gibi kategori isimlerinin gorundugunu dogruladi",
                "Kullanici Men Tshirt gibi kategori isimlerinin gorundugunu dogrulamadi", categoriesPage.getMenTshirts().isDisplayed());
        Assert.assertTrue(categoriesPage.getMenTshirts().isDisplayed());
        ReusableMethods.wait(2);

    }


    @When("Kullanici {string} secenegine tiklar")
    public void kullanici_secenegine_tiklar(String string) {

        categoriesPage.getMenTshirts().click();
        LoggerHelper.info("Kullanici Men Tshirt secenegine tikladi");
        ReusableMethods.wait(2);

    }

    @Then("Kullanici {string} kategorisindeki ürünlerin listelendigini dogrular")
    public void kullanici_kategorisindeki_urunlerin_listelendigini_dogrular(String string) {

        commonMethod.loggerMessageAndAssert("Kullanici Men Tshirt kategorisindeki urunlerin listelendigini dogruladi",
                "Kullanici Men Thirts kategorisindeki urunlerin listelendigini dogrulamadi", categoriesPage.getMenTshirtProducktText().isDisplayed());
        Assert.assertTrue(categoriesPage.getMenTshirtProducktText().isDisplayed());
        ReusableMethods.wait(2);


    }

    @When("Kullanici {string} kategorisinden bir ürün secer")
    public void kullanici_kategorisinden_bir_urun_secer(String string) {
        ReusableMethods.scrollWithUiScrollable("Golf Mens 2023");
        ReusableMethods.wait(2);
        categoriesPage.getMenPoloTshirt().click();
        LoggerHelper.info("Kullanici Men Tshirts kategorisinden bir urun secti");

    }

    @When("Kullanici secilen ürünü sepete ekler")
    public void kullaniciSecilenÜrünüSepeteEkler() {

        categoriesPage.getMenPoloMSize().click();
        LoggerHelper.info("Kullanici Polo Men Tshirt urunune tikladi");
        ReusableMethods.wait(2);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), 600, 1800));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), 600, 1000));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        Driver.getAppiumDriver().perform(Collections.singletonList(swipe));


        ReusableMethods.wait(2);
        categoriesPage.getAddToCartt().click();
        LoggerHelper.info("Kullanici secilen urunu sepete ekledi");
        ReusableMethods.wait(2);
    }


    @Then("Kullanici ürünün basarıyla sepete eklendigini dogrular")
    public void kullanici_urunun_basariyla_sepete_eklendigini_dogrular() {
        ReusableMethods.wait(2);

        categoriesPage.getAddCartButton().click();
        LoggerHelper.info("Kullanici sepet ikonuna tikladi");
        ReusableMethods.wait(2);

        commonMethod.loggerMessageAndAssert("Kullanici urunun basariyla sepete eklendigini dogruladi",
                "Kullanici urunun basariyla sepete eklenmedigini dogruladi", categoriesPage.getProductInCart().isDisplayed());

        Assert.assertTrue(categoriesPage.getProductInCart().isDisplayed());

        ReusableMethods.wait(3);


    }



}