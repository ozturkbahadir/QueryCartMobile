Feature: US_20 As a registered user, I want to change my password on my dashboard page

  Background: User opens the app
    Given User makes driver adjustments
    And kullanici "HomePage" sayfasindaki "profilebutton" butonuna tiklar
    And kullanici "querycartpage" sayfasindaki "signinbutton" butonuna tiklar
    And kullanici "querycartpage" sayfasindaki "signinloginbutton" butonuna tiklar
    And kullanici "anil" hesabina giris yapar
    And kullanici "HomePage" sayfasindaki "profilebutton" butonuna tiklar


  Scenario: TC01 Test to Verify the Visibility and Activeness of the Change Password Link on the Dashboard Page

    Then "ProfilePage" uzerindeki "changepasswordbutton" elementinin aktifligini dogrular

  Scenario Outline: TC02 Test to Verify the Visibility and Activeness of Old Password, New Password, and Confirm Password Fields on the Change Password Page

    And kullanici "profilepage" sayfasindaki "changepasswordbutton" butonuna tiklar
    Then "ProfilePage" uzerindeki "<title>" elementlerinin aktifligini dogrular
    Examples:
      | title              |
      | oldPasswordBox     |
      | newPasswordBox     |
      | confirmPasswordBox |

  Scenario: TC03 Test to Verify the Visibility and Activeness of the Save Changes Button on the Change Password Page

    And kullanici "profilepage" sayfasindaki "changepasswordbutton" butonuna tiklar
    Then "ProfilePage" uzerindeki "savechangesbutton" elementinin aktifligini dogrular

  @US_020_TC_04
  Scenario: TC04 Test to Verify That the Password Change is Successfully Saved After Providing Valid Inputs

    And kullanici "profilepage" sayfasindaki "changepasswordbutton" butonuna tiklar
    And kullanici "profilepage" sayfasindaki "oldpasswordbox" text box'a excel dosyasindaki 1. satirin 0. sutunundan aldigi datayi girer
    And kullanici "profilepage" sayfasindaki "newpasswordbox" text box'a excel dosyasindaki 1. satirin 0. sutunundan aldigi datayi girer
    And kullanici "profilepage" sayfasindaki "confirmpasswordbox" text box'a excel dosyasindaki 1. satirin 0. sutunundan aldigi datayi girer
    And kullanici "profilepage" sayfasindaki "savechangesbutton" butonuna tiklar
    Then kullanici "profilepage" uzerindeki "changepasswordsuccessfully" mesajini goruntuleyerek dogrular.
