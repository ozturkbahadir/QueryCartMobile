package stepdefinitions.full_tst_005;

import Page.*;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import utilities.*;

import java.util.List;

public class US_002_StepDef {

    HomePage homePage = new HomePage();
    CartPage cartPage = new CartPage();
    ProfilePage profilePage = new ProfilePage();
    CategoriesPage categoriesPage = new CategoriesPage();
    QueryCardPage queryCardPage = new QueryCardPage();
    CommonMethod commonMethod = new CommonMethod();
    ExcelReader excelReader = new ExcelReader("src/test/resources/TestData.xlsx");



    @Then("Kullanici HomePage'de  {string} goruntulendigini dogrular.")
    public void kullanici_home_page_de_goruntulendigini_dogrular(String kolayLinkler, DataTable dataTable)  {
        switch (kolayLinkler) {
            case "Home":
                commonMethod.logMessageAndAssert("HomePage'de alt bar'da Home kolay linkinin varlığı doğrulandı.",
                        "HomePage'de alt bar'da Home kolay linki mevcut değil.",
                        () -> homePage.getHomeButtonBottomBar().isDisplayed());
                break;
            case "Category":
                commonMethod.logMessageAndAssert("HomePage'de alt bar'da Category kolay linkinin varlığı doğrulandı.",
                        "HomePage'de alt bar'da Category kolay linki mevcut değil.",
                        () -> homePage.getCategoryButtonBottomBar().isDisplayed());
                break;
            case "Wishlist":
                commonMethod.logMessageAndAssert("HomePage'de alt bar'da Wishlist kolay linkinin varlığı doğrulandı.",
                        "HomePage'de alt bar'da Wishlist kolay linki mevcut değil.",
                        () -> homePage.getWishlistButtonBottomBar().isDisplayed());
                break;
            case "Cart":
                commonMethod.logMessageAndAssert("HomePage'de alt bar'da Cart kolay linkinin varlığı doğrulandı.",
                        "HomePage'de alt bar'da Cart kolay linki mevcut değil.",
                        () -> homePage.getCartButtonBottomBar().isDisplayed());
                break;
            case "Profile":
                commonMethod.logMessageAndAssert("HomePage'de alt bar'da Profile kolay linkinin varlığı doğrulandı.",
                        "HomePage'de alt bar'da Profile kolay linki mevcut değil.",
                        () -> homePage.getProfileButtonBottomBar().isDisplayed());
                break;
        }
    }



    @Then("Kullanici HomePage'de {string}e tikladiginda ilgili sayfaya yonlendirildigini dogrular.")
    public void
    kullaniciHomePageDeETikladigindaIlgiliSayfayaYonlendirildiginiDogrular(String kolayLinkler) {
        ReusableMethods.wait(2);
        switch (kolayLinkler) {
            case "Home":
                ReusableMethods.wait(2);
                homePage.getHomeButtonBottomBar().click();
                LoggerHelper.info("HomePage'de Home kolay linkine tıklandı");
                ReusableMethods.wait(2);
                commonMethod.logMessageAndAssert("HomePage'de alt bar'da Home kolay linkinin doğru sayfaya yönlendirme yapabildiği doğrulandı.",
                        "HomePage'de alt bar'da Home kolay linki doğru sayfaya yönlendirme yapamadı.",
                        () -> homePage.getHomePageSearchIkon().isDisplayed());
                break;
            case "Category":
                ReusableMethods.wait(2);
                homePage.getCategoryButtonBottomBar().click();
                LoggerHelper.info("HomePage'de Category kolay linkine tıklandı");
                ReusableMethods.wait(2);
                commonMethod.logMessageAndAssert("HomePage'de alt bar'da Category kolay linkinin doğru sayfaya yönlendirme yapabildiği doğrulandı.",
                        "HomePage'de alt bar'da Category kolay linki doğru sayfaya yönlendirme yapamadı.",
                        () -> categoriesPage.getAllCategories().isDisplayed());
                break;
            case "Wishlist":
                ReusableMethods.wait(2);
                homePage.getWishlistButtonBottomBar().click();
                LoggerHelper.info("HomePage'de Wishlist kolay linkine tıklandı");
                ReusableMethods.wait(2);
                commonMethod.logMessageAndAssert("HomePage'de alt bar'da Wishlist kolay linkinin doğru sayfaya yönlendirme yapabildiği doğrulandı.",
                        "HomePage'de alt bar'da Wishlist kolay linki doğru sayfaya yönlendirme yapamadı.",
                        () -> queryCardPage.getPhoneAndEmailTextBox().isDisplayed());
                break;
            case "Cart":
                ReusableMethods.wait(2);
                homePage.getCartButtonBottomBar().click();
                LoggerHelper.info("HomePage'de Cart kolay linkine tıklandı");
                ReusableMethods.wait(2);
                commonMethod.logMessageAndAssert("HomePage'de alt bar'da Cart kolay linkinin doğru sayfaya yönlendirme yapabildiği doğrulandı.",
                        "HomePage'de alt bar'da Cart kolay linki doğru sayfaya yönlendirme yapamadı.",
                        () -> cartPage.getShoppingCartText().isDisplayed());
                break;
            case "Profile":
                ReusableMethods.wait(2);
                homePage.getProfileButtonBottomBar().click();
                LoggerHelper.info("HomePage'de Profile kolay linkine tıklandı");
                ReusableMethods.wait(2);
                commonMethod.logMessageAndAssert("HomePage'de alt bar'da Profile kolay linkinin doğru sayfaya yönlendirme yapabildiği doğrulandı.",
                        "HomePage'de alt bar'da Profile kolay linki doğru sayfaya yönlendirme yapamadı.",
                        () -> profilePage.getSignInButton().isDisplayed());
                break;
        }
    }





    @And("Search textbox'a excel test data dosyasinda verilen aranacak kelimeyi girer")
    public void searchTextboxAExcelTestDataDosyasindaVerilenAranacakKelimeyiGirer() throws InterruptedException {
        List<List<String>> aranacakKelimeExcel = excelReader.readSheet("US_002");
        String aranacakKelime = aranacakKelimeExcel.get(0).get(1);
        homePage.getSearchBox().sendKeys(aranacakKelime);
        ReusableMethods.wait(2);
        AndroidDriver driver = (AndroidDriver) Driver.getAppiumDriver();
        driver.pressKey(new KeyEvent(AndroidKey.ENTER));
        LoggerHelper.info("Search textbox'a excel test data sayfasinda verilen aranacak kelime girilebildi");
    }

    @Then("Arama yapilabildigini dogrular")
    public void aramaYapilabildiginiDogrular() {
        ReusableMethods.wait(3);
        commonMethod.logMessageAndAssert("Arama yapılabildiği doğrulandı.","Arama yapılabildiği doğrulanamadı.",() -> homePage.getSearchResults().isDisplayed());


    }
}
