Feature: Home page
  Background: User opens the app
    Given User makes driver adjustments

  Scenario: Sign In
    When Kullanici açıklamasi "Profile" olan butona tıklar.
    And Kullanici açıklamasi "Sign In" olan butona tıklar.
    And admin "ipek" hesabina giris yapar
    And Kullanici açıklamasi "Profile" olan butona tıklar.
    Then Verifies username "ipek" in dashboard





