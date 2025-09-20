package stepdefinitions.full_tst_011;

import Page.HomePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utilities.CommonMethod;
import utilities.LoggerHelper;
import utilities.ReusableMethods;


public class US_03_Stepdefinition {

    HomePage homePage = new HomePage();
    CommonMethod  commonMethod = new  CommonMethod();

    //______________________________________________________________ SEMA-03 _________________________________________________________________________

    @Given("kullanıcı anasayfadadır")
    public void kullanıcı_anasayfadadır() {
        ReusableMethods.wait(1);
        commonMethod.loggerMessageAndAssert("Kullanıcı tarafından anasayfaya ulaşıldı", "Kullanıcı tarafından anasayfaya ulaşılmadı",homePage.getProductBoxOne().isDisplayed());

    }

    @When("kullanıcı ürün kutusuna tıklar")
    public void kullanıcı_ürün_kutusuna_tıklar() {
        ReusableMethods.wait(1);
        homePage.getProductBoxOne().click();
        LoggerHelper.info("Kullanıcı ürün kutusuna tıkladı");
    }

    @Then("ürün adı ve fiyatı görünür olmalıdır")
    public void ürün_adı_ve_fiyatı_görünür_olmalıdır() {
        ReusableMethods.wait(1);
        commonMethod.loggerMessageAndAssert("Ürün adı ve fiyatı görüntülendi","Ürün adı ve fiyatı görüntülenmedi" ,homePage.getProductName().isDisplayed());
        commonMethod.loggerMessageAndAssert("Ürün adı ve fiyatı görüntülendi","Ürün adı ve fiyatı görüntülenmedi" ,homePage.getProductPrice().isDisplayed());

    }

    @Given("kullanıcı ürün detay sayfasındadır")
    public void kullanıcı_ürün_detay_sayfasındadır() {
        ReusableMethods.wait(1);
        commonMethod.loggerMessageAndAssert("Kullanıcı tarafından ürün detay sayfasına ulaşıldı","Kullanıcı tarafından ürün detay sayfasına ulaşılmadı", homePage.getProductBox().isDisplayed());

    }

    @When("kullanıcı bir beden seçer")
    public void kullanıcı_bir_beden_seçer() {
        ReusableMethods.wait(1);
        homePage.getSizeM().click();
        LoggerHelper.info("Kullanıcı tarafından bir beden seçildi");
    }

    @When("kullanıcı adet miktarını {int} olarak belirler")
    public void kullanıcı_adet_miktarını_olarak_belirler(int quantity) {
        ReusableMethods.wait(2);
        for (int i = 1; i < quantity; i++) {
            homePage.getQuantityIncreaseButton().click();
        }
        LoggerHelper.info("Kullanıcı tarafından adet miktarını {int} olarak belirlendi");
    }

    @Then("{string} butonu görünür ve aktif olmalıdır")
    public void butonu_görünür_ve_aktif_olmalıdır(String buttonText) {
        ReusableMethods.wait(1);
        commonMethod.loggerMessageAndAssert("{string} butonu görünür ve aktiftir","{string} butonu görünür ve aktif değildir",homePage.getAddToCartButton().isDisplayed());
        commonMethod.loggerMessageAndAssert("{string} butonu görünür ve aktiftir","{string} butonu görünür ve aktif değildir",homePage.getAddToCartButton().isEnabled());
        ReusableMethods.wait(1);


    }

}
