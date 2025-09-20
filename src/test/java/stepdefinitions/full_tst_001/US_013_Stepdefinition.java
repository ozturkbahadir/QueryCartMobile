package stepdefinitions.full_tst_001;

import Page.CategoriesPage;
import Page.QueryCardPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import utilities.LoggerHelper;
import utilities.OptionsMet;
import utilities.ReusableMethods;

import javax.sound.midi.InvalidMidiDataException;

public class US_013_Stepdefinition {

    private static final Logger logger = LoggerFactory.getLogger(US_013_Stepdefinition.class);
    CategoriesPage categoriesPage = new CategoriesPage();
    QueryCardPage queryCardPage = new QueryCardPage();
    OptionsMet optionsMet = new OptionsMet();


    // TC_01
    @When("Browser by categories kısmından Men kısmına tıklar.")
    public void browser_by_categories_kısmından_men_kısmına_tıklar() {
        ReusableMethods.wait(1);
        categoriesPage.getCategoriesMan().click();
        LoggerHelper.info("Categories Categories kısmında Man yazısına tıklandı");

    }

    @When("Filter kısmını seçtikten sonra Newest kısmına tıkladıgında ekrana ürünler yüklenir.")
    public void filter_kısmını_seçtikten_sonra_newest_kısmına_tıkladıgında_ekrana_ürünler_yüklenir() {
        ReusableMethods.wait(2);
        categoriesPage.getFilterPart().click();
        LoggerHelper.info("Filter yazısına tıklandı");
        ReusableMethods.wait(1);
        categoriesPage.getSortBy().click();
        LoggerHelper.info("Sort By yazısına tıklandı");
        ReusableMethods.wait(1);
        categoriesPage.getNewest().click();
        LoggerHelper.info("Filter kısmında Newest yazısına tıklaNdı");

    }

    @When("Kullanıcı beğendiği corap ürününe tıklar.")
    public void kullanıcı_beğendiği_corap_ürününe_tıklar() {
        ReusableMethods.wait(1);
        categoriesPage.getMenAthleticQuartersocks().click();
        LoggerHelper.info("Cıkan ilk ürün olan corap görseline tıklandı");
    }

    @When("Kullanici ekrani asagi kaydirir {int}, {int}, {int}, {int}")
    public void kullanici_ekrani_asagi_kaydirir(Integer x, Integer y, Integer endX, Integer endY) throws InvalidMidiDataException {
        OptionsMet.swipe(x, y, endX, endY);
        ReusableMethods.wait(2);
        LoggerHelper.info("Ekran uygun koordinatlar eşliğinde girildi ve ekran asagı dogru kaydırıldı.");
    }

    @When("“Add to Cart” kısmına tıklar.")
    public void add_to_cart_kısmına_tıklar() {
        categoriesPage.getAddtoCartButton().click();
        LoggerHelper.info("Add to Cart yazısına tıklandı");

    }

    @When("“Successfully Add to cart yazısı cıkar ve ürün başarıyla sepete gider.")
    public void successfully_add_to_cart_yazısı_cıkar_ve_ürün_başarıyla_sepete_gider() {
        Assert.assertTrue(categoriesPage.getSuccessMessage().isDisplayed());
        ReusableMethods.wait(1);
        LoggerHelper.info("Successfully Add to cart yazısının görünür oldugu dogrulandı");

    }

//TC_02


    @When("Men ve diger kategorilerin gorunur oldugunu dogrular.")
    public void men_ve_diger_kategorilerin_gorunur_oldugunu_dogrular() {

        Assert.assertTrue(categoriesPage.getCategories().isDisplayed());
        LoggerHelper.info("Categories yazısının görünür oldugu dogrulandı");

    }

    @When("Browser by categories kısmından Men Clothing kısmına tıklar.")
    public void browser_by_categories_kısmından_men_clothing_kısmına_tıklar() {

        categoriesPage.getMenClothing().click();
        LoggerHelper.info("Men Clothing yazısına tıklandı");


    }


    @When("Ekranı asagı kaydırır ve en son ürün olan raincoata  tıklar {int}, {int}, {int}, {int}")
    public void ekranı_asagı_kaydırır_ve_en_son_ürün_olan_raincoata_tıklar(Integer x, Integer y, Integer endX, Integer endY) throws InvalidMidiDataException {
        for (int i = 0; i < 3; i++) {
            ReusableMethods.wait(2);
            OptionsMet.swipe(x, y, endX, endY);
            ReusableMethods.wait(1);
            LoggerHelper.info("Ekran uygun koordinatlar eşliğinde girildi ve ekran asagıya dogru kaydırıldı.");
        }

        categoriesPage.getLastProductRaincoat().click();
        LoggerHelper.info("Raincoat ürününe tıklandı");

        ReusableMethods.wait(1);

    }

    //tc_03

    @When("Browser by categories kısmından Men T-shirt kısmına tıklar")
    public void browser_by_categories_kısmından_men_t_shirt_kısmına_tıklar() {
        categoriesPage.getMenTshirt().click();
        LoggerHelper.info("Men T-shirt yazısına tıklandı");

    }

    @Then("Filter kısmına tıklar.")
    public void filter_kısmına_tıklar() {
        categoriesPage.getFilterPart().click();
        LoggerHelper.info("Filter yazısına tıklandı");

    }

    @Then("Brand bölümünde Urban Casuals kısmını secer.")
    public void brand_bölümünde_urban_casuals_kısmını_secer() {
        categoriesPage.getBrands().click();
        LoggerHelper.info("Filter kısmında Brands yazısına tıklandı");
        categoriesPage.getUrbanCasuals().click();
        LoggerHelper.info("Filter kısmında Urban Casuals yazısına tıklandı");
        ReusableMethods.wait(1);

        categoriesPage.getFilterCarpıTıkla().click();
        LoggerHelper.info("Filter kısmında carpı isaretine tıklayarak filtreleme yapıldı");
        ReusableMethods.wait(1);
    }

    @Then("Kullanıcı çıkan tek ürüne tıklar")
    public void kullanıcı_çıkan_tek_ürüne_tıklar() {
        categoriesPage.getClassicCotonTshirt().click();
        LoggerHelper.info("Filter kısmında Coton T-shirt yazısına tıklandı");
        ReusableMethods.wait(1);

    }

    @Then("Bedenini secer ve rengini secer")
    public void bedenini_secer_ve_rengini_secer() {
        categoriesPage.getSizeS().click();
        LoggerHelper.info("Ürün secildikten sonra Size yazısına tıklandı");
        categoriesPage.getBlackColor().click();
        LoggerHelper.info("Ürün secildikten sonra Black yazısına tıklandı");

    }

    @Then("Sevdigi üründen {int} tane almayı secer.")
    public void sevdigi_üründen_tane_almayı_secer(Integer int1) {
        categoriesPage.getUrunSayısınıArtırma().click();
        LoggerHelper.info("Ürün secildikten sonra ürün 2 adet olacak sekilde ayarlandı.");

    }
}



