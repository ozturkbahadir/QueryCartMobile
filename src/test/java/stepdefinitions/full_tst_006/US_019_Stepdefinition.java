package stepdefinitions.full_tst_006;

import Page.AddressPage;
import Page.ShippingInformationPage;
import io.cucumber.java.en.And;
import org.openqa.selenium.WebElement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import utilities.*;

import javax.sound.midi.InvalidMidiDataException;
import java.util.List;

public class US_019_Stepdefinition {

    private static final Logger logger = LoggerFactory.getLogger(US_019_Stepdefinition.class);
    ShippingInformationPage shippingInformationPage = new ShippingInformationPage();
    ExcelReader excelReader = new ExcelReader("src/test/resources/TestData.xlsx");
    CommonMethod commonMethod =new CommonMethod();
    AddressPage addressPage =new AddressPage();




    @And("kulllanici  {string}nu test datadan {string} girer.")
    public void kulllaniciNuTestDatadanGirer(String processForm, String dataSought) {
        WebElement inputBox = null;
        List<List<String>> datalar = excelReader.readSheet("Address Data");

        for (int i = 1; i < datalar.size(); i++) {
            String dataName = datalar.get(i).get(0); // 1. sütun (dataName)
            String value = datalar.get(i).get(1);    // 2. sütun (value)

            processForm = processForm.toLowerCase();

            if (processForm.equals("update address formunu")) {

                if(dataName.equals(dataSought)) {

                    switch (dataSought) {
                        case "FullName":
                           inputBox = addressPage.getFullNameTextBox();
                            commonMethod.clickAndSendKeys(inputBox, value);
                             break;
                        case "EmptyFullName":
                           inputBox = addressPage.getFullNameTextBox();
                            commonMethod.clickAndSendKeys(inputBox, value);
                            addressPage.getUpdateAddressButton().click();
                             break;
                        case "Email":
                           inputBox = addressPage.getEmailTextBox();
                            commonMethod.clickAndSendKeys(inputBox, value);
                             break;
                        case "Phone":
                           inputBox = addressPage.getPhoneTextBox();
                            commonMethod.clickAndSendKeys(inputBox, value);
                             break;
                        case "EmptyPhoneNumber":
                           inputBox = addressPage.getPhoneTextBox();
                            commonMethod.clickAndSendKeys(inputBox, value);
                             break;
                        case "ZipCode":
                           inputBox = addressPage.getZipCodeTextBox();
                            commonMethod.clickAndSendKeys(inputBox, value);
                             break;
                        case "Street Address":
                           inputBox = addressPage.getStreetAddressTextBox();
                            commonMethod.clickAndSendKeys(inputBox, value);
                             break;
                        case "Empty Street Address":
                           inputBox = addressPage.getStreetAddressTextBox();
                            commonMethod.clickAndSendKeys(inputBox, value);
                             break;

                        default:
                            throw new IllegalArgumentException("Geçersiz dataSought: " + dataSought);
                    }

                    LoggerHelper.info(dataSought + " data olarak inputbox'a " + value + " girildi");

                    break; // eşleşen veriyi bulduk, döngüyü sonlandırabiliriz
                }

            } else if (processForm.equals("add address formunu")) {

                if(dataName.equals(dataSought)) {

                    switch (dataSought) {
                        case "FullName":
                            inputBox = addressPage.getFullNameTextBox();
                            commonMethod.clickAndSendKeys(inputBox, value);
                            break;
                        case "EmptyFullName":
                            inputBox = addressPage.getFullNameTextBox();
                            commonMethod.clickAndSendKeys(inputBox, value);
                            addressPage.getUpdateAddressButton().click();
                            break;
                        case "Email":
                            inputBox = addressPage.getEmailTextBox();
                            commonMethod.clickAndSendKeys(inputBox, value);
                            break;
                        case "Address":
                            addressPage.getCountryDdmButton().click();
                            ReusableMethods.wait(1);

                            String country = datalar.get(6).get(1);
                            commonMethod.clickAndSendKeys(addressPage.getSearchCountryBox(), country);
                            OptionsMet.touchDown(200,780);
                            ReusableMethods.wait(1);
                            logger.info("Ülke seçildi.");

                            //Şehir Girer
                            addressPage.getStateDdmButton().click();
                            ReusableMethods.wait(1);

                            String city = datalar.get(7).get(1);
                            commonMethod.clickAndSendKeys(addressPage.getSearchStateBox(),city);
                            OptionsMet.touchDown(200,780);
                            ReusableMethods.wait(1);
                            logger.info("Şehir seçildi.");

                            //İlçe Girer
                            addressPage.getDistrictDdmButton().click();
                            ReusableMethods.wait(1);
                            String district = datalar.get(8).get(1);
                            commonMethod.clickAndSendKeys(addressPage.getSearchDistincBox(),district);
                            OptionsMet.touchDown(200,780);
                            ReusableMethods.wait(2);
                            logger.info("İlçe seçildi.");
                            break;

                        case "EmailWithout@":
                            inputBox = addressPage.getEmailTextBox();
                            commonMethod.clickAndSendKeys(inputBox, value);
                            break;
                        case "EmailWithoutTldDomain":
                            inputBox = addressPage.getEmailTextBox();
                            commonMethod.clickAndSendKeys(inputBox, value);
                            break;
                        case "EmailWithoutSldDomain":
                            inputBox = addressPage.getEmailTextBox();
                            commonMethod.clickAndSendKeys(inputBox, value);
                            break;
                        case "EmailWithoutLocalPart":
                            inputBox = addressPage.getEmailTextBox();
                            commonMethod.clickAndSendKeys(inputBox, value);
                            break;
                        case "Phone":
                            inputBox = addressPage.getPhoneTextBox();
                            commonMethod.clickAndSendKeys(inputBox, value);
                            break;
                        case "EmptyPhoneNumber":
                            inputBox = addressPage.getPhoneTextBox();
                            commonMethod.clickAndSendKeys(inputBox, value);
                            break;
                        case "ZipCode":
                            inputBox = addressPage.getZipCodeTextBox();
                            commonMethod.clickAndSendKeys(inputBox, value);
                            break;
                        case "Street Address":
                            inputBox = addressPage.getStreetAddressTextBox();
                            commonMethod.clickAndSendKeys(inputBox, value);
                            break;
                        case "Empty Street Address":
                            inputBox = addressPage.getStreetAddressTextBox();
                            commonMethod.clickAndSendKeys(inputBox, value);
                            break;

                        default:
                            throw new IllegalArgumentException("Geçersiz dataSought: " + dataSought);
                    }
                    LoggerHelper.info(processForm + dataSought + " data olarak inputbox'a " + value + " ile dolduruldu. ");

                    break; // eşleşen veriyi bulduk, döngüyü sonlandırabiliriz
                }
            }
        }
    }
}
