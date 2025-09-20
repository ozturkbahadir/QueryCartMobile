Feature: US_024 As a registered user, I want to have a payment page where I can pay for my orders that I control.
    Background: User opens the app
    Given User makes driver adjustments
    When Kullanici açıklamasi "Profile" olan butona tıklar.
    And Kullanici açıklamasi "Sign In" olan butona tıklar.
    And kullanici "bahadirkara" hesabina giris yapar
    And Most Popular basligi altinda urunlerin üzerindeki favoriIkonuna tiklar
    And kullanici "HomePage" sayfasindaki "wishlistbutton" butonuna tiklar
    And kullanici 400, 1000 koordinatlarina tiklar
    And acilan sayfada urun penceresinde urun bedenine tiklar
    And kullanici "shippinginformationPage" sayfasindaki "productOfSize" butonuna tiklar
    And kullanici 120, 1800, 120, 1000 kordinatlarinda sayfayi kaydirir
    And kullanici "shippinginformationPage" sayfasindaki "productOfAddToCartButton" butonuna tiklar
    And kullanici "shippinginformationPage" sayfasindaki "productOfCartButton" butonuna tiklar
    And kullanici "shippinginformationPage" sayfasindaki "proceedToCheckoutButton" butonuna tiklar
    And kullanici 700, 1000 koordinatlarina tiklar
    And kullanici 677, 2072, 677, 1800 kordinatlarinda sayfayi kaydirir
    Then kullanici "shippinginformationPage" sayfasindaki "savePayButton" butonuna tiklar

  Scenario: TC01 On the Payment Information page, the payment method must be selected under the Select Payment Method menu item
    Then kullanici PaymentInformationPage sayfasindaki "Cash On Delivery" elementini goruntuler
    Then kullanici PaymentInformationPage sayfasindaki "Credit" elementini goruntuler
    Then kullanici PaymentInformationPage sayfasindaki "Stripe" elementini goruntuler



  Scenario Outline: TC02 In Stripe Method, card information form should be filled and payment should be made
    Given Kullanici açıklamasi "Stripe" olan butona tıklar.
    And Kullanici açıklamasi "Confirm Order" olan butona tıklar.
    Then Enter valid "<cartNumber>" "<cardDate>" "<cvcCode>" and "<zipCodde>" in card textbox
    And kullanici "paymentinformationpage" sayfasindaki "confirm" butonuna tiklar
    Then kullanici "paymentinformationpage" uzerindeki "thankyouforyourordermessage" mesajini goruntuleyerek dogrular.

    Examples:
      | cartNumber       | cardDate | cvcCode | zipCodde |
      | 4242424242424242 | 0230     | 522     | 48800    |
