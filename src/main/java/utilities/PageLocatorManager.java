package utilities;

import Page.*;
import org.openqa.selenium.WebElement;

public class PageLocatorManager {

    public static WebElement getElement(String pageName, String elementName) {
        switch (pageName.toLowerCase()) {
            case "homepage":
                return new HomePage().getElement(elementName);
            case "categoriespage":
                return new CategoriesPage().getElement(elementName);
            case "profilepage":
                return new ProfilePage().getElement(elementName);
            case "querycartpage":
                return new QueryCardPage().getElement(elementName);
            case "shippinginformationpage":
                return new ShippingInformationPage().getElement(elementName);
            case "paymentinformationpage":
                return new PaymentInformationPage().getElement(elementName);

            default:
                throw new IllegalArgumentException("Page Bulunamadi: " + pageName);
        }
    }
}
