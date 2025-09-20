@MOBILE
  Feature:
    Background: User opens the app
      Given User makes driver adjustments
      When Kullanici açıklamasi "Profile" olan butona tıklar.
      And Kullanici açıklamasi "Sign In" olan butona tıklar.
      And kullanici "bahadirkara" hesabina giris yapar

    Scenario Outline: TC01 In Stripe Method, card information form should be filled and payment should be made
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
      Given Kullanici açıklamasi "Stripe" olan butona tıklar.
      And Kullanici açıklamasi "Confirm Order" olan butona tıklar.
      Then Enter valid "<cartNumber>" "<cardDate>" "<cvcCode>" and "<zipCodde>" in card textbox
      And kullanici "paymentinformationpage" sayfasindaki "confirm" butonuna tiklar
      Then kullanici "paymentinformationpage" uzerindeki "thankyouforyourordermessage" mesajini goruntuleyerek dogrular.
      Examples:
        | cartNumber       | cardDate | cvcCode | zipCodde |
        | 4242424242424242 | 0230     | 522     | 48800    |

    Scenario: TC_02 Test of the ability to cancel an order from the order history list
      When Kullanici açıklamasi "Profile" olan butona tıklar.
      And "Order History" butonuna tiklar
      And "Order History"deki 3. siparise tiklanir
      When "Cancel Order" butonuna tiklar
      Then siparisin iptal oldugu dogrulanir
      When ana sayfaya gitmek için 2 kez geri yapar
      And kullanici "HomePage" sayfasindaki "profilebuttonbottomnavbar" butonuna tiklar
      And kullanici 281, 2725 kordinattaki "Logout" elementine tiklar
      And kullanici "HomePage" sayfasindaki "profilebuttonbottomnavbar" butonuna tiklar
      Then "querycartpage" uzerindeki "signinbutton" elementinin gorunurlulugunu dogrular

