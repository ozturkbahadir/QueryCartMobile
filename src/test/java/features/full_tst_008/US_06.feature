Feature: US_06 As a registered user, I want to be able to change my password when I forget it


  Scenario: TC_01  Check if the Forgot Password link is visible and functional
    When Kullanici açıklamasi "Profile" olan butona tıklar.
    And Kullanici "Sign In" butonuna tiklar
    And Kullanici forgot password butonuna tiklar
    Then Kullanici "Forgot Password" sayfasinda oldugunu dogrular
    Then  Email veya telefon alanin bos oldugunu dogrular
    And  "Get OTP" butonunun gorunurlugunu dogrular

  Scenario Outline: TC_02 Verification that the password reset process works successfully with a valid email address
    When Kullanici açıklamasi "Profile" olan butona tıklar.
    And Kullanici "Sign In" butonuna tiklar
    And Kullanici forgot password butonuna tiklar
    And Kullanici açıklamasi Use Email Instead olan butona tıklar.
    And Kullanici gecerli "<email>" girisi yapar.
    And Kullanici Get OTP butonuna tiklar
    And Kullanici new password kutusuna "<password>" girisi yapar
    And Kullanici comfirm password kutusuna "<password>" girisi yapar
    And Kullanic success mesajini goruntuler


    Examples:
      | email                          | password        |
      | neslihan.manager@querycart.com | wisequarter2025 |


  Scenario Outline: TC_03 Password reset with invalid email or phone number
    When Kullanici açıklamasi "Profile" olan butona tıklar.
    And Kullanici açıklamasi "Sign In" olan butona tıklar.
    And Kullanici forgot password butonuna tiklar
    And Kullanici açıklamasi Use Email Instead olan butona tıklar.
    And Kullanici hesabina gecersiz "<email>" girisi yapar.
    And Kullanici Get OTP butonuna tiklar
    Then Kullanici giris isleminin basarisiz oldugunu dogrular
    Examples:
      | email                    |
      | ness123456@querycart.com |


  Scenario: TC_04 Back to Sign In' link verification
    When Kullanici açıklamasi "Profile" olan butona tıklar.
    And Kullanici açıklamasi "Sign In" olan butona tıklar.
    And Kullanici forgot password butonuna tiklar
    Then kullanici "Back to Sign In" baglantisini görür
    When kullanici bu Back to Sign In tiklar
    Then kullanici "Sign In" sayfasina yönlendirilir ve dogrular















