Feature: Guest user can view and add products to the cart without registration

  Scenario: The product name and price should be visible
    Given kullanıcı anasayfadadır
    When kullanıcı ürün kutusuna tıklar
    Then ürün adı ve fiyatı görünür olmalıdır

  Scenario: The user should be able to select the product's size and quantity options
    Given kullanıcı anasayfadadır
    When kullanıcı ürün kutusuna tıklar
    And kullanıcı ürün detay sayfasındadır
    And kullanıcı bir beden seçer
    And kullanıcı adet miktarını 2 olarak belirler


  Scenario:The "Add to Cart" button should be visible and enabled
    Given kullanıcı anasayfadadır
    When kullanıcı ürün kutusuna tıklar
    And kullanıcı ürün detay sayfasındadır
    And kullanıcı bir beden seçer
    And kullanıcı adet miktarını 2 olarak belirler
    And User swipe to screen coordinates 580, 2350, 580, 1200
    Then "Add to Cart" butonu görünür ve aktif olmalıdır


