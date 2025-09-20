package stepdefinitions.full_tst_008;

import Page.WomenCategory;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import utilities.CommonMethod;
import utilities.LoggerHelper;
import utilities.OptionsMet;
import utilities.ReusableMethods;

import javax.sound.midi.InvalidMidiDataException;

public class US_015_Stepdefinition {

    WomenCategory womenCategory = new WomenCategory();
    CommonMethod commonMethod = new CommonMethod();

    @Then("Kullanici ana sayfada oldugunu {string} basligiyla dogrular")
    public void kullanici_ana_sayfada_oldugunu_basligiyla_dogrular(String string) {
        commonMethod.loggerMessageAndAssert("Kullanici ana sayfada oldugunu categories basligiyla dogruladi",
                "Kullanici ana sayfada oldugunu categories basligiyla dogrulamadi", womenCategory.getCategoriesText().isDisplayed());
        Assert.assertTrue(womenCategory.getCategoriesText().isDisplayed());
        ReusableMethods.wait(2);
    }

    @Then("Kullanici yatay ekran koordinatlarina kaydirma yapar ve Women ve Women Clothing kategorisini goruntuler {int}, {int}, {int}, {int}")
    public void kullaniciYatayEkranKoordinatlarinaKaydirmaYaparVeWomenVeWomenClothingKategorisiniGoruntuler(int x, int y, int endX, int endY) throws InvalidMidiDataException {

        for (int i = 0; i < 9; i++) {
            OptionsMet.swipe(x, y, endX, endY);
            ReusableMethods.wait(2);

        }
        commonMethod.loggerMessageAndAssert("\"Kullanici yatay ekran koordinatlarina kaydirma yapar ve Women ve Women Clothing kategorisini goruntuledi",
                "\"Kullanici yatay ekran koordinatlarina kaydirma yapar ve Women ve Women Clothing kategorisini goruntulemedi",
                womenCategory.getWomenCategoryButton2().isDisplayed());

        Assert.assertTrue(womenCategory.getWomenCategoryButton2().isDisplayed());
        ReusableMethods.wait(2);
        commonMethod.loggerMessageAndAssert("\"Kullanici yatay ekran koordinatlarina kaydirma yapar ve Women ve Women Clothing kategorisini goruntuledi",
                "\"Kullanici yatay ekran koordinatlarina kaydirma yapar ve Women ve Women Clothing kategorisini goruntulemedi",
                womenCategory.getWomenClothing().isDisplayed());

        Assert.assertTrue(womenCategory.getWomenClothing().isDisplayed());
        ReusableMethods.wait(2);
    }


    @Then("Kullanici yatay ekran koordinatlarina kaydirma yapar {string} alt kategorisini goruntuler {int}, {int}, {int}, {int}")
    public void kullaniciYatayEkranKoordinatlarinaKaydirmaYaparAltKategorisiniGoruntuler(String arg0, int x, int y, int endX, int endY) throws InvalidMidiDataException {

        for (int i = 0; i < 12; i++) {
            OptionsMet.swipe(x, y, endX, endY);
            ReusableMethods.wait(2);

        }
        womenCategory.getWomenCasualShoes().click();
        LoggerHelper.info("Kullanici Casual Women Shoes urunune tikladi");
        ReusableMethods.wait(2);
    }


    @Then("Kullanici {string} urune tiklar")
    public void kullanici_urune_tiklar(String urun) {

        OptionsMet.xPathElementClick("Casual Women Shoes", "0 (0  Reviews)", "$250.00");
        LoggerHelper.info("Kullanici Casual Women Shoes urunune tikladi");

    }


    @Then("Kullanici {string} urunu favori listesine tiklar ve onay mesaji alir")
    public void kullanici_urunu_favori_listesine_tiklar_ve_onay_mesaji_alir(String urun) {

        womenCategory.getWishListCasualPinkShoes().click();
        LoggerHelper.info("Kullanici Pink Shoes urune favori butonuna tikladi ");
        commonMethod.loggerMessageAndAssert("Kullanici Favori urunun listeye eklendigini onay mesaji aldi",
                "Kullanici Favori urunun listeye eklendigini onay mesaji aldi", womenCategory.getFavoriteSuccessMessage().isDisplayed());

        Assert.assertTrue(womenCategory.getFavoriteSuccessMessage().isDisplayed());
    }

    @And("kullanici kordinata tiklar {int}, {int}, {int}, {int}")
    public void kullaniciKordinataTiklar(int x, int y, int endX, int endY) throws InvalidMidiDataException {
        ReusableMethods.wait(2);
        OptionsMet.swipe(x, y, endX, endY);
        ReusableMethods.wait(2);
    }

    @When("Kullanici {string} urunu  {string} butonuna tiklar")
    public void kullanici_urunu_butonuna_tiklar(String urun, String buton) {
        womenCategory.getWhiteColorButton().click();

        womenCategory.getAddToCardButton().click();
        LoggerHelper.info("Kullanici Casual Women Shoes urunu Sepete Ekle butonuna tikladi");
    }

    @Then("Kullanici urunu sepete eklendigini onay mesajıyla dogrular")
    public void kullanici_urunu_sepete_eklendigini_onay_mesajıyla_dogrular() {
        commonMethod.loggerMessageAndAssert("Kullanici urunu sepete eklendigini onay mesajıyla dogruladi",
                "Kullanici urunu sepete eklendigini onay mesajıyla dogrulamadi", womenCategory.getAddToCardSuccessMessage().isDisplayed());

        Assert.assertTrue(womenCategory.getAddToCardSuccessMessage().isDisplayed());
        ReusableMethods.wait(2);
    }

    @Then("Kullanici {string} tiklar ve urunu goruntuler")
    public void kullanici_tiklar_ve_urunu_goruntuler(String buton) {

        womenCategory.getAddToCartButton13().click();
        ReusableMethods.wait(3);
        commonMethod.loggerMessageAndAssert("Kullanici sepete tiklar ve urunu goruntuledi", "Kullanici sepete tiklar ve urunu goruntulemedi",
                womenCategory.getPinkCasualShoesAddToCard().isDisplayed());
        Assert.assertTrue(womenCategory.getPinkCasualShoesAddToCard().isDisplayed());
        ReusableMethods.wait(3);
    }

    @Then("Kullanici {string} ikonuna tiklar ve favori urununu goruntuler")
    public void kullanici_ikonuna_tiklar_ve_favori_urununu_goruntuler(String ikon) {

        womenCategory.getWishlist2().click();
        ReusableMethods.wait(1);
        commonMethod.loggerMessageAndAssert("Kullanici Wishlist ikonuna tiklar ve favori urununu goruntuledi",
                "Kullanici Wishlist ikonuna tiklar ve favori urununu goruntuledi", womenCategory.getWishListCasualPinkShoes().isDisplayed());
        Assert.assertTrue(womenCategory.getWishListCasualPinkShoes().isDisplayed());
        ReusableMethods.wait(2);
    }

    @Then("Kullanici yatay ekran koordinatlarina kaydirma yapar {string} alt kategorisine tiklar {int}, {int}, {int}, {int}")
    public void kullaniciYatayEkranKoordinatlarinaKaydirmaYaparAltKategorisineTiklar(String arg0, int x, int y, int endX, int endY) throws InvalidMidiDataException {
        for (int i = 0; i < 12; i++) {
            OptionsMet.swipe(x, y, endX, endY);
            ReusableMethods.wait(2);

        }

        womenCategory.getWomenCasualShoes().click();
        LoggerHelper.info("Kullanici Women Casual Shoes alt kategorisine tiklar ");
        ReusableMethods.wait(2);

    }


    @When("Kullanici filtre ikonuna tiklar ve ikonlari goruntuler")
    public void kullanici_filtre_ikonuna_tiklar_ve_ikonlari_goruntuler() {
        womenCategory.getFilterIconsButton().click();
        Assert.assertTrue(womenCategory.getFilterSortByButton().isDisplayed());
        ReusableMethods.wait(2);
        Assert.assertTrue(womenCategory.getFilterBrandButton().isDisplayed());
        ReusableMethods.wait(2);
        Assert.assertTrue(womenCategory.getFilterColorButton().isDisplayed());
        ReusableMethods.wait(2);

        LoggerHelper.info("Kullanici filtre ikonuna tiklar ve ikonlari goruntuledi");
    }


    @Then("Kullanici filtre ikonunu gorur ve dogrular")
    public void kullanici_filtre_ikonunu_gorur_ve_dogrular() {
        commonMethod.loggerMessageAndAssert("Kullanici filtre ikonunu gorur ve dogruladi", "Kullanici filtre ikonunu gorur ve dogrulamadi",
                womenCategory.getFilterIconsButton().isDisplayed());
        Assert.assertTrue(womenCategory.getFilterIconsButton().isDisplayed());
        ReusableMethods.wait(2);
    }

    @When("Kullanici {string} tiklar ve {string} filtresini secer")
    public void kullanici_tiklar_ve_filtresini_secer(String string, String string1) {
        womenCategory.getShortByButton().click();
        ReusableMethods.wait(1);
        womenCategory.getFilterNewestButton().click();
        ReusableMethods.wait(2);
        LoggerHelper.info(" Kullanici Short by tikladi ve Newest filtresini secti");

    }

    @When("Kullanici urunleri lister ve dogrular")
    public void kullanici_urunleri_lister_ve_dogrular() {

        commonMethod.loggerMessageAndAssert("Kullanici urunleri lister ve dogruladi", "Kullanici urunleri lister ve dogrulamadi",
                womenCategory.getCasualShoesproductsFoundLabel().isDisplayed());

        Assert.assertTrue(womenCategory.getCasualShoesproductsFoundLabel().isDisplayed());
        ReusableMethods.wait(2);
    }


}







