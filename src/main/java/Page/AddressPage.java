package Page;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import lombok.Getter;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

import static utilities.Driver.getAppiumDriver;

@Getter
public class AddressPage {

    public AddressPage() {
        PageFactory.initElements(new AppiumFieldDecorator(getAppiumDriver()), this);
    }

    @AndroidFindBy(xpath = "//*[@content-desc='Address']")
    private WebElement addressButton;

    // ***********************************************
    @AndroidFindBy(xpath = "//*[@content-desc='Address']")
    private WebElement addressTitle;

    @AndroidFindBy(xpath = "(//*[@class='android.widget.ImageView'])[2]")
    private WebElement updateIcon;

    @AndroidFindBy(xpath = "(//*[@class='android.widget.ImageView'])[3]")
    private WebElement deleteIcon;

    @AndroidFindBy(xpath = "//*[@content-desc='Delete']")
    private WebElement deleteButton;

    @AndroidFindBy(xpath = "//*[@content-desc='Add New Address']")
    private WebElement addNewAddressButton;

    @AndroidFindBy(xpath = "//*[@class='android.widget.ImageView']")
    private List<WebElement> registeredAddresses;

    //---------- ADD&UPDATE ADDRESS FORM ----------

    @AndroidFindBy(xpath = "//*[@content-desc='Add New Address']")
    private WebElement addNewAddressTitle;

    @AndroidFindBy(xpath = "(//*[@content-desc='Update Address'])[1]")
    private WebElement updateAddressTitle;

    @AndroidFindBy(xpath = "(//*[@class='android.widget.EditText'])[1]")
    private WebElement fullNameTextBox;

    @AndroidFindBy(xpath = "(//*[@class='android.widget.EditText'])[2]")
    private WebElement emailTextBox;

    @AndroidFindBy(xpath = "(//*[@class='android.widget.EditText'])[3]")
    private WebElement PhoneTextBox;

    @AndroidFindBy(xpath = "//*[@class='android.widget.ImageView']")
    private WebElement countryCodeDdmButton;

    @AndroidFindBy(xpath = "(//*[@package='com.wise.querycart'])[21]")
    private WebElement countryDdmButton;

    @AndroidFindBy(xpath = "(//*[@package='com.wise.querycart'])[22]")
    private WebElement stateDdmButton;

    @AndroidFindBy(xpath = "(//*[@package='com.wise.querycart'])[23]")
    private WebElement districtDdmButton;

    @AndroidFindBy(xpath = "(//*[@class='android.widget.EditText'])[4]")
    private WebElement zipCodeTextBox;

    @AndroidFindBy(xpath = "(//*[@package='com.wise.querycart'])[24]")
    private WebElement streetAddressTextBox;

    @AndroidFindBy(xpath = "//*[@content-desc='Add Address']")
    private WebElement addAddressButton;

    @AndroidFindBy(xpath = "(//*[@package='com.wise.querycart'])[25]")
    private WebElement updateAddressButton;

    @AndroidFindBy(xpath = "//*[@content-desc='Cancel']")
    private WebElement cancelButton;

    @AndroidFindBy(xpath = "//*[@hint='Search Country']")
    private WebElement searchCountryBox;

    @AndroidFindBy(xpath = "//*[@hint='Search State']")
    private WebElement searchStateBox;

    @AndroidFindBy(xpath = "//*[@hint='Search City']")
    private WebElement searchDistincBox;

    @AndroidFindBy(xpath = "//*[@content-desc=\"Enter Valid Email Address\"]")
    private WebElement emailErrorMessage;

    @AndroidFindBy(xpath = "//*[@content-desc='+376']")
    private WebElement countryCode376;

    @AndroidFindBy(xpath = "//*[@content-desc='+61']")
    private WebElement countryCode61;

    //----------------CEREN-----------

    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Success\n" +
            "Address Updated Successfully!\"]")
    private WebElement addressUpdatedMessage;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Success\n" +
            "Address Added Successfully!\"]")
    private WebElement addressAddedMessage;

    @AndroidFindBy(xpath = "//*[@content-desc='This field is required']")
    private WebElement requiredMessage;

    @AndroidFindBy(accessibility = "Enter Valid Email Address")
    private WebElement enterValidEmailAddressMessage;

    public WebElement getElement(String elementName) {
        switch (elementName.toLowerCase()) {
            case "updateaddressbutton":
                return updateAddressButton;
            case "addaddressbutton":
                return addAddressButton;
            case "addressupdatedmessage":
                return addressUpdatedMessage;
            case "addressaddedmessage":
                return addressAddedMessage;
            case "requiredmessage":
                return requiredMessage;
            case "entervalidemailaddressmessage":
                return enterValidEmailAddressMessage;

            default:
                throw new IllegalArgumentException("Gecersiz Element: " + elementName);
        }
    }

}
