package stepdefinitions.full_tst_001;

import Page.CategoriesPage;
import Page.QueryCardPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.interactions.Actions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import stepdefinitions.CommonsStepdefinitions;
import utilities.CommonMethod;
import utilities.LoggerHelper;
import utilities.OptionsMet;
import utilities.ReusableMethods;

import javax.sound.midi.InvalidMidiDataException;

import static utilities.Driver.getAppiumDriver;

public class US_014_Stepdefinition {


    private static final Logger logger = LoggerFactory.getLogger(US_014_Stepdefinition.class);
    QueryCardPage queryCardPage = new QueryCardPage();
    Actions actions = new Actions(getAppiumDriver());
    OptionsMet optionsMet = new OptionsMet();

    CommonsStepdefinitions commonsStepdefinitions = new CommonsStepdefinitions();
    CommonMethod commonMethod = new CommonMethod();
    CategoriesPage categoriesPage = new CategoriesPage();
    ReusableMethods reusableMethods;


    // US 14 TC 01

    @When("Browse by categories kısmından juniors kısmına ulaşmak icin ekranı kaydırır {int}, {int}, {int}, {int}")
    public void browse_by_categories_kısmından_juniors_kısmına_ulaşmak_icin_ekranı_kaydırır(Integer x, Integer y, Integer endX, Integer endY) throws InvalidMidiDataException {

        ReusableMethods.wait(2);
        for (int i = 0; i < 13; i++) { // 9 kez kaydır
            ReusableMethods.wait(2); // Kaydırmadan önce bekle
            OptionsMet.swipe(x, y, endX, endY); // Swipe hareketi
            ReusableMethods.wait(1); // Sonra bekle
            LoggerHelper.info("Ekran uygun koordinatlar eşliğinde girildi ve ekran sola dogru kaydırıldı.");
        }

/*
        ReusableMethods.wait(2);
        for (int i = 0; i < 9; i++) {
            ReusableMethods.wait(2);
            // Ekran boyutlarını al
            Dimension size = getAppiumDriver().manage().window().getSize();

            // Başlangıç noktası: Ekranın sağ tarafı (90%)
            int startX = (int) (size.width * 0.9);
            // Başlangıç Y'si: Ekranın dikey ortası
            int startY = size.height / 2;

            // Bitiş noktası: Ekranın sol tarafı (10%)
            int endXNew = (int) (size.width * 0.1);
            // Bitiş Y'si aynı kalıyor (yatay kaydırma olduğu için)

            // Sağdan sola kaydırma işlemi
            OptionsMet.swipe(startX, startY, endXNew, startY);
            ReusableMethods.wait(1);
        }

 */
    }

    @When("Kullanıcı Junior kısmına tıklar.")
    public void kullanıcı_junior_kısmına_tıklar() {
        categoriesPage.getJunior().click();
        LoggerHelper.info("Junior görseline tıklandı");
        ReusableMethods.wait(1);
    }

    @When("Kullanıcı Mickey Mouse ürününe tıklar")
    public void kullanıcı_mickey_mouse_ürününe_tıklar() {
        categoriesPage.getMickeyMouseProduct().click();
        LoggerHelper.info("Mickey Mouse ürününe tıklandı");
        ReusableMethods.wait(1);
    }


    // US 14 TC 02
    @When("Filter kısmının görünür olduğunu doğrular.")
    public void filter_kısmının_görünür_olduğunu_doğrular() {
        Assert.assertTrue(categoriesPage.getFilterPart().isDisplayed());
        LoggerHelper.info("Filter yazısının görünür oldugu dogrulandı");

    }

    // US 14 TC 03
    @When("Kullanıcı Juniors Clothing kısmına tıklar.")
    public void kullanıcı_juniors_clothing_kısmına_tıklar() {
        categoriesPage.getJuniorClothing().click();
        LoggerHelper.info("Junior Clothing görseline tıklandı");
    }

    @When("Filter kısmında color bölümünde maviye tıklar.")
    public void filter_kısmında_color_bölümünde_maviye_tıklar() {

        ReusableMethods.wait(3);
        categoriesPage.getBlue().click();
        LoggerHelper.info("Blue yazısına tıklandı");

        categoriesPage.getFilterCarpıTıkla().click();
        LoggerHelper.info("Filter kısmında carpı isaretine tıklayarak filtreleme yapıldı");

    }

    @Then("Kullanici cikan urunlerin gorunur oldugunu dogrular")
    public void kullaniciCikanUrunlerinGorunurOldugunuDogrular() {
        //Assert.assertTrue(categoriesPage.getJuniorFavoriteClothes1().isDisplayed());
        // ReusableMethods.wait(2);
        ReusableMethods.wait(2);
        Assert.assertTrue(categoriesPage.getMickeyMouse().isDisplayed());
        LoggerHelper.info("Mickey Mouse ürününün görünür oldugu dogrulandı");

        commonMethod.loggerMessageAndAssert("Kullanici cikan urunlerin gorunur oldugunu dogrulandi.",
                "Kullanici cikan urunlerin gorunur oldugunu dogrulayamadi..",
                categoriesPage.getMickeyMouse().isDisplayed());





    }

}
