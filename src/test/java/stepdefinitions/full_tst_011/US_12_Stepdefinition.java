package stepdefinitions.full_tst_011;

import Page.ProductDetails;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebElement;
import utilities.CommonMethod;
import utilities.LoggerHelper;
import utilities.ReusableMethods;

import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.assertTrue;

public class US_12_Stepdefinition {

    ProductDetails productDetails = new ProductDetails();
    CommonMethod commonMethod = new  CommonMethod();

    //______________________________________________________________ SEMA-012 _________________________________________________________________________

    @Then("{string}, {string}, {string}, {string} sekmeleri görünür ve tıklanabilir olmalıdır")
    public void sekmeleri_görünür_ve_tıklanabilir_olmalıdır(String tab1, String tab2, String tab3, String tab4) {

        List<String> tabNames = Arrays.asList(tab1, tab2, tab3, tab4);

        for (String tabName : tabNames) {
            WebElement tabElement = null;

            switch (tabName) {
                case "Details":
                    tabElement = productDetails.getDetails();
                    break;
                case "Videos":
                    tabElement = productDetails.getVideos();
                    break;
                case "Review":
                    tabElement = productDetails.getReview();
                    break;
                case "Shipping & Return":
                    tabElement = productDetails.getShipping();
                    break;
                default:
                    throw new IllegalArgumentException("Bilinmeyen sekme: " + tabName);
            }

            commonMethod.loggerMessageAndAssert("Sekme görünürlüğü doğrulandı","Sekme görünürlüğü doğrulanmadı: ",tabElement.isDisplayed());
            commonMethod.loggerMessageAndAssert("Sekme etkinliği doğrulandı","Sekme etkinliği doğrulanmadı: ",tabElement.isDisplayed());

        }
    }

    //---------------------
    @When("kullanıcı {string} sekmesine tıklar")
    public void kullanıcı_sekmesine_tıklar(String tabName) {
        ReusableMethods.wait(1);
        WebElement tabElement = null;

        switch (tabName) {
            case "Details":
                tabElement = productDetails.getDetails();
                break;
            case "Videos":
                tabElement = productDetails.getVideos();
                break;
            case "Review":
                tabElement = productDetails.getReview();
                break;
            case "Shipping & Return":
                tabElement = productDetails.getShipping();
                break;
            default:
                throw new IllegalArgumentException("Bilinmeyen sekme: " + tabName);
        }

        // Sekmeye tıklama işlemi
        tabElement.click();
        ReusableMethods.wait(1);
        LoggerHelper.info("Kullanıcı tarafından sırasıyla Details, Videos, Review, Shipping & Return sekmelerine tıklandı");
    }

    @Then("ürün ile ilgili detaylı bilgiler görüntülenmelidir")
    public void ürün_ile_ilgili_detaylı_bilgiler_görüntülenmelidir() {
        ReusableMethods.wait(1);
        commonMethod.loggerMessageAndAssert("Ürün detayları görüntülendi","Ürün detayları görüntülenemedi",productDetails.getDetailsContent().isDisplayed());
        commonMethod.loggerMessageAndAssert("Ürün videoları görüntülendi","Ürün videoları görüntülenemedi",productDetails.getVideosContent().isDisplayed());
        commonMethod.loggerMessageAndAssert("Ürün yorumları görüntülendi","Ürün yorumları görüntülenemedi",productDetails.getReviewContent().isDisplayed());
        commonMethod.loggerMessageAndAssert("Kargo ve iade bilgileri görüntülendi","Kargo ve iade bilgileri görüntülenemedi",productDetails.getShippingContent().isDisplayed());

    }

//--------------------------

    @Then("ürün ile ilgili videolar görüntülenmelidir")
    public void ürün_ile_ilgili_videolar_görüntülenmelidir() {
        ReusableMethods.wait(1);
        commonMethod.loggerMessageAndAssert("Ürün videoları görüntülendi","Ürün videoları görüntülenemedi",productDetails.getVideosContent().isDisplayed());

    }

    @Then("ürün ile ilgili değerlendirmeler görüntülenmelidir")
    public void ürün_ile_ilgili_değerlendirmeler_görüntülenmelidir() {
        commonMethod.loggerMessageAndAssert("Ürün yorumları görüntülendi","Ürün yorumları görüntülenemedi",productDetails.getReviewContent().isDisplayed());

    }

    @Then("ürünün kargo ve iade bilgileri görüntülenmelidir")
    public void ürünün_kargo_ve_iade_bilgileri_görüntülenmelidir() {
        commonMethod.loggerMessageAndAssert("Kargo ve iade bilgileri görüntülenemedi","Kargo ve iade bilgileri görüntülenemedi",productDetails.getShippingContent().isDisplayed());

    }


}
