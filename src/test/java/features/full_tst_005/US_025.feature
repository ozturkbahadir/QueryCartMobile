Feature: As a registered user, I would like to have a page about the orders I want to return and be able to manage my product returns.

  Background: User opens the app
    Given User makes driver adjustments
    When Kullanici açıklamasi "Profile" olan butona tıklar.
    And Kullanici açıklamasi "Sign In" olan butona tıklar.
    And kullanici "ipek" hesabina giris yapar
    And kullanici "HomePage" sayfasindaki "profilebutton" butonuna tiklar

  Scenario: TC01 Test to Verify the Visibility and Activity of the Return Request Button for Delivered Orders in the Dashboard Order History Page
    When kullanici "ProfilePage" sayfasindaki "orderhistorybutton" butonuna tiklar
    And Delivered Statusu delivered olan urune tiklar
    Then Return Request butonunun aktif oldugunu dogrular


  Scenario: TC02 Test to Verify the Product Selection Functionality on the Request Return Page
    When kullanici "ProfilePage" sayfasindaki "orderhistorybutton" butonuna tiklar
    And Delivered Statusu delivered olan urune tiklar
    And Return Request butonuna tiklar
    Then kullanici return request sayfasinda urun secilebilir oldugunu dogrular


  Scenario: TC03 Test to Verify That a Return Request Cannot Be Completed Without Adding a Note
    When kullanici "ProfilePage" sayfasindaki "orderhistorybutton" butonuna tiklar
    And Delivered Statusu delivered olan urune tiklar
    And Return Request butonuna tiklar
    When Return Request sayfasinda urun secer
    And Return Reason secer
    And Attachment alanina gorsel ekler
    And Return Request sayfasinda Return Request butonuna tiklar
    Then Return Note eklemeden iade talebi olusturulamadigini dogrular


  Scenario: TC04 Test to Verify That a Return Request Cannot Be Completed Without Selecting a Return Reason
    When kullanici "ProfilePage" sayfasindaki "orderhistorybutton" butonuna tiklar
    And Delivered Statusu delivered olan urune tiklar
    And Return Request butonuna tiklar
    When Return Request sayfasinda urun secer
    And Attachment alanina gorsel ekler
    And Return Note'a excel test data dosyasinda verilen notu girer
    And Return Request sayfasinda Return Request butonuna tiklar
    Then "Return Reason" secmeden iade talebi olusturulamadigini dogrular


  Scenario: TC05 Test to Verify That a Return Request Cannot Be Completed Without Selecting Product
    When kullanici "ProfilePage" sayfasindaki "orderhistorybutton" butonuna tiklar
    And Delivered Statusu delivered olan urune tiklar
    And Return Request butonuna tiklar
    And Attachment alanina gorsel ekler
    And Return Note'a excel test data dosyasinda verilen notu girer
    And Return Request sayfasinda Return Request butonuna tiklar
    Then "Urun" secmeden iade talebi olusturulamadigini dogrular


  Scenario: TC06 Test to Verify the Ability to Add a Return Reason, Note, and Attachment on the Request Return Page
    When kullanici "ProfilePage" sayfasindaki "orderhistorybutton" butonuna tiklar
    And Delivered Statusu delivered olan urune tiklar
    And Return Request butonuna tiklar
    When Return Request sayfasinda urun secer
    And Return Reason secer
    And Attachment alanina gorsel ekler
    And Return Note'a excel test data dosyasinda verilen notu girer
    And Return Request sayfasinda Return Request butonuna tiklar
    Then Iade nedeni, not ve attachment eklenerek iade talebi olusturulabildigini dogrular









