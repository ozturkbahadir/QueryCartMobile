Feature:  [US_022]As a registered user, I want to be able to log out of the system securely.

  Background: User opens the app
    Given User makes driver adjustments
    And kullanici "HomePage" sayfasindaki "profilebutton" butonuna tiklar
    And kullanici "querycartpage" sayfasindaki "signinbutton" butonuna tiklar
    And kullanici "querycartpage" sayfasindaki "signinloginbutton" butonuna tiklar
    And kullanici "ceren" hesabina giris yapar

  Scenario: [TC_01 -> US_022] Test to verify that the Profile icon is visible on the Home Page.
    Then "HomePage" uzerindeki "profilebuttonbottomnavbar" elementinin gorunurlulugunu dogrular

  Scenario: [TC_02 -> US_022] Test to verify that the Logout link is visible on the Dashboard when the Profile icon is clicked.
    And kullanici "HomePage" sayfasindaki "profilebuttonbottomnavbar" butonuna tiklar
    Then "profilePage" uzerindeki "logout" elementinin gorunurlulugunu dogrular

  Scenario: [TC_03 -> US_022] Test to verify that the user can successfully log out from the site when the Logout link is clicked.
    And kullanici "HomePage" sayfasindaki "profilebuttonbottomnavbar" butonuna tiklar
    And kullanici 281, 2725 kordinattaki "Logout" elementine tiklar
    And kullanici "HomePage" sayfasindaki "profilebuttonbottomnavbar" butonuna tiklar
    Then "querycartpage" uzerindeki "signinbutton" elementinin gorunurlulugunu dogrular

