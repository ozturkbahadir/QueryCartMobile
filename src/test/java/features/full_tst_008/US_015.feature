Feature: US_15 As a registered user, I would like to be able to see the categories and products of the Women menu on the home page.

  Background: User opens the app
    Given User makes driver adjustments
    When Kullanici açıklamasi "Profile" olan butona tıklar.
    And Kullanici açıklamasi "Sign In" olan butona tıklar.
    And kullanici "neslihan" hesabina giris yapar

  Scenario: TC_01 Display of the Women category and its subcategories in the homepage body section
    Given Kullanici ana sayfada oldugunu dogrular
    Then Kullanici ana sayfada oldugunu "categories" basligiyla dogrular
    Then Kullanici yatay ekran koordinatlarina kaydirma yapar ve Women ve Women Clothing kategorisini goruntuler 779, 1312, 216, 1312

  Scenario: TC_02 Ability to perform actions on products in the Women category
    Given Kullanici ana sayfada oldugunu dogrular
    Then Kullanici yatay ekran koordinatlarina kaydirma yapar "Women Shoes" alt kategorisini goruntuler 779, 1312, 216, 1312
    And Kullanici "Casual Women Shoes" urune tiklar
    And Kullanici "Casual Women Shoes" urunu favori listesine tiklar ve onay mesaji alir
    And kullanici kordinata tiklar 597, 2021, 592, 1246
    When Kullanici "Casual Women Shoes" urunu  "Sepete Ekle" butonuna tiklar
    Then Kullanici urunu sepete eklendigini onay mesajıyla dogrular
    Then Kullanici "Sepete" tiklar ve urunu goruntuler
    Then Kullanici "Wishlist" ikonuna tiklar ve favori urununu goruntuler


  Scenario: TC_03 Filter icons should be visible and active.
    Given Kullanici ana sayfada oldugunu dogrular
    Then Kullanici yatay ekran koordinatlarina kaydirma yapar "Women Casual Shoes" alt kategorisine tiklar 779, 1312, 216, 1312
    And Kullanici filtre ikonunu gorur ve dogrular
    When Kullanici filtre ikonuna tiklar ve ikonlari goruntuler
    And Kullanici "Short by" tiklar ve "Newest" filtresini secer
    And Kullanici urunleri lister ve dogrular
