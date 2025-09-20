package stepdefinitions.full_tst_010;

import Page.HomePage;
import Page.PaymentInformationPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import utilities.LoggerHelper;
import utilities.OptionsMet;
import utilities.ReusableMethods;

import javax.sound.midi.InvalidMidiDataException;

public class US_024_StepDefinition {
    HomePage homePage = new HomePage();
    PaymentInformationPage paymentInformationPage = new PaymentInformationPage();
    private static final Logger logger = LoggerFactory.getLogger(US_024_StepDefinition.class);

    @Given("Most Popular basligi altindaki ilk urune tiklar.")
    public void most_popular_basligi_altindaki_ilk_urune_tiklar() {
        homePage.getProductBoxOne().click();
        LoggerHelper.info("Most Popular basligi altindaki ilk urune tiklandi.");
    }


    @When("acilan sayfada urun penceresini tiklar")
    public void acilan_sayfada_urun_penceresini_tiklar() {
        homePage.getWindowOfProduct().click();
        ReusableMethods.wait(3);
        LoggerHelper.info("acilan sayfada urun penceresini tikladı");


    }

    @When("kullanici {int}, {int} koordinatlarina tiklar")
    public void kullanici_koordinatlarina_tiklar(Integer x, Integer y) {
        ReusableMethods.wait(2);
        OptionsMet.touchDown(x, y);
        ReusableMethods.wait(2);
        LoggerHelper.info("kullanici ilgili koordinatlara tikladı");


    }
    @When("acilan sayfada urun penceresinde urun bedenine tiklar")
    public void acilan_sayfada_urun_penceresinde_urun_bedenine_tiklar () {
        ReusableMethods.wait(3);
        homePage.getSizeL().click();
        LoggerHelper.info("acilan sayfada urun penceresinde urun bedenine tikladı");
    }



    @Then("kullanici PaymentInformationPage sayfasindaki {string} elementini goruntuler")
    public void kullaniciPaymentInformationPageSayfasindakiElementiniGoruntuler(String description) {
        ReusableMethods.wait(1);
        OptionsMet.VerifyElementText(description);
        LoggerHelper.info("kullanici PaymentInformationPage sayfasindaki elementi goruntuledi");

    }


    @Then("Enter valid {string} {string} {string} and {string} in card textbox")
    public void enterValidAndInCardTextbox(String cartNumber, String cardDate, String cvcCode, String zipCodde) {
        ReusableMethods.wait(3);
        paymentInformationPage.StripeCardIntroduction(cartNumber,cardDate,cvcCode,zipCodde);
        LoggerHelper.info("The user entered valid info in card textbox");
    }
}
