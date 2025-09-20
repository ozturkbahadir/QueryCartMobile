package runner;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.runner.RunWith;
import utilities.LoggerHelper;
import utilities.RenameAllureJsonFiles;


@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/java/features", // Feature dosyalarının yolu
        glue = "stepdefinitions",                // Step Definitions'ın yolu
        plugin = {
                "pretty",                         // Konsolda okunabilir loglar
                "json:target/cucumber.json",
                "html:target/cucumber-reports/cucumber.html", // Cucumber HTML raporu
                "json:target/cucumber-reports/cucumber.json", // JSON raporu (Cucumber HTML için gerekli)
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm" // Allure raporları için plugin
        },
        monochrome = true,                         // Konsol çıktısını daha okunabilir hale getirir
        tags = "@MOBILETEST",                           // Yalnızca belirtilen etiketli senaryolar çalıştırılır
        dryRun = false
)

public class Runner {
        private static final Logger logger = LogManager.getLogger(Runner.class);

        @BeforeClass
        public static void setup() {
                // Test çalışmaya başlamadan önce loglama yapılır
                LoggerHelper.info("Cucumber Test Runner başlatılıyor...");
                RenameAllureJsonFiles.rememberExistingFiles(); // önceden var olan dosyaları hatırla
        }

        @AfterClass
        public static void tearDown() {
                try {
                        Thread.sleep(2000);
                } catch (InterruptedException e) {
                        e.printStackTrace();
                }
                RenameAllureJsonFiles.renameOnlyNewFiles("MOBILE"); // prefix dinamik olmalıysa System.getProperty ile al
        }
}
