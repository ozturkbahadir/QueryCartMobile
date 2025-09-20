Feature: As a user, I want to create a favorite list with the products I like without registering.

  Background: User opens the app
   Given User makes driver adjustments

  Scenario: TC_01 Test on visibility and enabling of the favourite icon on the products on the site
   Then  Most Popular basligi altinda urunlerin üzerindeki "favoriIkonu" nun gorunurlugu ve aktifligini dogrular

  Scenario: TC_02 Test on enabling of the SignIn page
   When  Most Popular basligi altinda urunlerin üzerindeki favoriIkonuna tiklar
   Then "QueryCardPage" uzerindeki "queryCardLogoElement" elementlerinin gorunurlulugunu dogrular

