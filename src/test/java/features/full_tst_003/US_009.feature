Feature: US_009 As a user, I want to be able to see all the categories listed under the Categories section on the website.

  Background: User opens the app
    Given User makes driver adjustments
    And kullanici "HomePage" sayfasindaki "profilebutton" butonuna tiklar
    And kullanici "querycartpage" sayfasindaki "signinbutton" butonuna tiklar
    And kullanici "querycartpage" sayfasindaki "signinloginbutton" butonuna tiklar
    And kullanici "anil" hesabina giris yapar

  Scenario: TC01 Test to Verify the Visibility and Activeness of the Category Icon in the Homepage Navigation Bar

    Then "HomePage" uzerindeki "categoryButton" elementinin gorunurlulugunu dogrular

  Scenario Outline: TC02 Test to Verify the Visibility and Activeness of Men, Women, and Junior Titles under the Category Section

    And kullanici "homepage" sayfasindaki "categoryButton" butonuna tiklar
    Then "CategoriesPage" uzerindeki "<title>" elementlerinin aktifligini dogrular
    Examples:
      | title   |
      | Men     |
      | Women   |
      | Juniors |