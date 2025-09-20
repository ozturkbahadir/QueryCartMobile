package stepdefinitions.full_tst_004;

import Page.OrderHistoryPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.junit.Assert;
import utilities.CommonMethod;
import utilities.LoggerHelper;
import utilities.OptionsMet;
import utilities.ReusableMethods;

import javax.sound.midi.InvalidMidiDataException;

public class US_018_StepDef {
    OrderHistoryPage orderHistoryPage = new OrderHistoryPage();
    CommonMethod commonMethod = new CommonMethod();

    @Then("Order details sayfasina gittigini dogrular")
    public void orderDetailsSayfasinaGittiginiDogrular() {

        commonMethod.logMessageAndAssert("Alışveriş geçmişi görüntüleme ikonunun aktifliği doğrulandı.",
                "Alışveriş geçmişi görüntüleme ikonunun aktifliği doğrulanamadı.",
                () -> orderHistoryPage.getOrderDetailsTitle().isDisplayed());
    }

    @And("{string}deki {int}. siparise tiklanir")
    public void dekiSipariseTiklanir(String page, int sipNo) {
        orderHistoryPage.getOrders().get(sipNo).click();
        LoggerHelper.info(sipNo+". siparişe tıklar.");
    }

    @Then("siparisin fatura detayina ulasilabildigi dogrulanir")
    public void siparisinFaturaDetayinaUlasilabildigiDogrulanir() {

        commonMethod.logMessageAndAssert("Fatura detayına ulaşıldı.",
                "Fatura detayına ulaşılamadı",
                () -> orderHistoryPage.getInvoiceTitle().isDisplayed());

    }

    @Then("siparisin iptal oldugu dogrulanir")
    public void siparisinIptalOlduguDogrulanir() throws InvalidMidiDataException {
        ReusableMethods.wait(1);
        OptionsMet.swipeInLoop(300,600,300,1800,1);

        commonMethod.logMessageAndAssert("Siparişin iptal edildiği doğrulandı.",
                "Siparişin iptal edildiği doğrulanamadı.",
                () -> orderHistoryPage.getOrderCanceledTitle().isDisplayed());
    }
}
