package stepdefinitions.full_tst_004;

import Page.HomePage;
import io.cucumber.java.en.Then;
import org.junit.Assert;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import utilities.CommonMethod;
import utilities.OptionsMet;
import utilities.ReusableMethods;

import javax.sound.midi.InvalidMidiDataException;

public class US_005_StepDef {


    HomePage homePage = new HomePage();
    CommonMethod commonMethod = new CommonMethod();
    private static final Logger logger = LoggerFactory.getLogger(US_005_StepDef.class);

    @Then("{string} basligini ve basligin altindaki markalarin gorunur oldugunu dogrular")
    public void basligini_ve_basligin_altindaki_markalarin_gorunur_oldugunu_dogrular(String string) throws InvalidMidiDataException {
        ReusableMethods.wait(2);
        OptionsMet.swipe(700,2500,700,350);
        ReusableMethods.wait(2);

        commonMethod.logMessageAndAssert("'Popular Brand' başlığının görünürlülüğü doğrulandı.",
                "'Popular Brand' başlığının görünürlülüğü doğrulanamadı.",
                () -> homePage.getPopularBrandsTitle().isDisplayed());

        commonMethod.logMessageAndAssert("'Blossom Boutique' markasının görünürlülüğü doğrulandı.",
                "'Blossom Boutique' markasının görünürlülüğü doğrulanamadı.",
                () -> homePage.getBlossomBoutiqueBrand().isDisplayed());

        OptionsMet.swipeInLoop(1220,2400,200,2400,2);
        commonMethod.logMessageAndAssert("'Adidas' markasının görünürlülüğü doğrulandı.",
                "'Adidas' markasının görünürlülüğü doğrulanamadı.",
                () -> homePage.getAdidasBrand().isDisplayed());
    }
}
