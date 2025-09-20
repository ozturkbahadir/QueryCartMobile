package stepdefinitions.full_tst_007;

import Page.HomePage;
import Page.MostPopularPage;
import Page.ShoppingCartPage;
import Page.WishlistPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.junit.Assert;
import stepdefinitions.CommonsStepdefinitions;
import utilities.CommonMethod;
import utilities.LoggerHelper;
import utilities.OptionsMet;
import utilities.ReusableMethods;

public class US_026_Stepdefinition {



    CommonsStepdefinitions commonsStepdefinitions = new CommonsStepdefinitions();
    HomePage homePage = new HomePage();
    WishlistPage whishListPage = new WishlistPage();
    MostPopularPage mostPopularPage = new MostPopularPage();
    CommonMethod commonMethod = new CommonMethod();
    ShoppingCartPage shoppingCartPage = new ShoppingCartPage();
    OptionsMet optionsMet = new OptionsMet();



    @Then("Urunlerdeki favori simgesinin gorunurlugunu dogrular")
    public void urunlerdekiFavoriSimgesininGorunurlugunuDogrular() {

        commonMethod.logMessageAndAssert("Urunlerdeki favori simgesinin gorunurlugunu dogrulandi",
                "Urunlerdeki favori simgesinin gorunur değil.",
                () -> mostPopularPage.getIlkUrunWLIcon().isDisplayed());


    }

    @Then("İstenilen urunu favoriler listesine ekler ve eklendigini dogrular.")
    public void i̇stenilenUrunuFavorilerListesineEklerVeEklendiginiDogrular() {

        mostPopularPage.getIlkUrunWLIcon().click();
        LoggerHelper.info("İstenen ürün favoriye eklendi");

        homePage.getWishlistButtonBottomBar().click();
        LoggerHelper.info("Whishlistbutonuna tıklandı.");



    }


    @Then("Ana sayfada whishlist simgesinin gorunur ve aktif oldugunu dogrular.")
    public void anaSayfadaWhishlistSimgesininGorunurVeAktifOldugunuDogrular() {

        commonMethod.logMessageAndAssert("Anasayfada favori ikonu görnür halde",
                "Anasayfada favori ikonu görnür değil.",() -> homePage.getWishlistButtonBottomBar().isDisplayed());

        commonMethod.logMessageAndAssert("Anasayfada favori ikonu aktiftir.",
                "Anasayfada favori ikonu aktif değil.", () -> homePage.getWishlistButtonBottomBar().isEnabled());
    }



    @Then("Eklenen urunlerin whishlist sayfasında goruntulendigini dogrular.")
    public void eklenenUrunlerinWhishlistSayfasındaGoruntulendiginiDogrular() {

        commonMethod.logMessageAndAssert("Whislistte urunler listeleniyor.","Whislistte urun yok.",
                () -> !whishListPage.getWLProducts().isEmpty());


    }
    @And("Anasayfadaki wishlist iconuna tiklar")
    public void anasayfadakiWishlistIconunaTiklar() {

        homePage.getWishlistButtonBottomBar().click();
        LoggerHelper.info("Anasayfadaki wishlist iconuna tiklayabildi.");
        ReusableMethods.wait(4);
    }


    @Then("İstenilen urunun whislistten kaldırılabildigini dogrular")
    public void i̇stenilenUrununWhislisttenKaldırılabildiginiDogrular() {



        String beforeProductFound = whishListPage.getProductsFoundText().getAttribute("content-desc");
        whishListPage.getRemoveWL().click();
        ReusableMethods.wait(3);
        String afterProductFound = whishListPage.getProductsFoundText().getAttribute("content-desc");
        Assert.assertNotEquals(beforeProductFound,afterProductFound);
        LoggerHelper.info("İstenilen urunun whislistten kaldırılabildigini dogrulandı.");
    }


}
