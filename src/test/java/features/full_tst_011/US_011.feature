Feature: egistered user can create and manage wishlist

  Scenario: The user adds a product to the wishlist and should be able to verify the visibility of the wishlist page
    Given User makes driver adjustments
    When Kullanici açıklamasi "Profile" olan butona tıklar.
    And Kullanici açıklamasi "Sign In" olan butona tıklar.
    And admin "sema" hesabina giris yapar
    When ilk wishlist butonu görünür ve tıklanabilir olmalıdır
    And kullanıcı ilk wishlist butonuna tıklar
    Then ikinci wishlist butonu görünür ve tıklanabilir olmalıdır
    And kullanıcı ikinci wishlist butonuna tıklar
    Then kullanıcı wishlist sayfasına gider
    And eklenen ürünler wishlist sayfasında görünmelidir





