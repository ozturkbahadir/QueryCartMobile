package stepdefinitions.full_tst_010;

import Page.HomePage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import utilities.CommonMethod;
import utilities.LoggerHelper;
import utilities.ReusableMethods;

public class US_023_StepDefiniton {
    HomePage homePage = new HomePage();
    private static final Logger logger = LoggerFactory.getLogger(US_023_StepDefiniton.class);
    CommonMethod commonMethod = new CommonMethod();

    @Then("Most Popular basligi altinda urunlerin üzerindeki {string} nun gorunurlugu ve aktifligini dogrular")
    public void most_popular_basligi_altinda_urunlerin_üzerindeki_nun_gorunurlugu_ve_aktifligini_dogrular(String string) {
        Assert.assertTrue(homePage.getFavoriteIconOnProduct().isDisplayed());
        commonMethod.logMessageAndAssert("Most Popular basligi altinda urunlerin üzerindeki"+ string +"nun gorunurlugu ve aktifligini dogrulandı",
                "Most Popular basligi altinda urunlerin üzerindeki"+ string +" nun gorunurlugu ve aktifligini dogrulayamadı",
                () -> homePage.getFavoriteIconOnProduct().isDisplayed());
        Assert.assertTrue(homePage.getFavoriteIconOnProduct().isEnabled());
        LoggerHelper.info("'Favourite ikonunun' aktifliği doğrulandı.");
    }

    @When("Most Popular basligi altinda urunlerin üzerindeki favoriIkonuna tiklar")
    public void most_popular_basligi_altinda_urunlerin_üzerindeki_favori_ıkonuna_tiklar() {
        ReusableMethods.wait(3);
        homePage.getFavoriteIconOnProduct().click();
        LoggerHelper.info("Most Popular basligi altinda urunlerin üzerindeki favoriIkonuna tiklandı");
    }



}
