Feature: US_016 As a registered user, I would like to have a dedicated dashboard page on the site to check my actions and settings on the site.

  Background: User opens the app
    Given User makes driver adjustments
    And kullanici "HomePage" sayfasindaki "profilebutton" butonuna tiklar
    And kullanici "querycartpage" sayfasindaki "signinbutton" butonuna tiklar
    And kullanici "querycartpage" sayfasindaki "signinloginbutton" butonuna tiklar
    And kullanici "anil" hesabina giris yapar


  Scenario: TC01 Test to Verify the Visibility and Activeness of the Profile Icon on the Homepage

    Then "HomePage" uzerindeki "profileButton" elementinin aktifligini dogrular

  Scenario: TC02 Test to Verify Navigation to the Dashboard Page When the Profile Icon is Clicked

    And kullanici "HomePage" sayfasindaki "profilebutton" butonuna tiklar
    Then "ProfilePage" uzerindeki "myAccountButton" elementinin gorunurlulugunu dogrular

  Scenario Outline: TC03 Test to Verify the Visibility of Summary Information (Total Orders, Total Completed, Total Returned, Wallet Balance) on the My Account Page in Dashboard

    And kullanici "HomePage" sayfasindaki "profilebutton" butonuna tiklar
    And kullanici "ProfilePage" sayfasindaki "myAccountButton" butonuna tiklar
    Then "ProfilePage" uzerindeki "<title>" elementlerinin gorunurlulugunu dogrular
    Examples:
      | title             |
      | totalOrdersSum    |
      | totalCompletedSum |
      | totalReturndSum   |
      | walletBalanceSum  |

  Scenario: TC04 Test to Verify That the User Can View Their Order History on the My Account Page

    And kullanici "HomePage" sayfasindaki "profileButton" butonuna tiklar
    And kullanici "ProfilePage" sayfasindaki "myAccountButton" butonuna tiklar
    Then "ProfilePage" uzerindeki "orderHistorySum" elementinin gorunurlulugunu dogrular
