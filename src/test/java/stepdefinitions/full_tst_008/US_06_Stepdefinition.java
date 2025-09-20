package stepdefinitions.full_tst_008;

import Page.ForgotPassword;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import utilities.CommonMethod;
import utilities.LoggerHelper;
import utilities.OptionsMet;
import utilities.ReusableMethods;

public class US_06_Stepdefinition {

    ForgotPassword forgotPassword = new ForgotPassword();

    CommonMethod commonMethod = new CommonMethod();


    @Given("Kullanici {string} butonuna tiklar")
    public void kullanici_butonuna_tiklar(String description) {
        OptionsMet.clickButtonByDescription(description);
        LoggerHelper.info("Kullanici Sign In butonuna tikladi ");
        ReusableMethods.wait(2);
    }


    @Given("Kullanici {string} sayfasinda oldugunu dogrular")
    public void kullanici_sayfasinda_oldugunu_dogrular(String expected) {
        String actual = forgotPassword.getForgotPasswordText().getAttribute("content-desc");
        commonMethod.loggerMessageAndAssert("Kullanici forgot password sayfasinda oldugunu dogruladi",
                "Kullanici forgot password sayfasinda oldugunu dogrulamadi", actual.contains(expected));
        Assert.assertTrue(actual.contains(expected));
        ReusableMethods.wait(2);
    }

    @Then("Email veya telefon alanin bos oldugunu dogrular")
    public void email_veya_telefon_alanin_bos_oldugunu_dogrular() {
        String input = forgotPassword.getEmailOrPhoneTextBox().getText();
        commonMethod.loggerMessageAndAssert("Email veya telefon alanin bos oldugunu dogruladi",
                "Email veya telefon alanin bos oldugunu dogrulamadi", input.isEmpty());
        Assert.assertTrue(input.isEmpty());
        ReusableMethods.wait(1);
    }

    @Then("{string} butonunun gorunurlugunu dogrular")
    public void butonunun_gorunurlugunu_dogrular(String description) {
        LoggerHelper.info("Get OTP butonunun gorunurlugunu dogruladi");
        OptionsMet.VerifyElementText(description);
        ReusableMethods.wait(1);

    }


    @When("Kullanici \"OTP Al\" butonuna tiklar")
    public void kullanici_otp_al_butonuna_tiklar() {

        forgotPassword.getGetOtpButton().click();
        LoggerHelper.info("Kullanici OTP Al butonuna tikladi");


    }


    @When("Kullanici gecersiz bir Email veya telefon numarasi girer")
    public void kullanici_gecersiz_bir_email_veya_telefon_numarasi_girer() {
        forgotPassword.getEMailPhoneText().click();
        LoggerHelper.info("Kullanici gecersiz bir email yada telefon numarasi girdi");
        ReusableMethods.wait(2);

        forgotPassword.getEmailOrPhoneTextBox().click();
        ReusableMethods.wait(2);

        forgotPassword.getEmailOrPhoneTextBox().sendKeys("john022@gmail.com");
        ReusableMethods.wait(2);
    }

    @Then("Kullanici hata mesaji görür")
    public void kullanici_hata_mesaji_görür() {
        commonMethod.loggerMessageAndAssert("Kullanici hata mesajini gordu",
                "kullanici hata mesajini goremedi", forgotPassword.getErrorMessage().isDisplayed());
        Assert.assertTrue(forgotPassword.getErrorMessage().isDisplayed());
        ReusableMethods.wait(1);
    }

    @Then("kullanici {string} baglantisini görür")
    public void kullanici_baglantisini_görür(String description) {
        commonMethod.loggerMessageAndAssert(" kullanici Back to Sign In baglantisini gordu","kullanici Back to Sign In baglantisini goremedi",
                forgotPassword.getBackToSignIn().isDisplayed() );
        Assert.assertTrue(forgotPassword.getBackToSignIn().isDisplayed());
        ReusableMethods.wait(2);
    }

    @When("kullanici bu Back to Sign In tiklar")
    public void kullanici_bu_back_to_sign_in_tiklar() {

        forgotPassword.getBackToSignIn().click();
        LoggerHelper.info("kullanici bu Back to Sign In tikladi");
        ReusableMethods.wait(2);
    }

    @Then("kullanici {string} sayfasina yönlendirilir ve dogrular")
    public void kullanici_sayfasina_yönlendirilir(String expectedPage) {
       commonMethod.loggerMessageAndAssert("Kullanici Sign In sayfasina yonlendirildi ve dogruladi",
               "Kullanici Sign In sayfasina yonlendirilmedi ve dogrulamadi",forgotPassword.getSignInButton().isDisplayed());

        Assert.assertTrue(forgotPassword.getSignInButton().isDisplayed());
        ReusableMethods.wait(2);
    }

    //

    @When("Kullanici forgot password butonuna tiklar")
    public void kullanici_forgot_password_butonuna_tiklar() {

        forgotPassword.getForgotPasswordWriting().click();
        LoggerHelper.info("Kullanici forgot password butonuna tikladi");
        ReusableMethods.wait(1);
    }


    @When("Kullanici açıklamasi Use Email Instead olan butona tıklar.")
    public void kullanici_açıklamasi_use_email_ınstead_olan_butona_tıklar() {
        forgotPassword.getEMailPhoneText().click();
        LoggerHelper.info("Kullanici açıklamasi Use Email Instead olan butona tıkladi");
        ReusableMethods.wait(1);


    }

    @When("Kullanici gecerli {string} girisi yapar.")
    public void kullanici_gecerli_girisi_yapar(String email) {


        forgotPassword.getEmailOrPhoneTextBox().click();
        forgotPassword.getEmailOrPhoneTextBox().sendKeys(email);
        LoggerHelper.info("Kullanici gecerli bir email girisi yapti");
        ReusableMethods.wait(2);


    }

    @When("Kullanici Get OTP butonuna tiklar")
    public void kullanici_get_otp_butonuna_tiklar() {
        forgotPassword.getGetOtpButton().click();
        LoggerHelper.info("Kullanici Get OTP butonuna tikladi");
        ReusableMethods.wait(2);

    }

    @When("Kullanici new password kutusuna {string} girisi yapar")
    public void kullanici_new_password_kutusuna_girisi_yapar(String password) {
        forgotPassword.getNewPasswordField().click();
        forgotPassword.getNewPasswordField().sendKeys(password);
        LoggerHelper.info("Kullanici new password kutusuna password girisi yapti");
        ReusableMethods.wait(2);

    }

    @When("Kullanici comfirm password kutusuna {string} girisi yapar")
    public void kullanici_comfirm_password_kutusuna_girisi_yapar(String password) {

        forgotPassword.getConfirmPasswordField().click();
        forgotPassword.getConfirmPasswordField().sendKeys(password);
        LoggerHelper.info("Kullanici comfirm password kutusuna password girisi yapti");
        ReusableMethods.wait(2);

        forgotPassword.getSubmitButton().click();

    }

    @When("Kullanic success mesajini goruntuler")
    public void kullanic_success_mesajini_goruntuler() {

        commonMethod.loggerMessageAndAssert("Kullanic success mesajini goruntuledi",
                "Kullanici success mesajini goruntulemedi", forgotPassword.getSuccessToast1().isDisplayed());
        Assert.assertTrue("Success mesajı görünmedi!", forgotPassword.getSuccessToast1().isDisplayed());
        ReusableMethods.wait(1);

    }

    @When("Kullanici hesabina gecersiz {string} girisi yapar.")
    public void kullanici_hesabina_gecersiz_girisi_yapar(String gecersizemail) {
        forgotPassword.getEmailOrPhoneTextBox().click();
        forgotPassword.getEmailOrPhoneTextBox().sendKeys(gecersizemail);
        LoggerHelper.info("Kullanici hesabina gecersiz email girisi yapti");
        ReusableMethods.wait(2);

    }

    @Then("Kullanici giris isleminin basarisiz oldugunu dogrular")
    public void kullanici_giris_isleminin_basarisiz_oldugunu_dogrular() {
        commonMethod.loggerMessageAndAssert("Kullanici giris isleminin basarisiz oldugunu dogruladi",
                "Kullanici giris isleminin basarisiz oldugunu dogrulamadi", forgotPassword.getErrorToast3().isDisplayed());
        Assert.assertTrue("Error mesaji görünmedi", forgotPassword.getErrorToast3().isDisplayed());
        ReusableMethods.wait(1);
    }


}
