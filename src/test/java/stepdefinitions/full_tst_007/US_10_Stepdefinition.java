package stepdefinitions.full_tst_007;

import Page.HomePage;
import Page.MostPopularPage;
import Page.ShoppingCartPage;
import Page.WishlistPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebElement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import stepdefinitions.CommonsStepdefinitions;
import utilities.CommonMethod;
import utilities.LoggerHelper;
import utilities.OptionsMet;
import utilities.ReusableMethods;


import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertTrue;

public class US_10_Stepdefinition {



    CommonsStepdefinitions commonsStepdefinitions = new CommonsStepdefinitions();
    HomePage homePage = new HomePage();
    WishlistPage whishListPage = new WishlistPage();
    MostPopularPage mostPopularPage = new MostPopularPage();
    CommonMethod commonMethod = new CommonMethod();
    ShoppingCartPage shoppingCartPage = new ShoppingCartPage();
    OptionsMet optionsMet = new OptionsMet();



    @Then("Ana sayfadaki navbarda {string} menu basliginin gorunur oldugunu dogrular.")
    public void anaSayfadakiNavbardaMostPopularMenuBasligininGorunurOldugunuDogrular() {

        boolean isDisplayed = homePage.getMostPopular().isDisplayed();
        commonMethod.logMessageAndAssert("Anasayfada Most Popular basliginin gorunur oldudugu dogrulandi.",
                "Anasayfada Most Popular basligi gorunur degil.", () -> homePage.getMostPopular().isDisplayed());


    }

    @Then("Ana sayfadaki navbarda {string} menu basliginin gorunur ve aktif  oldugunu dogrular.")
    public void anaSayfadakiNavbardaSeeAllMenuBasligininGorunurVeAktifOldugunuDogrular() {

        commonMethod.logMessageAndAssert("See All butonu gorunur halde.",
                "See All butonu gorunur degil", () -> homePage.getSeeAll().isDisplayed());

        commonMethod.logMessageAndAssert("See All butonu aktiftir..",
                "See All butonu aktif degil", () -> homePage.getSeeAll().isEnabled());


    }



    @And("See All butonuna tiklar")
    public void seeAllButonunaTiklar() {

        homePage.getSeeAll().click();
        LoggerHelper.info("See All butonuna tıklayabildi.");
        ReusableMethods.wait(1);

    }

    @Then("Most Popular basligi altinda urunlerin listelendigini dogrular")
    public void mostPopularBasligiAltindaUrunlerinListelendiginiDogrular() {

        commonMethod.logMessageAndAssert("Listede ürün var.",
                "Listede ürün yok.",() -> !mostPopularPage.getAllContent().isEmpty());

        ReusableMethods.wait(1);

    }


    @Then("Geri butona tiklandiginda anasayfaya geri doner.")
    public void geriButonaTiklandigindaAnasayfayaGeriDoner() {

        mostPopularPage.getBackButton().click();
        LoggerHelper.info("Geri Butonuna tiklanabildi.");
        ReusableMethods.wait(1);

        assertTrue(homePage.getSeeAll().isDisplayed());
        LoggerHelper.info("Anasayfaya geri dönülebildi.");

    }

}
