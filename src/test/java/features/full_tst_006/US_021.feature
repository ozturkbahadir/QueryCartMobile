Feature: [US_021]As a registered user, I would like to be able to edit my profile information on the site

  Background: User opens the app
    Given User makes driver adjustments
    When Kullanici açıklamasi "Profile" olan butona tıklar.
    And Kullanici açıklamasi "Sign In" olan butona tıklar.
    And Kulllanici TestData excelinden "phoneNumber"i girer
    And Kulllanici TestData excelinden "password"i girer
    And kullanici "querycartpage" sayfasindaki "signinloginbutton" butonuna tiklar
    And kullanici "HomePage" sayfasindaki "profilebuttonbottomnavbar" butonuna tiklar


  Scenario: [TC_01 -> US_021] Test to verify that the Edit Profile link is visible and enabled on the Dashboard page.
    Then "profilePage" uzerindeki "editprofilepagebutton" elementinin gorunurlulugunu dogrular

  Scenario: [TC_02 -> US_021] Test to verify that the profile can be updated with valid data on the Edit Profile page.
    And kullanici "profilePage" sayfasindaki "editprofilepagebutton" butonuna tiklar
    And Kulllanici TestData excelinden "fullName"i girer
    And Kulllanici TestData excelinden "validEmail"i girer
    And Kulllanici TestData excelinden "validPhone"i girer
    And kullanici "profilePage" sayfasindaki "editSaveChangesButton" butonuna tiklar
    Then kulllanici "profileUpdatedMessage" mesajini goruntuleyerek dogrular.

  Scenario: [TC_03 -> US_021] Test to verify that the "Please type your full name" message is displayed when the Full Name field is cleared.
    And kullanici "profilePage" sayfasindaki "editprofilepagebutton" butonuna tiklar
    And Kulllanici TestData excelinden "fullNameEmpty"i girer
    Then kulllanici "pleaseTypeYourFullNameMessage" mesajini goruntuleyerek dogrular.

  Scenario: [TC_04 -> US_021] Test to verify that the "Please type phone number" message is displayed when the Phone field is cleared.
    And kullanici "profilePage" sayfasindaki "editprofilepagebutton" butonuna tiklar
    And Kulllanici TestData excelinden "phoneEmpty"i girer
    Then kulllanici "pleaseTypePhoneNumberMessage" mesajini goruntuleyerek dogrular.

  Scenario: [TC_05 -> US_021] Test to verify that the "Please type email" message is displayed when the Email field is cleared.
    And kullanici "profilePage" sayfasindaki "editprofilepagebutton" butonuna tiklar
    And Kulllanici TestData excelinden "fullName"i girer
    And Kulllanici TestData excelinden "emailEmpty"i girer
    And Kulllanici TestData excelinden "validPhone"i girer
    And kullanici "profilePage" sayfasindaki "editSaveChangesButton" butonuna tiklar
    Then kulllanici "pleaseTypeEmailMessage" mesajini goruntuleyerek dogrular.

  Scenario: [TC_06 -> US_021] Test to verify that the "The email field must be a valid email address." error is shown when an email without "@" is entered.
    And kullanici "profilePage" sayfasindaki "editprofilepagebutton" butonuna tiklar
    And Kulllanici TestData excelinden "emailWithout@"i girer
    And kullanici "profilePage" sayfasindaki "editSaveChangesButton" butonuna tiklar
    Then kulllanici "emailMustBeErrorMessage" mesajini goruntuleyerek dogrular.
#BUG
  Scenario: [TC_07 -> US_021] Test to verify that the "The email field must be a valid email address." error is shown when an email without TLD domain (.com) is entered. (BUG)
    And kullanici "profilePage" sayfasindaki "editprofilepagebutton" butonuna tiklar
    And Kulllanici TestData excelinden "emailWithoutTldDomain"i girer
    And kullanici "profilePage" sayfasindaki "editSaveChangesButton" butonuna tiklar
    Then kulllanici "emailMustBeErrorMessage" mesajini goruntuleyerek dogrular.

  Scenario: [TC_08 -> US_021] Test to verify that the "The email field must be a valid email address." error is shown when an email without a second-level domain is entered (e.g. c@.com).
    And kullanici "profilePage" sayfasindaki "editprofilepagebutton" butonuna tiklar
    And Kulllanici TestData excelinden "fullName"i girer
    And Kulllanici TestData excelinden "emailWithoutSldDomain"i girer
    And Kulllanici TestData excelinden "validPhone"i girer
    And kullanici "profilePage" sayfasindaki "editSaveChangesButton" butonuna tiklar
    Then kulllanici "emailMustBeErrorMessage" mesajini goruntuleyerek dogrular.

  Scenario: [TC_09 -> US_021] Test to verify that the "The email field must be a valid email address." error is shown when an email without a local part is entered (e.g. @gmail.com).
    And kullanici "profilePage" sayfasindaki "editprofilepagebutton" butonuna tiklar
    And Kulllanici TestData excelinden "fullName"i girer
    And Kulllanici TestData excelinden "emailWithoutLocalPart"i girer
    And Kulllanici TestData excelinden "validPhone"i girer
    And kullanici "profilePage" sayfasindaki "editSaveChangesButton" butonuna tiklar
    Then kulllanici "emailMustBeErrorMessage" mesajini goruntuleyerek dogrular.

  Scenario: [TC_10 -> US_021] Test to verify that the Save Changes button is visible and enabled on the Edit Profile page.
    And kullanici "profilePage" sayfasindaki "editprofilepagebutton" butonuna tiklar
    Then "profilePage" uzerindeki "editSaveChangesButton" elementinin aktifligini dogrular
