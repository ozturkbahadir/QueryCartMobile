package utilities;

import Page.QueryCardPage;
import org.junit.Assert;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.function.Supplier;

import static org.junit.Assert.assertTrue;
import static utilities.Driver.getAppiumDriver;

public class CommonMethod {

    QueryCardPage queryCardPage = new QueryCardPage();
    ExcelReader excelReader = new ExcelReader("src/test/resources/TestData.xlsx");
    private static final Logger logger = LoggerFactory.getLogger(CommonMethod.class);
    Actions actions = new Actions(getAppiumDriver());


    public void clickAndSendKeys(WebElement element, String context) {
        element.click();
        element.clear();
        element.sendKeys(context);
    }

    public static void clickAndVerify(WebElement element) {
        assertTrue(element.isDisplayed());
        assertTrue(element.isEnabled());
        element.click();
    }

    public void adminLogin(String adminName) {
        queryCardPage.getUseEmailInsteadButton().click();
        List<List<String>> datalar = excelReader.readSheet("Admin Info");

        for (int i = 1; i < datalar.size(); i++) {

            String adminEmail = datalar.get(i).get(0);

            if (adminEmail.contains(adminName)) {

                System.out.println("Admin info " + i + ".data ile eşleşti.");
                clickAndSendKeys(queryCardPage.getPhoneAndEmailTextBox(), adminEmail);
                logger.info("Email textbox'a " + adminEmail + "girildi");

                ReusableMethods.wait(1);

                String password = datalar.get(1).get(1);
                clickAndSendKeys(queryCardPage.getPasswordTextBox(), password);
                logger.info("Password textbox'a " + password + "girildi");

                queryCardPage.getSignInLoginButton().click();
                logger.info("Admin girişi başarılı şekilde gerçekleşti.");
                break;
            }
        }
    }

    public void customerLogin(String customerName) {


        queryCardPage.getUseEmailInsteadButton().click();
        List<List<String>> datalar = excelReader.readSheet("Kullanıcı Info");

        for (int i = 1; i < datalar.size(); i++) {

            String customerEmail = datalar.get(i).get(0);

            if (customerEmail.contains(customerName)) {
                System.out.println("Customer info " + i + ".data ile eşleşti.");
                clickAndSendKeys(queryCardPage.getPhoneAndEmailTextBox(), customerEmail);
                logger.info("Email textbox'a " + customerEmail + "girildi");

                ReusableMethods.wait(1);

                String password = datalar.get(1).get(1);
                clickAndSendKeys(queryCardPage.getPasswordTextBox(), password);
                logger.info("Password textbox'a " + password + "girildi");

                queryCardPage.getSignInLoginButton().click();
                logger.info("Customer girişi başarılı şekilde gerçekleşti.");
                break;
            }
        }
    }

    public void loggerMessageAndAssert(String successMessage, String errorMessage, boolean control) {

        try {
            Assert.assertTrue(control);

            LoggerHelper.info(successMessage);
        } catch (NoSuchElementException e) {
            LoggerHelper.error(errorMessage);
            Assert.assertTrue(control);
        }
    }

    public void logMessageAndAssert(String successMessage, String errorMessage, Supplier<Boolean> condition){

        try {
            boolean result = condition.get();
            Assert.assertTrue(result); // sorgu doğruysa eğer, info mesajını yazdırır.
            LoggerHelper.info(successMessage);
        } catch (NoSuchElementException e) {
            LoggerHelper.error(errorMessage); // eğer sorgu yanlışsa, catch içerisine gelecek ve log'a error mesajı gönderecek
            Assert.fail(errorMessage); // kodu durdurmak için yeniden assert'ledik ve test devam etmedi.
        }
    }


    /*
        HOCANIN METOTLAR
     */

    public void Login(String phoneNumber, String password) {
        Actions actions = new Actions(getAppiumDriver());
        clickAndSendKeys(queryCardPage.getPhoneAndEmailTextBox(), ConfigReader.getProperty(phoneNumber));
        // ConfigReader.getProperty(phoneNumber) --> excel'de oluşturulan data buraya eklenebilir.

        // Telefon numarası alanından sonra Tab ile şifre alanına geç
        actions.sendKeys(Keys.TAB).perform();
        actions.sendKeys(ConfigReader.getProperty(password)).perform();
        ReusableMethods.wait(1);

        // Şifre alanından sonra Tab ile "remember me" checkbox'ına geç
        actions.sendKeys(Keys.TAB).perform();
        queryCardPage.getSignInLoginButton().click();
    }


}
