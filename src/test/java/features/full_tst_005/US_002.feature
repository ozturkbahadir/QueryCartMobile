Feature: As a user, I would like to have easy links in the bottom bar of the home page so that I can easily perform internal site operations.

Scenario: TC01 Test to Verify the Visibility of Home, Category, Wishlist, Cart, and Profile Quick Links in the Bottom Navigation Bar
  Then Kullanici HomePage'de  "kolay linklerin" goruntulendigini dogrular.
  | Home     |
  | Category |
  | Wishlist |
  | Cart     |
  | Profile  |


  Scenario Outline: TC02 Test to Verify the Redirection Functionality of Home, Category, Wishlist, Cart, and Profile Quick Links
   Then Kullanici HomePage'de "<kolayLinkler>"e tikladiginda ilgili sayfaya yonlendirildigini dogrular.
    Examples:
      | kolayLinkler  |
      | Home          |
      | Category      |
      | Wishlist      |
      | Cart          |
      | Profile       |


Scenario: TC03 Test to Verify the Visibility and Functionality of the Search Text Box.
  When kullanici "HomePage" sayfasindaki "searchicon" butonuna tiklar
  And Search textbox'a excel test data dosyasinda verilen aranacak kelimeyi girer
  Then Arama yapilabildigini dogrular
