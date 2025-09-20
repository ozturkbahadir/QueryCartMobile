Feature: [US_019]As a registered user, I would like to have a page on the site where I can select and manage my address information before completing the payment.

  Background: User opens the app
    Given User makes driver adjustments
    And kullanici "HomePage" sayfasindaki "profilebutton" butonuna tiklar
    And kullanici "querycardpage" sayfasindaki "signinbutton" butonuna tiklar
    And kullanici "querycardpage" sayfasindaki "signinloginbutton" butonuna tiklar
    And kullanici "ceren" hesabina giris yapar
    And kullanici "shippinginformationPage" sayfasindaki "homepagewhislisticon" butonuna tiklar
    And kullanici "shippinginformationPage" sayfasindaki "productOfWhislist" butonuna tiklar
    And kullanici "shippinginformationPage" sayfasindaki "productOfSize" butonuna tiklar
    And kullanici 120, 1800, 120, 1000 kordinatlarinda sayfayi kaydirir
    And kullanici "shippinginformationPage" sayfasindaki "productOfAddToCartButton" butonuna tiklar
    And kullanici "shippinginformationPage" sayfasindaki "productOfCartButton" butonuna tiklar
    And kullanici "shippinginformationPage" sayfasindaki "proceedToCheckoutButton" butonuna tiklar


  Scenario: [TC_01 -> US_019] Test to verify that the Delivery button is visible and enabled on the Shipping Information page.
    Then "shippinginformationPage" uzerindeki "deliveryButton" elementinin aktifligini dogrular

  Scenario: [TC_02 -> US_019] Test to verify that the Pick Up button is visible and enabled on the Shipping Information page.
    Then "shippinginformationPage" uzerindeki "pickUpButton" elementinin aktifligini dogrular


  Scenario: [TC_03 -> US_019] Test to verify that the address information can be edited with valid data.
    And kullanici "shippinginformationPage" sayfasindaki "shippinginformationOfEdit" butonuna tiklar
    And kullanici "shippinginformationPage" sayfasindaki "addressToBeEditedClickButton" butonuna tiklar
    And kulllanici  "update address formunu"nu test datadan "FullName" girer.
    And kulllanici  "update address formunu"nu test datadan "Email" girer.
    And kulllanici  "update address formunu"nu test datadan "Phone" girer.
    And kulllanici  "update address formunu"nu test datadan "ZipCode" girer.
    And kullanici 300, 1550, 300, 600 kordinatlarinda sayfayi kaydirir
    And kulllanici  "update address formunu"nu test datadan "Street Address" girer.
    And kullanici "shippinginformationPage" sayfasindaki "updateAddressButton" butonuna tiklar
    Then kullanici "addresspage" uzerindeki "addressupdatedmessage" mesajini goruntuleyerek dogrular.


  Scenario: [TC_04 -> US_019] Test to verify that the Shipping address information is visible on the Shipping Information page.
    Then "shippinginformationPage" uzerindeki "shippiingAddressContents" elementinin gorunurlulugunu dogrular


  Scenario: [TC_05 -> US_019] Test to verify that the "This field is required" message is displayed when the Full Name field is left blank in the address information.
    And kullanici "shippinginformationPage" sayfasindaki "shippinginformationOfEdit" butonuna tiklar
    And kullanici "shippinginformationPage" sayfasindaki "addressToBeEditedClickButton" butonuna tiklar
    And kulllanici  "update address formunu"nu test datadan "EmptyFullName" girer.
    Then kullanici "addresspage" uzerindeki "requiredmessage" mesajini goruntuleyerek dogrular.



  Scenario: [TC_06 -> US_019] Test to verify that the "This field is required" message is displayed when the Phone field is left blank in the address information.
    And kullanici "shippinginformationPage" sayfasindaki "shippinginformationOfEdit" butonuna tiklar
    And kullanici "shippinginformationPage" sayfasindaki "addressToBeEditedClickButton" butonuna tiklar
    And kulllanici  "update address formunu"nu test datadan "EmptyPhoneNumber" girer.
    And kullanici 300, 1550, 300, 600 kordinatlarinda sayfayi kaydirir
    And kullanici "shippinginformationPage" sayfasindaki "updateAddressButton" butonuna tiklar
    Then kullanici "addresspage" uzerindeki "requiredmessage" mesajini goruntuleyerek dogrular.



  Scenario: [TC_07 -> US_019] Test to verify that the "This field is required" message is displayed when the Street Address field is left blank in the address information.
    And kullanici "shippinginformationPage" sayfasindaki "shippinginformationOfEdit" butonuna tiklar
    And kullanici "shippinginformationPage" sayfasindaki "addressToBeEditedClickButton" butonuna tiklar
    And kullanici 400, 750 kordinattaki "fullname" elementine tiklar
    And kullanici 300, 1550, 300, 600 kordinatlarinda sayfayi kaydirir
    And kulllanici  "update address formunu"nu test datadan "Empty Street Address" girer.
    And kullanici "shippinginformationPage" sayfasindaki "updateAddressButton" butonuna tiklar
    Then kullanici "addresspage" uzerindeki "requiredmessage" mesajini goruntuleyerek dogrular.



  Scenario: [TC_08 -> US_019] Test to verify that a new address can be added with valid data via the Add New Address form.
    And kullanici "shippinginformationPage" sayfasindaki "shippiinginformatonOfAdd" butonuna tiklar
    And kulllanici  "add address formunu"nu test datadan "FullName" girer.
    And kulllanici  "add address formunu"nu test datadan "Email" girer.
    And kulllanici  "add address formunu"nu test datadan "Phone" girer.
    And kulllanici  "add address formunu"nu test datadan "Address" girer.
    And kulllanici  "add address formunu"nu test datadan "ZipCode" girer.
    And kullanici 300, 1550, 300, 600 kordinatlarinda sayfayi kaydirir
    And kulllanici  "add address formunu"nu test datadan "Street Address" girer.
    And kullanici "addresspage" sayfasindaki "addaddressbutton" butonuna tiklar
    Then kullanici "addresspage" uzerindeki "addressaddedmessage" mesajini goruntuleyerek dogrular.



  Scenario: [TC_09 -> US_019] Test to verify that the "This field is required" message is displayed when Full Name is left blank in the Add New Address form.
    And kullanici "shippinginformationPage" sayfasindaki "shippiinginformatonOfAdd" butonuna tiklar
    And kulllanici  "add address formunu"nu test datadan "EmptyFullName" girer.
    And kulllanici  "add address formunu"nu test datadan "Email" girer.
    And kulllanici  "add address formunu"nu test datadan "Phone" girer.
    And kulllanici  "add address formunu"nu test datadan "ZipCode" girer.
    And kullanici 300, 1550, 300, 600 kordinatlarinda sayfayi kaydirir
    And kulllanici  "add address formunu"nu test datadan "Street Address" girer.
    And kullanici "addresspage" sayfasindaki "addaddressbutton" butonuna tiklar
    Then kullanici "addresspage" uzerindeki "requiredmessage" mesajini goruntuleyerek dogrular.


  Scenario: [TC_10 -> US_019] Test to verify that the "This field is required" message is displayed when Phone is left blank in the Add New Address form.
    And kullanici "shippinginformationPage" sayfasindaki "shippiinginformatonOfAdd" butonuna tiklar
    And kulllanici  "add address formunu"nu test datadan "FullName" girer.
    And kulllanici  "add address formunu"nu test datadan "Email" girer.
    And kulllanici  "add address formunu"nu test datadan "EmptyPhoneNumber" girer.
    And kulllanici  "add address formunu"nu test datadan "Address" girer.
    And kulllanici  "add address formunu"nu test datadan "ZipCode" girer.
    And kullanici 300, 1550, 300, 600 kordinatlarinda sayfayi kaydirir
    And kulllanici  "add address formunu"nu test datadan "Street Address" girer.
    And kullanici "addresspage" sayfasindaki "addaddressbutton" butonuna tiklar
    Then kullanici "addresspage" uzerindeki "requiredmessage" mesajini goruntuleyerek dogrular.

  Scenario: [TC_11 -> US_019] Test to verify that the "This field is required" message is displayed when Street Address is left blank in the Add New Address form.
    And kullanici "shippinginformationPage" sayfasindaki "shippiinginformatonOfAdd" butonuna tiklar
    And kulllanici  "add address formunu"nu test datadan "FullName" girer.
    And kulllanici  "add address formunu"nu test datadan "Email" girer.
    And kulllanici  "add address formunu"nu test datadan "Phone" girer.
    And kulllanici  "add address formunu"nu test datadan "Address" girer.
    And kulllanici  "add address formunu"nu test datadan "ZipCode" girer.
    And kullanici 300, 1550, 300, 600 kordinatlarinda sayfayi kaydirir
    And kulllanici  "add address formunu"nu test datadan "Empty Street Address" girer.
    And kullanici "addresspage" sayfasindaki "addaddressbutton" butonuna tiklar
    Then kullanici "addresspage" uzerindeki "requiredmessage" mesajini goruntuleyerek dogrular.


  Scenario: [TC_12 -> US_019] Test to verify that the "Enter Valid Email Address" error message is displayed when an email address without "@" is entered in the Add New Address form.
    And kullanici "shippinginformationPage" sayfasindaki "shippiinginformatonOfAdd" butonuna tiklar
    And kulllanici  "add address formunu"nu test datadan "FullName" girer.
    And kulllanici  "add address formunu"nu test datadan "EmailWithout@" girer.
    Then kullanici "addresspage" uzerindeki "entervalidemailaddressmessage" mesajini goruntuleyerek dogrular.


  Scenario: [TC_13 -> US_019] Test to verify that the "Enter Valid Email Address" error message is displayed when an email address without a TLD domain (e.g. .com) is entered in the Add New Address form.
    And kullanici "shippinginformationPage" sayfasindaki "shippiinginformatonOfAdd" butonuna tiklar
    And kulllanici  "add address formunu"nu test datadan "FullName" girer.
    And kulllanici  "add address formunu"nu test datadan "EmailWithoutTldDomain" girer.
    Then kullanici "addresspage" uzerindeki "entervalidemailaddressmessage" mesajini goruntuleyerek dogrular.



  Scenario: [TC_14 -> US_019] Test to verify that the "Enter Valid Email Address" error message is displayed when an email address without a second-level domain is entered (e.g. c@.com) in the Add New Address form.
    And kullanici "shippinginformationPage" sayfasindaki "shippiinginformatonOfAdd" butonuna tiklar
    And kulllanici  "add address formunu"nu test datadan "FullName" girer.
    And kulllanici  "add address formunu"nu test datadan "EmailWithoutSldDomain" girer.
    Then kullanici "addresspage" uzerindeki "entervalidemailaddressmessage" mesajini goruntuleyerek dogrular.



  Scenario: [TC_15 -> US_019] Test to verify that the "Enter Valid Email Address" error message is displayed when an email address without a local part is entered (e.g. @gmail.com) in the Add New Address form.
    And kullanici "shippinginformationPage" sayfasindaki "shippiinginformatonOfAdd" butonuna tiklar
    And kulllanici  "add address formunu"nu test datadan "FullName" girer.
    And kulllanici  "add address formunu"nu test datadan "EmailWithoutLocalPart" girer.
    Then kullanici "addresspage" uzerindeki "entervalidemailaddressmessage" mesajini goruntuleyerek dogrular.



  Scenario: [TC_16 -> US_019] Test to verify that information is displayed under the Order Summary section on the Shipping Information page.
    And kullanici 300, 1550, 300, 600 kordinatlarinda sayfayi kaydirir
    Then "shippinginformationPage" uzerindeki "title" elementleri listesinin gorunurlulugunu dogrular
      | orderSummary   |
      | subtotal       |
      | tax            |
      | shippingCharge |
      | discount       |
      | total          |


  Scenario: [TC_17 -> US_019] Test to verify that the Save&Pay button is visible and enabled on the Shipping Information page.
    And kullanici "shippinginformationPage" sayfasindaki "shippiingAddressContents" butonuna tiklar
    And kullanici 545, 2605, 545, 1395 kordinatlarinda sayfayi kaydirir
    Then "shippinginformationPage" uzerindeki "savePayButton" elementinin aktifligini dogrular
