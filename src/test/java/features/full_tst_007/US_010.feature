
Feature: Bir kullanici olarak alisveris yaptigim sitede guncel urunleri takip edebilecegim bir sayfanin olmasini istiyorum.

  Background: Kullanici appi açar
    Given User makes driver adjustments
    When Kullanici açıklamasi "Profile" olan butona tıklar.
    And Kullanici açıklamasi "Sign In" olan butona tıklar.
    And kullanici "esra" hesabina giris yapar


  Scenario: TC_01 Ana sayfa navBar da Most Popular menu basligi gorunur olmali.

    Then Ana sayfadaki navbarda 'Most Popular' menu basliginin gorunur oldugunu dogrular.

  Scenario: TC_02 See All ikonu gorunur ve aktif olmalı

    Then Ana sayfadaki navbarda 'See All' menu basliginin gorunur ve aktif  oldugunu dogrular.



  Scenario: TC_03 Most Popular baslıgı altında guncel urunler listenmeli

    And  See All butonuna tiklar
    Then Most Popular basligi altinda urunlerin listelendigini dogrular


  Scenario: TC_04 Geri butona tıklandıgında anasayfaya geri dönülebilmeli

    And See All butonuna tiklar
    Then Geri butona tiklandiginda anasayfaya geri doner.





