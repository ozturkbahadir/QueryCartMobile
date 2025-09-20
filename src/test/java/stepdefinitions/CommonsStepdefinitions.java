package stepdefinitions;

import Page.HomePage;
import Page.MostPopularPage;
import Page.QueryCardPage;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.Getter;
import org.junit.Assert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import utilities.*;

import javax.sound.midi.InvalidMidiDataException;
import java.util.List;

import static org.junit.Assert.assertTrue;
import static utilities.Driver.getAppiumDriver;
import static utilities.OptionsMet.clickButtonByDescription;

@Getter
public class CommonsStepdefinitions {

    QueryCardPage queryCardPage = new QueryCardPage();
    ExcelReader excelReader = new ExcelReader("src/test/resources/TestData.xlsx");
    private static final Logger logger = LoggerFactory.getLogger(CommonsStepdefinitions.class);
    Actions actions = new Actions(getAppiumDriver());
    CommonMethod commonMethod = new CommonMethod();
    HomePage homePage = new HomePage();
    List<List<String>> datalar = excelReader.readSheet("US_020");
    MostPopularPage mostPopularPage = new MostPopularPage();


    @When("admin {string} hesabina giris yapar")
    public void admin_hesabina_giris_yapar(String adminName) throws InterruptedException {
        commonMethod.adminLogin(adminName);
    }

    @When("kullanici {string} hesabina giris yapar")
    public void kullanici_hesabina_giris_yapar(String customerName) throws InterruptedException {
        commonMethod.customerLogin(customerName);
    }

    @Given("Kullanici açıklamasi {string} olan butona tıklar.")
    public void kullanici_aciklamasi_olan_butona_tiklar(String description) {
        ReusableMethods.wait(3);
        clickButtonByDescription(description);
    }

    @Then("{string} uzerindeki {string} elementinin gorunurlulugunu dogrular")
    public void uzerindekiElementininGorunurlulugunuDogrular(String pageName, String elementName) {

        WebElement element = PageLocatorManager.getElement(pageName, elementName);
        ReusableMethods.waitForElementToBeVisible(element);

        commonMethod.logMessageAndAssert("Gidilen " + pageName + " üzerindeki " + elementName + " elementinin görünürlüğü doğrulandı",
                "Gidilen " + pageName + " üzerindeki " + elementName + " elementinin görünürlüğü dogrulanmadı",
                () -> element.isDisplayed());

    }


    @Then("{string} uzerindeki {string} elementinin aktifligini dogrular")
    public void uzerindekiElementininAktifliginiDogrular(String pageName, String elementName) {

        WebElement element = PageLocatorManager.getElement(pageName, elementName);
        ReusableMethods.waitForElementToBeVisible(element);

        commonMethod.logMessageAndAssert("Gidilen " + pageName + " üzerindeki " + elementName + " elementinin aktifliği doğrulandı",
                "Gidilen " + pageName + " üzerindeki " + elementName + " elementinin aktifliği dogrulanmadı",
                () -> element.isEnabled());

    }

    @Then("{string} uzerindeki {string} elementlerinin gorunurlulugunu dogrular")
    public void uzerindekiElementlerininGorunurlulugunuDogrular(String pageName, String elementName) {

        WebElement element = PageLocatorManager.getElement(pageName, elementName);
        ReusableMethods.waitForElementToBeVisible(element);

        commonMethod.logMessageAndAssert("Gidilen " + pageName + " üzerindeki " + elementName + " elementinin görünürlüğü doğrulandı",
                "Gidilen " + pageName + " üzerindeki " + elementName + " elementinin görünürlüğü dogrulanmadı",
                () -> element.isDisplayed());

    }

    @Then("{string} uzerindeki {string} elementlerinin aktifligini dogrular")
    public void uzerindekiElementlerininAktifliginiDogrular(String pageName, String elementName) {

        WebElement element = PageLocatorManager.getElement(pageName, elementName);
        ReusableMethods.waitForElementToBeVisible(element);

        commonMethod.logMessageAndAssert("Gidilen " + pageName + " üzerindeki " + elementName + " elementlinin aktifliği doğrulandı",
                "Gidilen " + pageName + " üzerindeki " + elementName + " elementinin aktifliği dogrulanmadı",
                () -> element.isEnabled());

    }


    @And("kullanici {string} sayfasindaki {string} butonuna tiklar")
    public void kullaniciSayfasindakiButonunaTiklar(String pageName, String elementName) {

        WebElement element = PageLocatorManager.getElement(pageName, elementName);
        ReusableMethods.waitForElementToBeClickable(element);

        element.click();

        LoggerHelper.info("Kullanıcı " + pageName + " sayfasindaki " + elementName + " butonuna tikladi");

    }


    @And("kullanici {string} sayfasindaki {string} text box'a excel dosyasindaki {int}. satirin {int}. sutunundan aldigi datayi girer")
    public void kullaniciSayfasindakiTextBoxAExcelDosyasindakiSatirinSutunundanAldigiDatayiGirer(String pageName, String elementName, int satir, int sutun) {

        WebElement element = PageLocatorManager.getElement(pageName, elementName);
        String data = datalar.get(satir).get(sutun);
        commonMethod.clickAndSendKeys(element, data);

        LoggerHelper.info("Kullanıcı " + pageName + " sayfasındaki " + elementName + " text box'a \"" + data + "\" verisini girdi.");

    }


    @Then("kullanici {string} uzerindeki {string} mesajini goruntuleyerek dogrular.")
    public void kullaniciUzerindekiMesajiniGoruntuleyerekDogrular(String pageName, String elementName) {

        WebElement element = PageLocatorManager.getElement(pageName, elementName);
        ReusableMethods.waitForElementToBeVisible(element);

        commonMethod.logMessageAndAssert("Gidilen " + pageName + " üzerindeki " + elementName + " mesajının görünürlüğü doğrulandı",
                "Gidilen " + pageName + " üzerindeki " + elementName + " mesajının görünürlüğü dogrulanmadı",
                () -> element.isDisplayed());

    }

    @And("kullanici {int}, {int} kordinattaki {string} elementine tiklar")
    public void kullaniciKordinattakiElementineTiklar(int x, int y, String element) {

        ReusableMethods.wait(1);
        OptionsMet.touchDown(x, y);
        ReusableMethods.wait(1);
        LoggerHelper.info("Kulllanici " + x + "ve " + y + "kordinatinda bulunan " + element + " elemente tikladi.");


    }
    @And("kullanici {int}, {int}, {int}, {int} kordinatlarinda sayfayi kaydirir")
    public void kullaniciKordinatlarindaSayfayiKaydirir(int firstX, int firstY, int lastX, int lastY) throws InvalidMidiDataException {
        ReusableMethods.wait(1);
        OptionsMet.swipeInLoop(firstX, firstY, lastX, lastY, 1);
        ReusableMethods.wait(1);

        LoggerHelper.info("Kullanici " + firstX + "," + firstY + "," + lastX + "," + lastY + " kordinatlarinda sayfayi kaydirdi. ");

    }

    @Then("{string} uzerindeki {string} elementleri listesinin gorunurlulugunu dogrular")
    public void uzerindekiElementleriListesininGorunurlulugunuDogrular(String pageName, String title, DataTable dataTable) {

        List<String> elements = dataTable.asList();
        for (String each : elements) {
            WebElement element = PageLocatorManager.getElement(pageName, each);
            commonMethod.logMessageAndAssert("Gidilen " + pageName + " üzerindeki " + dataTable + " elementinin görünürlüğü doğrulandı",
                    "Gidilen " + pageName + " üzerindeki " + dataTable + " elementinin görünürlüğü dogrulanmadı",
                    () -> element.isDisplayed());

            ReusableMethods.waitForElementToBeVisible(element);
            Assert.assertTrue(element.isDisplayed());

        }
    }
    @When("ana sayfaya gitmek için {int} kez geri yapar")
    public void anaSayfayaGitmekIçinKezGeriYapar(int arg0) {
        ReusableMethods.wait(1);
        mostPopularPage.getBackButton().click();
        ReusableMethods.wait(2);
        mostPopularPage.getBackButton().click();
    }
}