
Feature:As a registered user, I would like to have a page on the site where I can manage my address information

  Background:
    Given User makes driver adjustments
    When Kullanici açıklamasi "Profile" olan butona tıklar.
    And Kullanici açıklamasi "Sign In" olan butona tıklar.
    And kullanici "serat" hesabina giris yapar
    When Kullanici açıklamasi "Profile" olan butona tıklar.

  Scenario: TC_01 Test of the visibility and activeness of the 'address' menu title in the dashboard sidebar
    Then dashboard sidebardaki "address" basliginin gorunur ve aktif oldugunu dogrular

  Scenario: TC_02 Test of the visibility of saved addresses on the address page and the visibility of the 'add new address' button
    And "Address" butonuna tiklar
    Then kayitli adreslerin ve Add New Address butonunun varligini sorgular

  Scenario: TC_03 Test of the deletability of saved addresses on the address page
    And "Address" butonuna tiklar
    When "Delete" "iconuna" tiklar
    Then adresin "delete" islemini dogrular

  Scenario: TC_04 Test of editing saved addresses with valid data on the address page
    And "Address" butonuna tiklar
    When "Update" "iconuna" tiklar
    And Adres formundaki alanlar "update" islemi icin Excel verisindeki 3. kisiye ait bilgilerle doldurulur
    And "update address" butonuna tiklar
    Then adresin "update" islemini dogrular

  Scenario: TC_05 Test of preventing the update of a saved address when the 'full name' field is left empty on the address page
    And "Address" butonuna tiklar
    When "Update" "iconuna" tiklar
    And form icerisindeki "Fullname" alani bos birakilarak "update" edilir
    Then adresin "Update Failed" islemini dogrular

  Scenario: TC_06 Test of preventing the update of a saved address when the 'phone' field is left empty on the address page
    And "Address" butonuna tiklar
    When "Update" "iconuna" tiklar
    And form icerisindeki "PHONE" alani bos birakilarak "update" edilir
    Then adresin "Update Failed" islemini dogrular

  Scenario: TC_07 Test of preventing the update of a saved address when the 'Street Address' field is left empty on the address page
    And "Address" butonuna tiklar
    When "Update" "iconuna" tiklar
    And form icerisindeki "Street Address" alani bos birakilarak "update" edilir
    Then adresin "Update Failed" islemini dogrular

  Scenario: TC_08 Test of preventing the update of a saved address when invalid data is entered in the 'email' field on the address page
    And "Address" butonuna tiklar
    When "Update" "iconuna" tiklar
    And form icerisindeki email alanina gecersiz deger girilir ve update edilir
    Then adresin "Update Failed" islemini dogrular

  Scenario: TC_09 Test of adding a 'new address' with valid information
    And "Address" butonuna tiklar
    When "Add New Address" "butonuna" tiklar
    And Adres formundaki alanlar "add" islemi icin Excel verisindeki 3. kisiye ait bilgilerle doldurulur
    And "add address" butonuna tiklar
    Then adresin "Add" islemini dogrular

  Scenario: TC_10 Test of preventing new address creation with the 'full name' field left empty
    And "Address" butonuna tiklar
    When "Add New Address" "butonumdna" tiklar
    And Adres formundaki alanlar "add" islemi icin Excel verisindeki 3. kisiye ait bilgilerle doldurulur
    When doldurulan form icerisindeki "fullname" alanindaki degeri siler
    And "add address" butonuna tiklar
    Then adresin "Add Failed" islemini dogrular

  Scenario: TC_11 Test of preventing new address creation with the 'phone' field left empty
    And "Address" butonuna tiklar
    When "Add New Address" "butonuna" tiklar
    And Adres formundaki alanlar "add" islemi icin Excel verisindeki 3. kisiye ait bilgilerle doldurulur
    When doldurulan form icerisindeki "phone" alanindaki degeri siler
    And "add address" butonuna tiklar
    Then adresin "Add Failed" islemini dogrular

  Scenario: TC_12 Test of preventing 'new address' creation with the 'Street Address' field left empty
    And "Address" butonuna tiklar
    When "Add New Address" "butonuna" tiklar
    And Adres formundaki alanlar "add" islemi icin Excel verisindeki 3. kisiye ait bilgilerle doldurulur
    When doldurulan form icerisindeki "Street Address" alanindaki degeri siler
    And "add address" butonuna tiklar
    Then adresin "Add Failed" islemini dogrular

  Scenario: TC_13 Test of preventing 'new address' creation with the 'Country' field left unselected
    And "Address" butonuna tiklar
    When "Add New Address" "butonuna" tiklar
    And Adres formundaki alanlari country secilmeden Excel verisindeki 3. kisiye ait bilgilerle doldurulur
    And "add address" butonuna tiklar
    Then adresin "Add Failed" islemini dogrular

  Scenario: TC_14 Test of preventing 'new address' creation when '@' is missing in the email field
    And "Address" butonuna tiklar
    When "Add New Address" "butonuna" tiklar
    And zorunlu alanlar Excel verisindeki 3. kisiye ait bilgilerle doldurulur ve mail alanina "@" olmadan bir deger girer
    And "add address" butonuna tiklar
    Then adresin "Add Failed" islemini dogrular

  Scenario: TC_15 Test of preventing 'new address' creation when '.com' is missing in the email field
    And "Address" butonuna tiklar
    When "Add New Address" "butonuna" tiklar
    And zorunlu alanlar Excel verisindeki 3. kisiye ait bilgilerle doldurulur ve mail alanina ".com" olmadan bir deger girer
    And "add address" butonuna tiklar
    Then adresin "Add Failed" islemini dogrular

  Scenario: TC_16 Test of preventing 'new address' creation with an email ending in '@.com'
    And "Address" butonuna tiklar
    When "Add New Address" "butonuna" tiklar
    And  zorunlu alanlar Excel verisindeki 3. kisiye ait bilgilerle doldurulur ve mail alanina "@.com" ile biten bir deger girer
    And "add address" butonuna tiklar
    Then adresin "Add Failed" islemini dogrular

  Scenario: TC_17 Test of preventing 'new address' creation when only '@gmail.com' is entered in the email field
    And "Address" butonuna tiklar
    When "Add New Address" "butonuna" tiklar
    And zorunlu alanlar Excel verisindeki 3. kisiye ait bilgilerle doldurulur ve mail alanina "@gmail.com" ile biten bir deger girer
    And "add address" butonuna tiklar
    Then adresin "Add Failed" islemini dogrular

