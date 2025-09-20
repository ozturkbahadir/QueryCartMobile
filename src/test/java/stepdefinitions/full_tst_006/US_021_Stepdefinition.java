package stepdefinitions.full_tst_006;

import Page.ProfilePage;
import Page.QueryCardPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.junit.Assert;
import org.openqa.selenium.WebElement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import utilities.CommonMethod;
import utilities.ExcelReader;
import utilities.LoggerHelper;

import java.util.List;

public class US_021_Stepdefinition {

    private static final Logger logger = LoggerFactory.getLogger(US_021_Stepdefinition.class);

    QueryCardPage queryCardPage = new QueryCardPage();
    ProfilePage profilePage = new ProfilePage();

    CommonMethod commonMethod = new CommonMethod();
    ExcelReader excelReader = new ExcelReader("src/test/resources/TestData.xlsx");
    String confirmationMessage;

    @And("Kulllanici TestData excelinden {string}i girer")
    public void KulllaniciTestDataExcelindenIGirer(String dataSought) {
        WebElement inputBox = null;
        List<List<String>> datalar = excelReader.readSheet("US_021");

        for (int i = 1; i < datalar.size(); i++) {
            String dataName = datalar.get(i).get(0); // 1. sütun (dataName)
            String value = datalar.get(i).get(1);    // 2. sütun (value)

            if (dataName.equals(dataSought)) {
                switch (dataSought) {

                    case "phoneNumber":
                        inputBox = queryCardPage.getPhoneAndEmailTextBox();
                        commonMethod.clickAndSendKeys(inputBox, value);
                        break;
                    case "phoneEmpty":
                        inputBox = profilePage.getEditPhoneBox();
                        commonMethod.clickAndSendKeys(inputBox, value);
                        break;
                    case "validPhone":
                        inputBox = profilePage.getEditPhoneBox();
                        commonMethod.clickAndSendKeys(inputBox, value);
                        break;
                    case "password":
                        inputBox = queryCardPage.getPasswordTextBox();
                        commonMethod.clickAndSendKeys(inputBox, value);
                        break;
                    case "fullName":
                        inputBox = profilePage.getEditFullNameBox();
                        commonMethod.clickAndSendKeys(inputBox, value);
                        break;
                    case "fullNameEmpty":
                        inputBox = profilePage.getEditFullNameBox();
                        commonMethod.clickAndSendKeys(inputBox, value);
                        break;
                    case "validEmail":
                        inputBox = profilePage.getEditEmailBox();
                        commonMethod.clickAndSendKeys(inputBox, value);
                        break;
                    case "emailEmpty":
                        inputBox = profilePage.getEditEmailBox();
                        commonMethod.clickAndSendKeys(inputBox, value);
                        break;
                    case "emailWithout@":
                        inputBox = profilePage.getEditEmailBox();
                        commonMethod.clickAndSendKeys(inputBox, value);
                        break;
                    case "emailWithoutTldDomain":
                        inputBox = profilePage.getEditEmailBox();
                        commonMethod.clickAndSendKeys(inputBox, value);
                        break;
                    case "emailWithoutSldDomain":
                        inputBox = profilePage.getEditEmailBox();
                        commonMethod.clickAndSendKeys(inputBox, value);
                        break;
                    case "emailWithoutLocalPart":
                        inputBox = profilePage.getEditEmailBox();
                        commonMethod.clickAndSendKeys(inputBox, value);
                        break;


                    default:
                        throw new IllegalArgumentException("Geçersiz dataSought: " + dataSought);
                }

                LoggerHelper.info(dataSought + " data olarak inputbox'a " + value + " girildi");

                break; // eşleşen veriyi bulduk, döngüyü sonlandırabiliriz
            }

        }
    }


    @Then("kulllanici {string} mesajini goruntuleyerek dogrular.")
    public void kulllaniciMesajiniGoruntuleyerekDogrular(String confirmationMessage) {
        confirmationMessage = confirmationMessage.toLowerCase();

        switch (confirmationMessage) {
            case "profileupdatedmessage":
                String expectedMessage = "Profile Updated Successfully";
                String actualMessage = profilePage.getProfileUpdatedMessage().getAttribute("content-desc");
                Assert.assertTrue(actualMessage.contains(expectedMessage));
                break;
            case "emailmustbeerrormessage":
                String expectedErrorMessage = "The email field must be a valid email address.";
                String actualErrorMessage = profilePage.getEmailMustBeErrorMessage().getAttribute("content-desc");
                Assert.assertTrue(actualErrorMessage.contains(expectedErrorMessage));
                break;
            case "pleasetypeyourfullnamemessage":
                String expectedNameMessage = "Please type your full name";
                String actualNameMessage = profilePage.getPleaseTypeYourFullNameMessage().getAttribute("content-desc");
                Assert.assertTrue(actualNameMessage.contains(expectedNameMessage));
                break;
            case "pleasetypeemailmessage":
                String expectedEmailMessage = "Please type email";
                String actualEmailMessage = profilePage.getPleaseTypeEmailMessage().getAttribute("content-desc");
                Assert.assertTrue(actualEmailMessage.contains(expectedEmailMessage));
                break;
            case "pleasetypephonenumbermessage":
                String expectedPhoneMessage = "Please type phone number";
                String actualPhoneMessage = profilePage.getPleaseTypePhoneNumberMessage().getAttribute("content-desc");
                Assert.assertTrue(actualPhoneMessage.contains(expectedPhoneMessage));
                break;

            default:
                throw new IllegalArgumentException("Geçersiz dogrulma mesaji : " + confirmationMessage);
        }

        LoggerHelper.info(confirmationMessage + " mesaji goruntulenerek "  + " dogrulandi.");

    }

}



