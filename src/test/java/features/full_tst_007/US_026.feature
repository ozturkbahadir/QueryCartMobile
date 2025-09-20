
Feature: US_26 Kayıtlı bir kullanıcı olarak sitede favori urunlerim sayfası olmasını ve bu sayfayı yonetebilmeyi istiyorum

  Background: Kullanici appi açar
    Given User makes driver adjustments
    When Kullanici açıklamasi "Profile" olan butona tıklar.
    And Kullanici açıklamasi "Sign In" olan butona tıklar.
    And kullanici "esra" hesabina giris yapar


  Scenario: TC_01 Ürünlerin uzerinde favori ikonu gorunur ve aktif olmalı,istenen urun favori listesine eklenmeli

    Then Urunlerdeki favori simgesinin gorunurlugunu dogrular
    Then İstenilen urunu favoriler listesine ekler ve eklendigini dogrular.



  Scenario: TC_02 Anasayfada Wishlist ikonu gorunur ve aktif olmalı


    Then Ana sayfada whishlist simgesinin gorunur ve aktif oldugunu dogrular.


  Scenario: TC_03 Wishlist sayfasında eklenen urunler goruntulenmeli


    Then Eklenen urunlerin whishlist sayfasında goruntulendigini dogrular.



  Scenario: TC_04 Istenen urun wishlist sayfasından kaldırılabilmeli

    And Anasayfadaki wishlist iconuna tiklar
    Then İstenilen urunun whislistten kaldırılabildigini dogrular





