package Page;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import lombok.Getter;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import static utilities.Driver.getAppiumDriver;

@Getter
public class ProfilePage {

    public ProfilePage() {

        PageFactory.initElements(new AppiumFieldDecorator(getAppiumDriver()), this);
    }

    @AndroidFindBy(xpath = "//*[@content-desc='My Account']")
    private WebElement myAccountButton;

    @AndroidFindBy(xpath = "//*[@content-desc='Order History']")
    private WebElement orderHistoryButton;

    @AndroidFindBy(xpath = "//*[@content-desc='Address']")
    private WebElement addressButton;

    @AndroidFindBy(accessibility = "Return Orders")
    private WebElement returnOrdersButton;

    @AndroidFindBy(accessibility = "Edit Profile")
    private WebElement editProfileButton;

    @AndroidFindBy(accessibility = "Change Password")
    private WebElement changePasswordButton;

    @AndroidFindBy(accessibility = "App Download")
    private WebElement appDownloadButton;

    @AndroidFindBy(accessibility = "Logout")
    private WebElement logoutButton;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Sign In']")
    private WebElement signInButton;

    // My Account Page

    @AndroidFindBy(accessibility = "Total Orders")
    private WebElement totalOrdersSum;

    @AndroidFindBy(accessibility = "Total Completed")
    private WebElement totalCompletedSum;

    @AndroidFindBy(accessibility = "Total Returnd")
    private WebElement totalReturndSum;

    @AndroidFindBy(accessibility = "Wallet Balance")
    private WebElement walletBalanceSum;

    @AndroidFindBy(accessibility = "Order History")
    private WebElement orderHistorySum;

    // Change Password Page

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.EditText\").instance(0)")
    private WebElement oldPasswordBox;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.EditText\").instance(1)")
    private WebElement newPasswordBox;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.EditText\").instance(2)")
    private WebElement confirmPasswordBox;

    @AndroidFindBy(uiAutomator = "new UiSelector().description(\"Save Changes\")")
    private WebElement saveChangesButton;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Change Password\n" +
            "Password Updated Successfully\"]")
    private WebElement changePasswordSuccessfullyMessage;

    //-----Edit Profile Page
    @AndroidFindBy(accessibility = "Edit Profile")
    private WebElement editProfilePageButton;

    @AndroidFindBy(xpath = "(//*[@class='android.widget.EditText'])[1]")
    private WebElement editFullNameBox;

    @AndroidFindBy(xpath = "(//*[@class='android.widget.EditText'])[2]")
    private WebElement editEmailBox;

    @AndroidFindBy(xpath = "(//*[@class='android.widget.EditText'])[3]")
    private WebElement editPhoneBox;

    @AndroidFindBy(accessibility = "Save Changes")
    private WebElement editSaveChangesButton;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"PROFILE_UPDATE\n" +
            "Profile Updated Successfully\"]")
    private WebElement profileUpdatedMessage;

    @AndroidFindBy(accessibility = "Please type your full name")
    private WebElement pleaseTypeYourFullNameMessage;

    @AndroidFindBy(accessibility = "Please type email")
    private WebElement pleaseTypeEmailMessage;

    @AndroidFindBy(accessibility = "Please type phone number")
    private WebElement pleaseTypePhoneNumberMessage;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Error\n" +
            "The email field must be a valid email address.\"]")
    private WebElement emailMustBeErrorMessage;



    public WebElement getElement(String elementName) {
        switch (elementName.toLowerCase()) {
            case "myaccountbutton":
                return myAccountButton;
            case "orderhistorybutton":
                return orderHistoryButton;
            case "returnordersbutton":
                return returnOrdersButton;
            case "editprofilebutton":
                return editProfileButton;
            case "changepasswordbutton":
                return changePasswordButton;
            case "addressbutton":
                return addressButton;
            case "appdownloadbutton":
                return appDownloadButton;
            case "logout":
                return logoutButton;
            case "totalorderssum":
                return totalOrdersSum;
            case "totalcompletedsum":
                return totalCompletedSum;
            case "totalreturndsum":
                return totalReturndSum;
            case "walletbalancesum":
                return walletBalanceSum;
            case "orderhistorysum":
                return orderHistorySum;
            case "oldpasswordbox":
                return oldPasswordBox;
            case "newpasswordbox":
                return newPasswordBox;
            case "confirmpasswordbox":
                return confirmPasswordBox;
            case "savechangesbutton":
                return saveChangesButton;
            case "changepasswordsuccessfully":
                return changePasswordSuccessfullyMessage;

            case "editprofilepagebutton":
                return editProfilePageButton;
            case "editfullnamebox":
                return editFullNameBox;
            case "editemailbox":
                return editEmailBox;
            case "editphonebox":
                return editPhoneBox;
            case "editsavechangesbutton":
                return editSaveChangesButton;
            case "profileupdatedmessage":
                return profileUpdatedMessage;
            case "emailmustbeerrormessage":
                return emailMustBeErrorMessage;


            default:
                throw new IllegalArgumentException("Gecersiz element: " + elementName);
        }
    }

}
