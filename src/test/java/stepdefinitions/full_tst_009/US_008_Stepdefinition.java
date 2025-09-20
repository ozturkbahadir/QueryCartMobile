package stepdefinitions.full_tst_009;

import Page.HomePage;
import Page.QueryCardPage;
import io.cucumber.java.en.And;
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

import static utilities.Driver.getAppiumDriver;
import static utilities.OptionsMet.VerifyElementText;


public class US_008_Stepdefinition {
    private static final Logger logger = LoggerFactory.getLogger(US_008_Stepdefinition.class);
    QueryCardPage queryCardPage = new QueryCardPage();
    Actions actions = new Actions(getAppiumDriver());
    OptionsMet optionsMet = new OptionsMet();
    CommonsStepdefinitions commonsStepdefinitions =new CommonsStepdefinitions();
    CommonMethod commonMethod = new CommonMethod();
    HomePage homePage= new HomePage();
    LoggerHelper loggerHelper;



    @When("Kullanıcı açıklaması {string} olan butonu görür.")
    public void kullanıcı_açıklaması_olan_butonu_görür(String description) {
        ReusableMethods.wait(2);
        VerifyElementText(description);
        LoggerHelper.info("Kullanici" + description + "butonunu goruntuledi.");

    }

    @Then("Kullanıcı Sign in to shooping metnini görür ve sign in butonunun etkin olduğunu doğrular")
    public void kullanıcıSignInToShoopingMetniniGorurVeSignInButonununEtkinOldugunuDogrular() {

        commonMethod.loggerMessageAndAssert("SingIn'de nulunan 'Sign In To Continue' Shooping yazisinin görunurlugu dogrulandi.",
                "SingIn'de nulunan 'Sign In To Continue Shooping' yazisinin görunurlugu dogrulanamadi.",
                queryCardPage.getSigIntoContinueShooping().isDisplayed());

        Assert.assertTrue(queryCardPage.getSigIntoContinueShooping().isDisplayed());
    }


    @Then("Kullanıcı Remember me kutucuğuna tıklar.")
    public void kullanıcı_remember_me_kutucuğuna_tıklar() {
       queryCardPage.getRememberMeCheckBox().click();
       LoggerHelper.info("Kullanici remember me kutusuna tikladi.");
       ReusableMethods.wait(1);
    }


    @And("Kullanıcı Forgot Password bağlantısına tıklar.")
    public void kullanıcıForgotPasswordBaglantısınaTıklar() {
        queryCardPage.getForgotPasswordWriting().click();
        LoggerHelper.info("Kullanici forgot password baglantisina tikladi.");
        ReusableMethods.wait(1);
    }


    @Then("Kullanıcı Forgot Password sayfasının görüntülendiğini doğrular.")
    public void kullanıcıForgotPasswordSayfasınınGoruntulendiginiDogrular() {
        ReusableMethods.wait(1);
        Assert.assertTrue(queryCardPage.getForgotPssPhoneBox().isDisplayed());

        commonMethod.loggerMessageAndAssert("Forgot Password sayfasinin goruntulendigi dogrunladi.",
        "Forgot Password sayfasinin goruntulendigi dogrunlanamadi",
        queryCardPage.getForgotPssPhoneBox().isDisplayed());

    }

    @And("Kullanici Register bağlantısına tiklar.")
    public void kullaniciRegisterBaglantısınaTiklar() {
        queryCardPage.getSinginINSignup().click();
        LoggerHelper.info("Kullanici SigUp butonuna tikladi.");
        ReusableMethods.wait(1);
    }

    @Then("Kullanici Let's create your account metnini görür.")
    public void kullaniciLetSCreateYourAccountMetniniGorur() {
        Assert.assertTrue(queryCardPage.getLetsCreateAccountWriting().isDisplayed());
        ReusableMethods.wait(1);

        commonMethod.loggerMessageAndAssert("SingUp bolumunde bulunan Let's Create Your Account yazisinin görunurlugu dogrulandi.",
         "SingUp bolumunde bulunan Let's Create Your Account yazisinin görunurlugu dogrulanamadi.",
         queryCardPage.getLetsCreateAccountWriting().isDisplayed());
    }

    @When("Kullanici useEmailInstead'e tiklar ve emailbox'a gecer")
    public void kullanici_use_email_ınstead_e_tiklar_ve_emailbox_a_gecer() {
        ReusableMethods.wait(1);
        LoggerHelper.info("Kullanici useEmailInstead butonuna tikladi.");
        queryCardPage.getUseEmailInsteadButton().click();

    }

    @When("Kullanici hesabina gecersiz  {string} ve {string} girisi yapar.")
    public void kullanici_hesabina_gecersiz_ve_girisi_yapar(String email, String password) {

        ReusableMethods.wait(1);
        queryCardPage.getEmailBox().click();
        queryCardPage.getEmailBox().sendKeys(email);

        queryCardPage.getPasswordBox().click();
        queryCardPage.getPasswordBox().sendKeys(password);

        LoggerHelper.info("Kullanıcı hesabina gecersiz" + email + "ve" + password + "girisi yapti.");
        ReusableMethods.wait(1);
    }

    @And("Kullanici açıklamasi Sign In olan butona tıklar.")
    public void kullaniciAcıklamasiSignInOlanButonaTıklar() {
        queryCardPage.getSingInTextBox2().click();
        LoggerHelper.info("Kullanici açıklamasi Sign In olana tikladi.");
        ReusableMethods.wait(1);
    }


    @Then("Kullanici succes mesajini goruntuler ve girisi dogrular")
    public void kullanici_succes_mesajini_goruntuler_ve_girisi_dogrular() {
        Assert.assertTrue(queryCardPage.getSuccesWrite().isDisplayed());
        LoggerHelper.info("Kullanıcı başarılı giriş yaptı ve başarı mesajı görüntülendi.");
        ReusableMethods.wait(1);

    }

    @When("And Kullanici hesabina gecerli  {string} ve {string} girisi yapar.")
    public void and_kullanici_hesabina_gecerli_ve_girisi_yapar(String email, String password) {

        queryCardPage.getEmailBox().click();
        queryCardPage.getEmailBox().sendKeys(email);

        queryCardPage.getPasswordBox().click();
        queryCardPage.getPasswordBox().sendKeys(password);

        LoggerHelper.info("Kullanıcı hesabina gecersiz" + email + "ve" + password + "girisi yapti.");

    }


    @Then("Kullanici giris yapamadigini dogrular")
    public void kullaniciGirisYapamadiginiDogrular() {
        Assert.assertTrue(queryCardPage.getErrorMesaj().isDisplayed());
        LoggerHelper.info("Kullanıcı, başarısız giriş sonrası hata mesajını başarıyla doğruladı.");
        ReusableMethods.wait(1);
    }
}
