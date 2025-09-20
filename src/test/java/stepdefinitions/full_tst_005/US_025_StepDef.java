package stepdefinitions.full_tst_005;

import Page.OrderHistoryPage;
import Page.ProfilePage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utilities.*;

import javax.sound.midi.InvalidMidiDataException;
import java.time.Duration;
import java.util.List;

public class US_025_StepDef {




    ExcelReader excelReader = new ExcelReader("src/test/resources/TestData.xlsx");
    OrderHistoryPage orderHistoryPage = new OrderHistoryPage();
    ProfilePage profilePage = new ProfilePage();
    CommonMethod commonMethod = new CommonMethod();


    @Then("Return Request butonunun aktif oldugunu dogrular")
    public void return_request_butonunun_aktif_oldugunu_dogrular() throws InvalidMidiDataException {
        OptionsMet.swipe(600,2550,600,300);
        ReusableMethods.wait(1);
        commonMethod.logMessageAndAssert("Return Request butonunun aktif olduğu doğrulandı.",
                "Return Request butonunun aktif olduğu doğrulanamadi.",() -> orderHistoryPage.getRequestReturnInOrderDetails().isEnabled());
    }



    @And("Delivered Statusu delivered olan urune tiklar")
    public void deliveredStatusuDeliveredOlanUruneTiklar() {
        orderHistoryPage.getFirstOrder().click();
        ReusableMethods.wait(1);
        LoggerHelper.info("Delivered Statusu delivered olan urune tıklandı.");
    }


    @When("Return Request butonuna tiklar")
    public void return_request_butonuna_tiklar() throws InvalidMidiDataException {
        OptionsMet.swipe(600,2550,600,300);
        ReusableMethods.wait(2);
        orderHistoryPage.getRequestReturnInOrderDetails().click();
        ReusableMethods.wait(2);
        LoggerHelper.info("Order Details sayfasında Return Request butonuna tiklandi.");

    }

    @When("Return Request sayfasinda urun secer")
    public void return_request_sayfasinda_urun_secer() {
        orderHistoryPage.getProductSelectRequestReturn().click();
        ReusableMethods.wait(2);
        LoggerHelper.info("Return Request sayfasında ürün seçildi.");
    }



    @Then("kullanici return request sayfasinda urun secilebilir oldugunu dogrular")
    public void kullaniciReturnRequestSayfasindaUrunSecilebilirOldugunuDogrular() {
        orderHistoryPage.getProductSelectRequestReturn().click();
        ReusableMethods.wait(2);
        WebDriverWait wait = new WebDriverWait(Driver.getAppiumDriver(), Duration.ofSeconds(10));

        boolean isClickable;
        try {
            wait.until(ExpectedConditions.elementToBeClickable(orderHistoryPage.getProductSelectRequestReturn()));
            isClickable = true;
        } catch (TimeoutException e) {
            isClickable = false;
        }

        commonMethod.loggerMessageAndAssert("Return request sayfasında ürün seçilebildiği doğrulandı.", "Return request sayfasında ürün seçilebildiği doğrulanamadı.",isClickable);
    }


    @And("Return Reason secer")
    public void returnReasonSecer() {
        orderHistoryPage.getReturnReasonDropdown().click();
        orderHistoryPage.getReturnReasonOption().click();
        LoggerHelper.info("Return Reason seçildi.");
    }

    @And("Return Note'a excel test data dosyasinda verilen notu girer")
    public void returnNoteAExcelTestDataDosyasindaVerilenNotuGirer() throws InvalidMidiDataException {
        orderHistoryPage.getReturnNoteTextBox().click();
        List<List<String>> notExcel = excelReader.readSheet("US_025");
        String returnNote = notExcel.get(0).get(1);
        orderHistoryPage.getReturnNoteTextBox().sendKeys(returnNote);
        OptionsMet.swipe(600,1800,600,600);
        ReusableMethods.wait(1);
        LoggerHelper.info("Return Note'a excel test data dosyasında verilen not girildi");

    }

    @And("Attachment alanina gorsel ekler")
    public void attachmentAlaninaGorselEkler() throws InvalidMidiDataException, InterruptedException {
        orderHistoryPage.getReturnAttachmentBox().click();
        orderHistoryPage.getGooglePhotosInRequestReturn().click();
        orderHistoryPage.getPhotoFirstInRequestReturn().click();
        orderHistoryPage.getPhotoSecondInRequestReturn().click();
        orderHistoryPage.getDoneInRequestReturn().click();
        LoggerHelper.info("Attachment alaına görsel eklendi");
    }

    @And("Return Request sayfasinda Return Request butonuna tiklar")
    public void returnRequestSayfasindaReturnRequestButonunaTiklar() {
        orderHistoryPage.getRequestReturnInRequestReturn().click();
        ReusableMethods.wait(2);
        LoggerHelper.info("Return Request sayfasında Return Request butonuna tıklandı.");
    }

    @Then("Iade nedeni, not ve attachment eklenerek iade talebi olusturulabildigini dogrular")
    public void ıadeNedeniNotVeAttachmentEklenerekIadeTalebiOlusturulabildiginiDogrular() {
        commonMethod.logMessageAndAssert("Iade nedeni, not ve attachment eklenerek iade talebi oluşturulabildiği doğrulandı.",
                "Iade nedeni, not ve attachment eklenerek iade talebi oluşturulabildiği doğrulanamadı.",() -> orderHistoryPage.getReturnOrdersTitle().isDisplayed());
    }

    @Then("Return Note eklemeden iade talebi olusturulamadigini dogrular")
    public void returnNoteEklemedenIadeTalebiOlusturulamadiginiDogrular() {
        commonMethod.logMessageAndAssert("Return Note eklemeden iade talebi oluşturulamadığı doğrulandı.",
                "Return Note eklemeden iade talebi oluşturulamadığı doğrulanamadı.",() -> orderHistoryPage.getRequiredFieldMessage().isDisplayed());

    }


    @Then("{string} secmeden iade talebi olusturulamadigini dogrular")
    public void secmedenIadeTalebiOlusturulamadiginiDogrular(String secim) {
        String successMessage = secim + "seçmeden iade talebi oluşturualmadığı doğrulandı.";
        String errorMessage = secim + "seçmeden iade talebi oluşturualmadığı doğrulanamadı.";
        commonMethod.logMessageAndAssert(successMessage,errorMessage,() -> orderHistoryPage.getRequestReturnInRequestReturn().isDisplayed());
    }



}
