package stepdefinitions.full_tst_002;

import Page.HomePage;
import Page.SignUpPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import stepdefinitions.CommonsStepdefinitions;
import utilities.CommonMethod;


import static org.junit.Assert.assertTrue;

public class US_007_Stepdefinition {

    HomePage homePage = new HomePage();
    SignUpPage signUpPage = new SignUpPage();
    CommonsStepdefinitions commonsStepdefinitions = new CommonsStepdefinitions();
    CommonMethod commonMethod = new CommonMethod();
    private static final Logger logger = LoggerFactory.getLogger(CommonMethod.class);

    String emptyField = "";
    String validName = "Bahadir";
    String validPhoneNumber = "01345463";
    String validEmail = "bahadir@gmail.com";
    String validPassword = "Bahadir123.";
    String invalidPhoneNumber = "abcdef";
    String invalidEmail = "abcdef@gmail.com";
    String missingDigitsPhoneNumber = "32416";
    String excessDigitsPhoneNumber = "4214167252";
    String noDomainEmail = "bahadir.com";
    String noUserNameEmail = "@gmail.com";
    String fiveDigitpassword = "12345";
    String noLetterPassword = "12345.";
    String noNumberPassword = "Bahadir.";
    String noSpecialCharPassword = "Bahadir123";

    //TC_01
    @And("Kullanici profile butonunun görünürlüğünü doğrular.")
    public void kullaniciProfileButonununGörünürlüğünüDoğrular() {
        assertTrue(signUpPage.getHomepageProfileButton().isDisplayed());
    }

    //TC_02
    @And("Kullanici sign up butonunun görünürlüğünü dogrular.")
    public void kullaniciSignUpButonununGörünürlüğünüDogrular() {
        assertTrue(signUpPage.getFirstSignUpButton().isDisplayed());
    }

    //TC_03
    @Then("Kullanici profile butonuna tiklar.")
    public void kullaniciProfileButonunaTiklar() {
        signUpPage.getHomepageProfileButton().click();
        logger.info("profil butonuna tıklandı.");
    }

    @Then("Kullanici sign up butonuna tiklar.")
    public void kullaniciSignUpButonunaTiklar() {
        signUpPage.getFirstSignUpButton().click();
        logger.info("profil butonuna tiklandi.");

    }


    @Then("Kullanici name alanını bos birakir.")
    public void kullaniciNameAlanınıBosBirakir() {
        commonMethod.clickAndSendKeys(signUpPage.getNameField(), emptyField);
        logger.info("Kullanici name alanini bos birakti");

    }

    @Then("Kullanici gecerli telefon numarası girer.")
    public void kullaniciGecerliTelefonNumarasıGirer() {
        commonMethod.clickAndSendKeys(signUpPage.getPhoneField(), validPhoneNumber);
        logger.info("Kullanici gecerli telefon numarasini girdi");

    }

    @Then("Kullanici gecerli password girer.")
    public void kullaniciGecerliPasswordGirer() {
        commonMethod.clickAndSendKeys(signUpPage.getPasswordField(), validPassword);
        logger.info("Kullanici gecerli password girdi");

    }

    @Then("Kullanici sign up onay butonuna tiklar.")
    public void kullaniciSignUpOnayButonunaTiklar() {
        signUpPage.getSignUpButton().click();
        logger.info("Kullanici sign up butonuna tikladi");

    }

    @And("Kullanici this field is required mesajını doğrular.")
    public void kullaniciThisFieldIsRequiredMesajınıDoğrular() {
        assertTrue(signUpPage.getThisFieldIsRequiredMessage().isDisplayed());

    }


    //TC_04
    @Then("Kullanici gecerli name girer.")
    public void kullaniciGecerliNameGirer() {
        commonMethod.clickAndSendKeys(signUpPage.getNameField(), validName);
        logger.info("Kullanici gecerli name girdi");

    }


    @Then("Kullanici telefon numarası alanini bos birakir.")
    public void kullaniciTelefonNumarasıAlaniniBosBirakir() {
        commonMethod.clickAndSendKeys(signUpPage.getPhoneField(), emptyField);
        logger.info("Kullanici telefon numarasi alanini bos birakti");

    }

    @And("Kullanici this email is required mesajını doğrular.")
    public void kullaniciThisEmailIsRequiredMesajınıDoğrular() {
        commonMethod.loggerMessageAndAssert("Kullanici this email is required mesajını doğruladi","Kullanici this email is required mesajını doğrulayamadi", signUpPage.getEmailIsRequiredMessage().isDisplayed());
        assertTrue(signUpPage.getEmailIsRequiredMessage().isDisplayed());
    }

    //TC_05
    @Then("Kullanici useEmailInstead butonuna tiklar.")
    public void kullaniciUseEmailInsteadButonunaTiklar() {
        signUpPage.getUseEmailInsteadField().click();
        logger.info("Kullanici useEmailInstead butonuna tikladi");

    }

    @Then("Kullanıcı eMail alanini bos birakir.")
    public void kullanıcıEMailAlaniniBosBirakir() {
        commonMethod.clickAndSendKeys(signUpPage.getPhoneField(), emptyField);
        logger.info("Kullanici eMail alanini bos birakti");
    }

    //TC_06
    @Then("Kullanici password alanini bos birakir.")
    public void kullaniciPasswordAlaniniBosBirakir() {
        commonMethod.clickAndSendKeys(signUpPage.getPasswordField(), emptyField);
        logger.info("Kullanici password alanini bos birakti");
    }


    @And("Kullanici password field is required mesajını doğrular.")
    public void kullaniciPasswordFieldIsRequiredMesajınıDoğrular() {
        commonMethod.loggerMessageAndAssert("Kullanici password field is required mesajını doğruladi.","Kullanici password field is required mesajını doğrulayamadi", signUpPage.getPasswordIsRequiredMessage().isDisplayed());
        assertTrue(signUpPage.getPasswordIsRequiredMessage().isDisplayed());
    }

    //TC_07
    @And("Kullanici register success mesajını dogrular.")
    public void kullaniciRegisterSuccessMesajınıDogrular() {
        commonMethod.loggerMessageAndAssert("Kullanici register success mesajını dogruladi.","Kullanici register success mesajını dogrulayamadi.",signUpPage.getRegisterSuccessMessage().isDisplayed());
        assertTrue(signUpPage.getRegisterSuccessMessage().isDisplayed());
    }

    //TC_08
    @Then("Kullanici gecersiz telefon numarası girer.")
    public void kullaniciGecersizTelefonNumarasıGirer() {
        commonMethod.clickAndSendKeys(signUpPage.getPhoneField(), invalidPhoneNumber);
        logger.info("Kullanici gecersiz telefon numarasi girdi");
    }

    @Then("Kullanici sonraki sayfaya ilerleyemedigini dogrular.")
    public void kullaniciSonrakiSayfayaIlerleyemediginiDogrular() {
        commonMethod.loggerMessageAndAssert("Kullanici sonraki sayfaya ilerleyemedigini dogruladi.","Kullanici sonraki sayfaya ilerleyemedigini dogrulayamadi.",signUpPage.getPasswordField().isDisplayed());
        assertTrue(signUpPage.getPasswordField().isDisplayed());
    }

    //TC_09
    @Then("Kullanici eksik telefon numarası girer.")
    public void kullaniciEksikTelefonNumarasıGirer() {
        commonMethod.clickAndSendKeys(signUpPage.getPhoneField(), missingDigitsPhoneNumber);
        logger.info("Kullanici eksik telefon numarasi girdi");
    }

    //TC_10
    @Then("Kullanici fazla telefon numarası girer.")
    public void kullaniciFazlaTelefonNumarasıGirer() {
        commonMethod.clickAndSendKeys(signUpPage.getPhoneField(), excessDigitsPhoneNumber);
        logger.info("Kullanici fazla telefon numarasi girdi");
    }

    @Then("Kullanici sonraki sayfaya gittigini dogrular.")
    public void kullaniciSonrakiSayfayaGittiginiDogrular() {
        commonMethod.loggerMessageAndAssert("Kullanici sonraki sayfaya gittigini dogruladi", "Kullanici sonraki sayfaya gittigini dogrulayamadi", signUpPage.getSignInHeader().isDisplayed());
        assertTrue(signUpPage.getSignInHeader().isDisplayed());
    }

    //TC_12
    @Then("Kullanici domainsiz email girer.")
    public void kullaniciDomainsizEmailGirer() {
        commonMethod.clickAndSendKeys(signUpPage.getPhoneField(), noDomainEmail);
        logger.info("Kullanici domainsiz email girdi");
    }

    @And("Kullanıcı enter valid email adress mesajini dogrular.")
    public void kullanıcıEnterValidEmailAdressMesajiniDogrular() {
        commonMethod.loggerMessageAndAssert("Kullanıcı enter valid email adress mesajini dogruladi.","Kullanıcı enter valid email adress mesajini dogrulayamadi",signUpPage.getEnterValidEmailAddressMessage().isDisplayed());
        assertTrue(signUpPage.getEnterValidEmailAddressMessage().isDisplayed());
    }

    //TC_13
    @Then("Kullanici username olmadan email girer.")
    public void kullaniciUsernameOlmadanEmailGirer() {
        commonMethod.clickAndSendKeys(signUpPage.getPhoneField(), noUserNameEmail);
        logger.info("Kullanici username olmadan email girdi");
    }

    //TC_15
    @Then("Kullanici alti haneden az password girer.")
    public void kullaniciAltiHanedenAzPasswordGirer() {
        commonMethod.clickAndSendKeys(signUpPage.getPasswordField(), fiveDigitpassword);
        logger.info("Kullanici alti haneden az password girdi");
    }

    @Then("Kullanici password is too short mesajini dogrular.")
    public void kullaniciPasswordIsTooShortMesajiniDogrular() {
        commonMethod.loggerMessageAndAssert("Kullanici password is too short mesajini dogruladi.","Kullanici password is too short mesajini dogrulayamadi",signUpPage.getPasswordIsShortMessage().isDisplayed());
        assertTrue(signUpPage.getPasswordIsShortMessage().isDisplayed());

    }


    //TC_17
    @Then("Kullanici harf bulundurmayan password girer.")
    public void kullaniciHarfBulundurmayanPasswordGirer() {
        commonMethod.clickAndSendKeys(signUpPage.getPasswordField(), noLetterPassword);
        logger.info("Kullanici harf bulundurmayan password girdi");
    }

    //TC_18
    @Then("Kullanici sayi bulunmayan password girer.")
    public void kullaniciSayiBulunmayanPasswordGirer() {
        commonMethod.clickAndSendKeys(signUpPage.getPasswordField(), noNumberPassword);
        logger.info("Kullanici sayi bulunmayan password girdi");
    }

    //TC_19
    @Then("Kullanici ozel karakter bulunmayan password girer.")
    public void kullaniciOzelKarakterBulunmayanPasswordGirer() {
        commonMethod.clickAndSendKeys(signUpPage.getPasswordField(), noSpecialCharPassword);
        logger.info("Kullanici sayi bulunmayan password girdi");
    }

    //TC_20
    @Then("Kullanici sign in butonuna tiklar.")
    public void kullaniciSignInButonunaTiklar() {
        signUpPage.getSignInButton().click();
        logger.info("Kullanici sign in butonuna tikladi");
    }


    @Then("Kullanici sign in basligini dogrular.")
    public void kullaniciSignInBasliginiDogrular() {
        commonMethod.loggerMessageAndAssert("Kullanici sign in basligini dogruladi.","Kullanici sign in basligini dogrulayamadi",signUpPage.getSignInHeader().isDisplayed());
        assertTrue(signUpPage.getSignInHeader().isDisplayed());

    }




}
