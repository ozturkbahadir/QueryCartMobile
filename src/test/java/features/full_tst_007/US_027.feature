Feature: US_27 Kayıtlı bir kullanıcı olarak sitede bir sepetim olmasını ve bu sepet işlemlerimi yönetebilmeyi istiyorum

  Background: Kullanici appi açar

    Given User makes driver adjustments
    When Kullanici açıklamasi "Profile" olan butona tıklar.
    And Kullanici açıklamasi "Sign In" olan butona tıklar.
    And kullanici "esra" hesabina giris yapar


  Scenario: TC_01 Anasayfada sepet ikonu gorunur ve aktif olmalı

    Then sepet ikonunun gorunurlugunu ve aktifligini dogrular

  Scenario: TC_02 Shopping Cart sayfasında sepete eklenmiş urunler goruntulenmeli

    And Sepet ikonuna tiklar
    Then Sepette urun oldugunu dogrular



  Scenario: TC_03 Shopping Cart sayfasında sepete eklenmiş urunler silinebilmeli

    Then istenilen bir urunu sepetten siler



  Scenario: TC_04 Sepette hiç urun kalmamıs ise alısverise geri donulmeli (Go to Shopping buton gorunur ve aktif olmalı)

    Then Go to Shopping buton gorunur ve aktif oldugunu dogrular.

  Scenario: TC_05 Subtotal bilgisi gorunur olmalı

    Then toplam fiyatın gorundugunu dogrular

  Scenario: TC_06 Prooceed to Checkout butonu gorunur ve aktif olmalı odeme sayfasına yonlendirmeli
    Then  Prooceed to Checkout butonu gorunurlugunu dogrular
    Then Prooceed to Checkout butonuna tiklandiginda odeme sayfasına yönlendirildigini dogrular


