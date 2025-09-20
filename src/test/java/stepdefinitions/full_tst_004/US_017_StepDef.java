package stepdefinitions.full_tst_004;

import Page.AddressPage;
import Page.OrderHistoryPage;
import Page.ProfilePage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utilities.*;

import javax.sound.midi.InvalidMidiDataException;
import java.util.List;

public class US_017_StepDef {

    ExcelReader excelReader = new ExcelReader("src/test/resources/TestData.xlsx");

    AddressPage addressPage = new AddressPage();
    CommonMethod commonMethod = new CommonMethod();
    ProfilePage profilePage = new ProfilePage();
    OrderHistoryPage orderHistoryPage = new OrderHistoryPage();

    int mevcutKayitliAdresSayisi;
    int guncelKayitliAdresSayisi;
    String fullName;
    String email;
    String phone;
    String country;
    String city;
    String district;
    String zipCode;
    String streetAddress;
    List<List<String>> datalar = excelReader.readSheet("Valid Address Data");

    // -------- FORM DOLDURMA METOTLARI --------
    public void fillFullnameFromData(int excelPersonIndex){
        //FullName girer
        fullName = datalar.get(1).get(excelPersonIndex);
        commonMethod.clickAndSendKeys(addressPage.getFullNameTextBox(),fullName);
        LoggerHelper.info("Fullname'e geçerli değer girildi.");
    }

    public void fillEmailFromData(int excelPersonIndex){
        //Email girer
        email = datalar.get(2).get(excelPersonIndex);
        commonMethod.clickAndSendKeys(addressPage.getEmailTextBox(),email);
        LoggerHelper.info("Email'e geçerli değer girildi.");
    }

    public void fillCountryCodeFromData(){
        //CountryCode girer
        addressPage.getCountryCodeDdmButton().click();
        addressPage.getCountryCode376().click();
        LoggerHelper.info("Country kod seçildi");
    }

    public void fillPhoneFromData(int excelPersonIndex){
        //Phone girer
        phone = datalar.get(3).get(excelPersonIndex);
        commonMethod.clickAndSendKeys(addressPage.getPhoneTextBox(),phone);
        LoggerHelper.info("Phone box'a geçerli değer girildi.");
        ReusableMethods.wait(1);
    }

    public void fillCountryFromData(int excelPersonIndex){
        //Ülke girer
        addressPage.getCountryDdmButton().click();
        ReusableMethods.wait(1);

        country = datalar.get(4).get(excelPersonIndex);
        commonMethod.clickAndSendKeys(addressPage.getSearchCountryBox(), country);
        OptionsMet.touchDown(200,780);
        ReusableMethods.wait(1);
        LoggerHelper.info("Ülke seçildi.");
    }

    public void fillCityFromData(int excelPersonIndex){
        //Şehir Girer
        addressPage.getStateDdmButton().click();
        ReusableMethods.wait(1);

        city = datalar.get(5).get(excelPersonIndex);
        commonMethod.clickAndSendKeys(addressPage.getSearchStateBox(),city);
        OptionsMet.touchDown(200,780);
        ReusableMethods.wait(1);
        LoggerHelper.info("Şehir seçildi.");
    }

    public void fillDistrictFromData(int excelPersonIndex){
        //İlçe Girer
        addressPage.getDistrictDdmButton().click();
        ReusableMethods.wait(1);

        district = datalar.get(6).get(excelPersonIndex);
        commonMethod.clickAndSendKeys(addressPage.getSearchDistincBox(),district);
        OptionsMet.touchDown(200,780);
        ReusableMethods.wait(2);
        LoggerHelper.info("İlçe seçildi.");
    }

    public void fillZipCodeFromData(int excelPersonIndex){
        //ZipCode girer
        zipCode = datalar.get(7).get(excelPersonIndex);
        commonMethod.clickAndSendKeys(addressPage.getZipCodeTextBox(),zipCode);
        LoggerHelper.info("Zipcode girildi.");
        ReusableMethods.wait(2);
    }

    public void fillStreetAddressFromData(int excelPersonIndex) throws InvalidMidiDataException {
        //Street Address girer
        streetAddress = datalar.get(8).get(excelPersonIndex);
        ReusableMethods.wait(1);
        OptionsMet.swipeInLoop(300,1550,300,500,1);
        ReusableMethods.wait(2);
        commonMethod.clickAndSendKeys(addressPage.getStreetAddressTextBox(),streetAddress);
        ReusableMethods.wait(1);
        LoggerHelper.info("Street Address girildi.");
    }

    @Then("dashboard sidebardaki {string} basliginin gorunur ve aktif oldugunu dogrular")
    public void dashboard_sidebardaki_basliginin_gorunur_ve_aktif_oldugunu_dogrular(String title) {
        title = title.toLowerCase();

        switch (title){
            case "address":

                commonMethod.logMessageAndAssert("'Address' butonunun varlığı doğrulandı.",
                        "'Address' butonu görünür değildir.'",
                        () -> addressPage.getAddressButton().isDisplayed());

                profilePage.getAddressButton().click();
                LoggerHelper.info("'Address' butonuna tıklandı.");
                commonMethod.logMessageAndAssert("'Address' başlığının varlığı doğrulandı.",
                        "'Address' başlığının varlığı doğrulanamadı.",
                        () -> addressPage.getAddressTitle().isDisplayed());
                break;

            case "order history":

                commonMethod.logMessageAndAssert("'Order History' butonunun varlığı doğrulandı.",
                        "'Order History' butonunun varlığı doğrulanamadı.",
                        () -> profilePage.getOrderHistoryButton().isDisplayed());

                profilePage.getOrderHistoryButton().click();
                LoggerHelper.info("'Order History' butonuna tıklandı.");

                commonMethod.logMessageAndAssert("'Order History' başlığının varlığı doğrulandı.",
                        "'Order History' başlığının varlığı doğrulanamadı.",
                        () -> orderHistoryPage.getOrderHistoryTitle().isDisplayed());
                break;

        }

    }

    @When("{string} butonuna tiklar")
    public void butonuna_tiklar(String title) throws InvalidMidiDataException {
        title = title.toLowerCase();

        switch (title){
            case "address":
                addressPage.getAddressButton().click();
                LoggerHelper.info("Address butonuna tıklandı.");
                ReusableMethods.wait(1);
                break;

            case "update address":
                addressPage.getUpdateAddressButton().click();
                LoggerHelper.info("Update butonuna tıklanıldı.");
                ReusableMethods.wait(1);
                break;

            case "add address":
                addressPage.getAddAddressButton().click();
                LoggerHelper.info("Add Address butonuna tıklanıldı.");
                ReusableMethods.wait(1);
                break;

            case "order history":
                profilePage.getOrderHistoryButton().click();
                LoggerHelper.info("Order History butonuna tıklanıldı.");
                ReusableMethods.wait(1);
                break;

            case "download receipt":
                OptionsMet.swipeInLoop(300,1800,300,600,1);
                ReusableMethods.wait(1);
                orderHistoryPage.getDownloadReceipt().click();
                LoggerHelper.info("Download Receipt butonuna tıklanıldı.");
                break;

            case "cancel order":
                ReusableMethods.wait(2);
                OptionsMet.swipeInLoop(300,1800,300,600,1);
                ReusableMethods.wait(1);
                orderHistoryPage.getCancelOrder().click();
                LoggerHelper.info("Cancel order butonuna tıklanıldı.");
                break;
        }

    }

    @Then("kayitli adreslerin ve Add New Address butonunun varligini sorgular")
    public void kayitliAdreslerinVeAddNewAddressButonununVarliginiSorgular() {

        commonMethod.logMessageAndAssert("'Add New Address' butonunun varlığı doğrulandı.",
                "'Add New Address' butonunun varlığı doğrulanamadı.",
                () -> addressPage.getAddNewAddressButton().isDisplayed());

        addressPage.getUpdateIcon().click();
        LoggerHelper.info("'Address Update' ikonuna tıklanıldı.");

        commonMethod.logMessageAndAssert("İlk sıradaki kayıtlı adresin varlığı doğrulandı.",
                "Kayıtlı adres mevcut değil.",
                () -> addressPage.getCancelButton().isDisplayed());
    }

    @When("{string} {string} tiklar")
    public void Tiklar(String elementName, String component) {

        elementName = elementName.toLowerCase();

        switch (elementName){
            case "delete":
                mevcutKayitliAdresSayisi = (addressPage.getRegisteredAddresses().size()-2)/2;
                // list'in içinde icon dışında iki tane element var. önce onları çıkardık.
                // daha sonra, her kayıtlı adres, 2 adet icona sahip olduğu için(delete&update)
                // kalan sayıyı 2'ye bölerek, kayıtlı adres sayısını buluruz.

                addressPage.getDeleteIcon().click();
                LoggerHelper.info("Kayıtlı adresin delete iconuna tıklanır.");

                addressPage.getDeleteButton().click();
                LoggerHelper.info("Delete butonuna tıklanır.");
                break;

            case "update":
                addressPage.getUpdateIcon().click();
                LoggerHelper.info("Update butonuna tıklanır.");
                break;

            case "add new address":
                mevcutKayitliAdresSayisi = (addressPage.getRegisteredAddresses().size()-2)/2;
                addressPage.getAddNewAddressButton().click();
                LoggerHelper.info("Add New Address butonuna tıklanır.");
                break;

            case "shopping history":
                OptionsMet.touchDown(1250,700);
                LoggerHelper.info("Shopping history iconuna tıklanır.");
                break;

            default:
                System.out.println("Tıklanacak element mevcut değil.");
                break;
        }
    }

    @Then("adresin {string} islemini dogrular")
    public void AdresinIsleminiDogrular(String operation) throws InvalidMidiDataException {
        operation = operation.toLowerCase();
        ReusableMethods.wait(1);

        switch (operation){
            case "delete":
                guncelKayitliAdresSayisi = (addressPage.getRegisteredAddresses().size()-2)/2;

                commonMethod.logMessageAndAssert("Ürün silme işlemi doğrulandı.",
                        "Ürün silinemedi.",
                        () -> mevcutKayitliAdresSayisi>guncelKayitliAdresSayisi);
                break;

            case "update":
                addressPage.getUpdateIcon().click();
                LoggerHelper.info("Update iconuna tıklanıldı.");
                ReusableMethods.wait(1);
                addressPage.getFullNameTextBox().click();

                // DATALARDAKİ VERİ İLE UPDATE EDİLEBİLDİĞİNİ DOĞRULAMAK İÇİN HER BOX'I KARŞILAŞTIRILDI.
                String actualFullName = addressPage.getFullNameTextBox().getText();
                String expectedFullName = fullName;
                commonMethod.logMessageAndAssert("Fullname alanının update edildiği doğrulandı.",
                        "Fullname alanının update edildiği doğrulanamadı.",
                        () -> expectedFullName.equals(actualFullName));
                System.out.println(expectedFullName+"-"+actualFullName);

                String actualEmail = addressPage.getEmailTextBox().getText();
                String expectedEmail = email;
                commonMethod.logMessageAndAssert("Email alanının update edildiği doğrulandı.",
                        "Email alanının update edildiği doğrulanamadı.",
                        () -> expectedEmail.equals(actualEmail));
                System.out.println(expectedEmail+"-"+actualEmail);

                commonMethod.logMessageAndAssert("Country code alanının update edildiği doğrulandı.",
                        "Country code alanının update edildiği doğrulanamadı.",
                        () -> addressPage.getCountryCode376().isDisplayed());

                String actualPhoneNo = addressPage.getPhoneTextBox().getText();
                String expectedPhoneNo = phone;
                commonMethod.logMessageAndAssert("Phone alanının update edildiği doğrulandı.",
                        "Phone alanının update edildiği doğrulanamadı.",
                        () -> expectedPhoneNo.equals(actualPhoneNo));
                System.out.println(expectedPhoneNo+"-"+actualPhoneNo);

                String actualCountry = addressPage.getCountryDdmButton().getAttribute("content-desc");
                String expectedCountry = country;
                commonMethod.logMessageAndAssert("Country alanının update edildiği doğrulandı.",
                        "Country alanının edildiği doğrulanamadı.",
                        () -> expectedCountry.equals(actualCountry));
                System.out.println(expectedCountry+"-"+actualCountry);

                String actualCity = addressPage.getStateDdmButton().getAttribute("content-desc");
                String expectedCity = city;
                commonMethod.logMessageAndAssert("City alanının update edildiği doğrulandı.",
                        "City alanının update edildiği doğrulanamadı.",
                        () -> expectedCity.equals(actualCity));
                System.out.println(expectedCity+"-"+actualCity);

                String actualDistrict = addressPage.getDistrictDdmButton().getAttribute("content-desc");
                String expectedDistrict = district;
                commonMethod.logMessageAndAssert("District alanının update edildiği doğrulandı.",
                        "District alanının update edildiği doğrulanamadı.",
                        () -> expectedDistrict.equals(actualDistrict));
                System.out.println(expectedDistrict+"-"+actualDistrict);

                String actualZipCode = addressPage.getZipCodeTextBox().getText();
                String expectedZipCode = zipCode;
                commonMethod.logMessageAndAssert("Zip code alanının update edildiği doğrulandı.",
                        "Zip code alanının edildiği doğrulanamadı.",
                        () -> expectedDistrict.equals(actualDistrict));
                System.out.println(expectedZipCode+"-"+actualZipCode);

                OptionsMet.swipeInLoop(300,1700,300,700,1);
                ReusableMethods.wait(1);

                String actualStreetAddress = addressPage.getStreetAddressTextBox().getText();
                String expectedStreetAddress = streetAddress;
                commonMethod.logMessageAndAssert("Street Address alanının update edildiği doğrulandı.",
                        "Street Address alanının update edildiği doğrulanamadı.",
                        () -> expectedStreetAddress.equals(actualStreetAddress));
                System.out.println(expectedStreetAddress+"-"+actualStreetAddress);
                break;

            case "update failed":

                commonMethod.logMessageAndAssert("Adresin update edilemediği doğrulandı.",
                        "Adres update edildi!.",
                        () -> addressPage.getUpdateAddressButton().isDisplayed());
                ReusableMethods.wait(1);
                break;

            case "add":
                guncelKayitliAdresSayisi = (addressPage.getRegisteredAddresses().size()-2)/2;

                commonMethod.logMessageAndAssert("Ürün ekleme işlemi doğrulandı.",
                        "Ürün eklenemedi.",
                        () -> mevcutKayitliAdresSayisi<guncelKayitliAdresSayisi);
                break;

            case "add failed":

                commonMethod.logMessageAndAssert("Adres 'add failed' işlemi doğrulandı.",
                        "Adres eklendi.",
                        () -> addressPage.getAddAddressButton().isDisplayed());

                ReusableMethods.wait(1);
                break;

            default:
                System.out.println("Yapılacak operation mevcut değil.");
                break;
        }

    }

    @And("Adres formundaki alanlar {string} islemi icin Excel verisindeki {int}. kisiye ait bilgilerle doldurulur")
    public void adresFormundakiAlanlarIslemiIcinExcelVerisindekiKisiyeAitBilgilerleDoldurulur(String yapilanIslem,int excelPersonIndex) throws InvalidMidiDataException {

        fillFullnameFromData(excelPersonIndex); //FullName girer

        fillEmailFromData(excelPersonIndex); //Email girer

        fillCountryCodeFromData(); //CountryCode girer

        fillPhoneFromData(excelPersonIndex); //Phone girer

        fillCountryFromData(excelPersonIndex); //Ülke girer

        fillCityFromData(excelPersonIndex); //Şehir Girer

        fillDistrictFromData(excelPersonIndex); //İlçe Girer

        fillZipCodeFromData(excelPersonIndex); //ZipCode girer

        fillStreetAddressFromData(excelPersonIndex); //Street Address girer

    }


    @And("form icerisindeki {string} alani bos birakilarak {string} edilir")
    public void formIcerisindekiAlaniBosBirakilarakEdilir(String secilenTextbox,String yapilanIslem) throws InvalidMidiDataException {
        secilenTextbox = secilenTextbox.toLowerCase();

        switch (secilenTextbox){
            case "fullname":
                commonMethod.clickAndSendKeys(addressPage.getFullNameTextBox(),"");
                LoggerHelper.info("Fullname box'a boş değer girildi.");
                break;

            case "phone":
                commonMethod.clickAndSendKeys(addressPage.getPhoneTextBox(),"");
                LoggerHelper.info("Phone box'a boş değer girildi.");
                break;
            case "street address":
                // klavye açılmadan,sadece form göründüğünde locate'lerin eşleşmesi sorunlu.
                // bu yüzden fullname'e tıklayıp, daha sonra kaydırıp, 'Street Address'e tıkladık.
                addressPage.getFullNameTextBox().click();
                ReusableMethods.wait(1);
                OptionsMet.swipeInLoop(300,1550,300,600,1);
                ReusableMethods.wait(2);
                commonMethod.clickAndSendKeys(addressPage.getStreetAddressTextBox(),"");
                LoggerHelper.info("Street Address box'a boş değer girildi.");
                break;

            default:
                System.out.println("Alan mevcut değil");
                break;
        }
        OptionsMet.swipeInLoop(300,1550,300,600,1);
        addressPage.getUpdateAddressButton().click();
        LoggerHelper.info("'Update Address' butonuna tıklanıldı.");
        ReusableMethods.wait(1);
    }

    @And("form icerisindeki email alanina gecersiz deger girilir ve update edilir")
    public void formIcerisindekiEmailAlaninaGecersizDegerGirilirVeUpdateEdilir() throws InvalidMidiDataException {
        commonMethod.clickAndSendKeys(addressPage.getEmailTextBox(),"@com");
        LoggerHelper.info("Email box'a geçersiz değer girildi.");

        OptionsMet.swipeInLoop(300,1550,300,600,1);
        addressPage.getUpdateAddressButton().click();
        LoggerHelper.info("'Update Address' butonuna tıklanıldı.");
    }


    @When("doldurulan form icerisindeki {string} alanindaki degeri siler")
    public void doldurulanFormIcerisindekiAlanindakiDegeriSiler(String secilenAlan) throws InvalidMidiDataException {
        secilenAlan = secilenAlan.toLowerCase();
        switch (secilenAlan){
            case "fullname":
                OptionsMet.swipeInLoop(300,600,300,1550,1);
                commonMethod.clickAndSendKeys(addressPage.getFullNameTextBox(),"");
                OptionsMet.swipeInLoop(300,1550,300,600,1);
                break;

            case "phone":
                OptionsMet.swipeInLoop(300,600,300,1550,1);
                commonMethod.clickAndSendKeys(addressPage.getPhoneTextBox(),"");
                OptionsMet.swipeInLoop(300,1550,300,600,1);
                break;

            case "street address":
                commonMethod.clickAndSendKeys(addressPage.getStreetAddressTextBox(),"");
                break;

            default:
                System.out.println("Alan mevcut değil.");
        }
        LoggerHelper.info(secilenAlan + " içerisindeki değer silindi.");

    }

    @When("Adres formundaki alanlari country secilmeden Excel verisindeki {int}. kisiye ait bilgilerle doldurulur")
    public void adresFormundakiAlanlariCountrySecilmedenExcelVerisindekiKisiyeAitBilgilerleDoldurulur(int excelPersonIndex) throws InvalidMidiDataException {

        fillFullnameFromData(excelPersonIndex); //FullName girer

        fillEmailFromData(excelPersonIndex);//Email girer

        fillCountryCodeFromData(); //CountryCode girer

        fillPhoneFromData(excelPersonIndex); //Phone girer

        fillZipCodeFromData(excelPersonIndex); //ZipCode girer

        fillStreetAddressFromData(excelPersonIndex); //Street Address girer

    }


    @And("zorunlu alanlar Excel verisindeki {int}. kisiye ait bilgilerle doldurulur ve mail alanina {string} olmadan bir deger girer")
    public void zorunluAlanlarExcelVerisindekiKisiyeAitBilgilerleDoldurulurVeMailAlaninaOlmadanBirDegerGirer(int excelPersonIndex, String email) throws InvalidMidiDataException {

        fillFullnameFromData(excelPersonIndex);  //FullName girer

        fillCountryCodeFromData(); //CountryCode girer

        fillPhoneFromData(excelPersonIndex); //Phone girer

        fillCountryFromData(excelPersonIndex); //Ülke girer

        //Email girer
        switch (email){
            case "@":
                email = "emailgmail.com";
                commonMethod.clickAndSendKeys(addressPage.getEmailTextBox(),email);
                LoggerHelper.info("Email'e geçersiz değer girildi.");
                break;

            case ".com":
                email = "email@gmail";
                commonMethod.clickAndSendKeys(addressPage.getEmailTextBox(),email);
                LoggerHelper.info("Email'e geçersiz değer girildi.");
                break;

            default:
                System.out.println("Yanlış email değeri girildi.");
        }

        fillStreetAddressFromData(excelPersonIndex); //Street Address girer
    }



    @And("zorunlu alanlar Excel verisindeki {int}. kisiye ait bilgilerle doldurulur ve mail alanina {string} ile biten bir deger girer")
    public void zorunluAlanlarExcelVerisindekiKisiyeAitBilgilerleDoldurulurVeMailAlaninaIleBitenBirDegerGirer(int excelPersonIndex, String email) throws InvalidMidiDataException {

        fillFullnameFromData(excelPersonIndex);//FullName girer

        fillCountryCodeFromData(); //CountryCode girer

        fillPhoneFromData(excelPersonIndex); //Phone girer

        fillCountryFromData(excelPersonIndex); //Ülke girer

        switch (email){
            case "@.com":
                email = "email@.com";
                commonMethod.clickAndSendKeys(addressPage.getEmailTextBox(),email);
                LoggerHelper.info("Email'e geçerli değer girildi.");
                break;

            case "@gmail.com":
                email = "@gmail.com";
                commonMethod.clickAndSendKeys(addressPage.getEmailTextBox(),email);
                LoggerHelper.info("Email'e geçerli değer girildi.");
                break;

            default:
                System.out.println("Yanlış email değeri girildi.");
        }

        //Street Address girer
        fillStreetAddressFromData(excelPersonIndex);

    }



}
