Feature: US_04 As a user, I want to be able to see the categories under the categories heading on the homepage and select the product from the category I want.

  Background: User opens the app
    Given User makes driver adjustments

  Scenario: TC_01 Verify the visibility of the Categories heading and category list
    Given Kullanici ana sayfada oldugunu dogrular
    When Kullanici "Categories" bölümünü görmek icin  kaydirir
    Then Kullanici "Categories" baslıgının görünür oldugunu dogrular
    Then Kullanici "Men TShirt" gibi kategori isimlerinin göründügünü dogrular

  Scenario: TC_02 Select a product from the Men T-Shirt category and verify the product listing and add it to the cart
    Given Kullanici ana sayfada oldugunu dogrular
    When Kullanici "Men TShirt" secenegine tiklar
    Then Kullanici "Men TShirt" kategorisindeki ürünlerin listelendigini dogrular
    When Kullanici "Men TShirt" kategorisinden bir ürün secer
    When Kullanici secilen ürünü sepete ekler
    Then Kullanici ürünün basarıyla sepete eklendigini dogrular


