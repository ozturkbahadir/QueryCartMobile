package Page;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import lombok.Getter;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

import static utilities.Driver.getAppiumDriver;

@Getter
public class MostPopularPage {

    public MostPopularPage () {

        PageFactory.initElements(new AppiumFieldDecorator(getAppiumDriver()), this);
    }

    @AndroidFindBy( xpath = "(//*[@class='android.widget.ImageView'])[1]")
    private WebElement backButton;

    @AndroidFindBy (xpath = "(//*[@class='android.view.View'])[10]")
    private WebElement urunVarMi;

    @AndroidFindBy (xpath = "(//*[@class='android.view.View'])[7]")
    private WebElement icerikSorgu;

    @AndroidFindBy (xpath = "(//*[@class='android.widget.ImageView'])[3]")
    private WebElement ilkUrunWLIcon;

    @AndroidFindBy (uiAutomator = "new UiSelector().className(\"android.view.View\").instance(8)")
    private List<WebElement> allContent;

}
