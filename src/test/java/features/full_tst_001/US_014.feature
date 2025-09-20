Feature: As a registered user, I would like to be able to see the categories and products of the Juniors menu on the home page.
  Background: User opens the app
    Given User makes driver adjustments


  Scenario: TC 01 Kullanıcı Junior kategorisindeki ürünleri favorilere ekler ve filtre simgelerini kontrol eder
    Given Kullanici açıklamasi "Profile" olan butona tıklar.
    When Kullanici açıklamasi "Sign In" olan butona tıklar.
    And admin "ahmet" hesabina giris yapar
    And Browse by categories kısmından juniors kısmına ulaşmak icin ekranı kaydırır 1000, 1252, 234, 1252
    And Kullanıcı Junior kısmına tıklar.
    And Kullanıcı Mickey Mouse ürününe tıklar
    And Kullanici ekrani asagi kaydirir 620, 2500, 575, 720
    When Kullanici açıklamasi "Favorite" olan butona tıklar.



  Scenario: TC 02 Kullanıcı Junior kategorisindeki en yeni ürünleri görüntüler
    Given Kullanici açıklamasi "Profile" olan butona tıklar.
    When Kullanici açıklamasi "Sign In" olan butona tıklar.
    And admin "ahmet" hesabina giris yapar
    And  Browse by categories kısmından juniors kısmına ulaşmak icin ekranı kaydırır 1000, 1252, 234, 1252
    And  Kullanıcı Junior kısmına tıklar.
    And  Filter kısmını seçtikten sonra Newest kısmına tıkladıgında ekrana ürünler yüklenir.
    And  Filter kısmının görünür olduğunu doğrular.


  Scenario: TC 03 Kullanıcı Junior Giyim kategorisindeki son ürünü favorilerine ekler
    Given Kullanici açıklamasi "Profile" olan butona tıklar.
    When Kullanici açıklamasi "Sign In" olan butona tıklar.
    And admin "ahmet" hesabina giris yapar
    And Browse by categories kısmından juniors kısmına ulaşmak icin ekranı kaydırır 1000, 1252, 234, 1252
    And Kullanıcı Juniors Clothing kısmına tıklar.
    And Filter kısmına tıklar.
    And Kullanici açıklamasi "color" olan butona tıklar.
    And Filter kısmında color bölümünde maviye tıklar.
    Then Kullanici cikan urunlerin gorunur oldugunu dogrular



