Feature: As a registered user, I would like to be able to see the categories and products of the Menu menu on the home page.
  Background: User opens the app
    Given User makes driver adjustments

  Scenario: TC 01 Kullanıcı beğendiği ürünü sepete ekler
    When Kullanici açıklamasi "Profile" olan butona tıklar.
    And Kullanici açıklamasi "Sign In" olan butona tıklar.
    And admin "ahmet" hesabina giris yapar
    And Kullanici açıklamasi "Men" olan butona tıklar.
    And Filter kısmını seçtikten sonra Newest kısmına tıkladıgında ekrana ürünler yüklenir.
    And Kullanıcı beğendiği corap ürününe tıklar.
    And Kullanici açıklamasi "M" olan butona tıklar.
    And Kullanici ekrani asagi kaydirir 620, 2500, 575, 720
    And “Add to Cart” kısmına tıklar.
    Then “Successfully Add to cart yazısı cıkar ve ürün başarıyla sepete gider.

  Scenario: TC 02 Kullanıcı, Erkek Giyim olan kategorideki son ürünü görüntüler
    When Kullanici açıklamasi "Profile" olan butona tıklar.
    And Kullanici açıklamasi "Sign In" olan butona tıklar.
    And admin "ahmet" hesabina giris yapar
    And Men ve diger kategorilerin gorunur oldugunu dogrular.
    And Browser by categories kısmından Men Clothing kısmına tıklar.
    And Ekranı asagı kaydırır ve en son ürün olan raincoata  tıklar 620, 2500, 575, 720

  Scenario: TC 03 Kullanıcı Urban Casuals'tan 2 ürünü sepete ekliyor
    When Kullanici açıklamasi "Profile" olan butona tıklar.
    And Kullanici açıklamasi "Sign In" olan butona tıklar.
    And admin "ahmet" hesabina giris yapar
    And Browser by categories kısmından Men T-shirt kısmına tıklar
    Then Filter kısmına tıklar.
    And Brand bölümünde Urban Casuals kısmını secer.
    And Kullanıcı çıkan tek ürüne tıklar
    Then Bedenini secer ve rengini secer
    And Kullanici ekrani asagi kaydirir 620, 2500, 575, 720
    And Sevdigi üründen 2 tane almayı secer.
    And “Add to Cart” kısmına tıklar.
    And “Successfully Add to cart yazısı cıkar ve ürün başarıyla sepete gider.