package Page;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import lombok.Getter;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

import static utilities.Driver.getAppiumDriver;

@Getter
public class OrderHistoryPage {

    public OrderHistoryPage() {
        PageFactory.initElements(new AppiumFieldDecorator(getAppiumDriver()), this);
    }

    @AndroidFindBy(xpath = "//*[@content-desc='Order History']")
    private WebElement orderHistoryTitle;

    @AndroidFindBy(xpath = "(//*[@class='android.widget.ImageView'])[2]")
    private WebElement firstOrder;

    @AndroidFindBy(xpath = "(//*[@class='android.widget.ImageView'])")
    private List<WebElement> orders;

    //---------- Order Details ----------

    @AndroidFindBy(xpath = "//*[@content-desc='Order Details']")
    private WebElement orderDetailsTitle;

    @AndroidFindBy(xpath = "//*[@content-desc='Order ID:']")
    private WebElement orderIdTitle;

    @AndroidFindBy(xpath = "//*[@content-desc='Download Receipt']")
    private WebElement downloadReceipt;

    @AndroidFindBy(xpath = "//*[@content-desc='Cancel Order']")
    private WebElement cancelOrder;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Return Request']")
    private WebElement requestReturnInOrderDetails;

    @AndroidFindBy(xpath = "//*[@content-desc='Order Canceled']")
    private WebElement orderCanceledTitle;

    //---------- Invoice ----------

    @AndroidFindBy(xpath = "(//*[@content-desc='QueryCart - Shop Smarter, Live Better'])[1]")
    private WebElement invoiceTitle;

    @AndroidFindBy(xpath = "//*[@content-desc='Print Invoice']")
    private WebElement printInvoiceButton;

    // ------------------ Request Return ---------------

    @AndroidFindBy(xpath = "(//*[@class='android.widget.ImageView'])[2]")
    private WebElement productSelectRequestReturn;

    @AndroidFindBy(xpath = "//*[@class='android.widget.EditText']")
    private WebElement returnNoteTextBox;

    @AndroidFindBy(xpath = "(//*[@class='android.view.View'])[17]")
    private WebElement returnAttachmentBox;

    @AndroidFindBy(xpath = "(//*[@class='android.view.View'])[14]")
    private WebElement returnReasonDropdown;

    @AndroidFindBy(xpath = "(//*[@class='android.widget.Button'])[3]")
    private WebElement returnReasonOption;

    @AndroidFindBy(xpath = "(//android.view.View[@content-desc=\"Request Return\"])[2]")
    private WebElement requestReturnInRequestReturn;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Please write return note']")
    private WebElement requiredFieldMessage;

    @AndroidFindBy(xpath = "(//android.widget.ImageView[@resource-id=\"com.google.android.documentsui:id/app_icon\"])[3]")
    private WebElement googlePhotosInRequestReturn;

    @AndroidFindBy(xpath = "//android.view.View[@resource-id=\"com.google.android.apps.photos:id/image\"]")
    private WebElement photoFirstInRequestReturn;

    @AndroidFindBy(xpath = "(//*[@class='android.view.ViewGroup'])[3]")
    private WebElement photoSecondInRequestReturn;

    @AndroidFindBy(xpath = "//android.widget.Button[@content-desc=\"Done\"]\n")
    private WebElement doneInRequestReturn;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Return Orders\"]")
    private WebElement returnOrdersTitle;






}
