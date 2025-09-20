
Feature:As a registered user, I would like to have a page in my Dashboard where I can view my shopping history

  Background:
    Given User makes driver adjustments
    When Kullanici açıklamasi "Profile" olan butona tıklar.
    And Kullanici açıklamasi "Sign In" olan butona tıklar.
    And kullanici "serat" hesabina giris yapar
    When Kullanici açıklamasi "Profile" olan butona tıklar.

  Scenario: TC_01 Test of the visibility and activeness of the 'order history' menu title in the dashboard sidebar
    Then dashboard sidebardaki "Order History" basliginin gorunur ve aktif oldugunu dogrular

  Scenario: TC_02 Test of the activeness of the purchase history view icon on the order history page
    And "Order History" butonuna tiklar
    When "Shopping History" "iconuna" tiklar
    Then Order details sayfasina gittigini dogrular

  Scenario: TC_03 Test of accessing the order invoice from the order history list
    And "Order History" butonuna tiklar
    When "Shopping History" "iconuna" tiklar
    And "Order History"deki 1. siparise tiklanir
    When "Download Receipt" butonuna tiklar
    Then siparisin fatura detayina ulasilabildigi dogrulanir

  Scenario: TC_04 Test of the ability to cancel an order from the order history list
    And "Order History" butonuna tiklar
    And "Order History"deki 3. siparise tiklanir
    When "Cancel Order" butonuna tiklar
    Then siparisin iptal oldugu dogrulanir
