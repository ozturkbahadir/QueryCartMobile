Feature: Home page
 Background: User opens the app
  Given User makes driver adjustments

Scenario: TC_01 User should be able to view the profile button on the homepage
  When Kullanıcı açıklaması "Profile" olan butonu görür.
  And Kullanici açıklamasi "Profile" olan butona tıklar.
  Then Kullanıcı açıklaması "Sign In" olan butonu görür.

Scenario: TC_02 User should be able to view and verify the activity of the Sign In button
  When Kullanici açıklamasi "Profile" olan butona tıklar.
  And Kullanıcı açıklaması "Sign In" olan butonu görür.
  And Kullanici açıklamasi "Sign In" olan butona tıklar.
  Then Kullanıcı Sign in to shooping metnini görür ve sign in butonunun etkin olduğunu doğrular

Scenario: TC_03 User should be able to verify the activity of the Remember Me checkbox
  When Kullanici açıklamasi "Profile" olan butona tıklar.
  And Kullanici açıklamasi "Sign In" olan butona tıklar.
  And Kullanıcı açıklaması "Remember me" olan butonu görür.
  Then Kullanıcı Remember me kutucuğuna tıklar.

Scenario: TC_04 User should be able to navigate to the Forgot Password page without any issues
  When Kullanici açıklamasi "Profile" olan butona tıklar.
  And Kullanici açıklamasi "Sign In" olan butona tıklar.
  And Kullanıcı Forgot Password bağlantısına tıklar.
  Then Kullanıcı Forgot Password sayfasının görüntülendiğini doğrular.

Scenario: TC_05 User should be able to navigate from the Login page to the Register page without any issues
  When Kullanici açıklamasi "Profile" olan butona tıklar.
  And Kullanici açıklamasi "Sign In" olan butona tıklar.
  And Kullanici Register bağlantısına tiklar.
  Then Kullanici Let's create your account metnini görür.

Scenario: TC_06 User should receive an error when entering invalid data during login
    When Kullanici açıklamasi "Profile" olan butona tıklar.
    And Kullanici açıklamasi "Sign In" olan butona tıklar.
    And kullanici "elif" hesabina giris yapar
    Then Kullanici succes mesajini goruntuler ve girisi dogrular

Scenario Outline: TC_07 User should be able to successfully log in with valid credentials
  When Kullanici açıklamasi "Profile" olan butona tıklar.
  And Kullanici açıklamasi "Sign In" olan butona tıklar.
  And Kullanici açıklamasi "*Use Email Instead" olan butona tıklar.
  And Kullanici hesabina gecersiz  "<email>" ve "<password>" girisi yapar.
  And Kullanici açıklamasi Sign In olan butona tıklar.
  Then Kullanici giris yapamadigini dogrular


  Examples:
    | email                           | password |
    | elifdemirci1.user@querycart.com | 1234567  |

