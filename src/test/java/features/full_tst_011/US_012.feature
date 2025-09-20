Feature: User can view detailed information about a selected product


  Scenario: It should be possible to navigate from the homepage to the product detail page
    Given kullanıcı anasayfadadır
    When kullanıcı ürün kutusuna tıklar
    And kullanıcı ürün detay sayfasındadır
    And kullanıcı bir beden seçer

  Scenario: All tab titles on the product detail page should be visible and clickable
    Given kullanıcı anasayfadadır
    When kullanıcı ürün kutusuna tıklar
    And kullanıcı ürün detay sayfasındadır
    And kullanıcı bir beden seçer
    And kullanıcı adet miktarını 2 olarak belirler
    And User swipe to screen coordinates 580, 2350, 580, 1200
    Then "Add to Cart" butonu görünür ve aktif olmalıdır
    And "Details", "Videos", "Review", "Shipping & Return" sekmeleri görünür ve tıklanabilir olmalıdır

  Scenario: The information should be displayed in the product detail tab
    Given kullanıcı anasayfadadır
    When kullanıcı ürün kutusuna tıklar
    And kullanıcı ürün detay sayfasındadır
    And User swipe to screen coordinates 580, 2350, 580, 1200
    When kullanıcı "Details" sekmesine tıklar
    Then ürün ile ilgili detaylı bilgiler görüntülenmelidir

  Scenario: The videos should be displayed in the product videos tab
    Given kullanıcı anasayfadadır
    When kullanıcı ürün kutusuna tıklar
    And kullanıcı ürün detay sayfasındadır
    And User swipe to screen coordinates 580, 2350, 580, 1200
    When kullanıcı "Videos" sekmesine tıklar
    Then ürün ile ilgili videolar görüntülenmelidir

  Scenario: The reviews should be displayed in the product reviews tab
    Given kullanıcı anasayfadadır
    When kullanıcı ürün kutusuna tıklar
    And kullanıcı ürün detay sayfasındadır
    And User swipe to screen coordinates 580, 2350, 580, 1200
    When kullanıcı "Review" sekmesine tıklar
    Then ürün ile ilgili değerlendirmeler görüntülenmelidir

  Scenario: The information should be displayed in the shipping and returns tab
    Given kullanıcı anasayfadadır
    When kullanıcı ürün kutusuna tıklar
    And kullanıcı ürün detay sayfasındadır
    And User swipe to screen coordinates 580, 2350, 580, 1200
    When kullanıcı "Shipping & Return" sekmesine tıklar
    Then ürünün kargo ve iade bilgileri görüntülenmelidir

