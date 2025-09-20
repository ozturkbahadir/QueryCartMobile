Feature: As a user, I would like to be able to register on the site to take advantage of its functions

  Background: User opens the app
    Given User makes driver adjustments

  Scenario: TC_01 The profile icon should be visible and active at the bottom bar of the home page.
    Then Kullanici profile butonunun görünürlüğünü doğrular.

  Scenario: TC_02 SignUp button should be visible and active under the SignUp form.
    Then Kullanici profile butonuna tiklar.
    And Kullanici sign up butonunun görünürlüğünü dogrular.

  Scenario: TC_03 The SignUp form must have fields that cannot be left blank (Firstname).
    Then Kullanici profile butonuna tiklar.
    Then Kullanici sign up butonuna tiklar.
    Then Kullanici name alanını bos birakir.
    Then Kullanici gecerli telefon numarası girer.
    Then Kullanici gecerli password girer.
    Then Kullanici sign up onay butonuna tiklar.
    And Kullanici this field is required mesajını doğrular.

  Scenario: TC_04 The SignUp form must have fields that cannot be left blank (Email ).
    Then Kullanici profile butonuna tiklar.
    Then Kullanici sign up butonuna tiklar.
    Then Kullanici gecerli name girer.
    Then Kullanici useEmailInstead butonuna tiklar.
    Then Kullanıcı eMail alanini bos birakir.
    Then Kullanici gecerli password girer.
    Then Kullanici sign up onay butonuna tiklar.
    And Kullanici this email is required mesajını doğrular.

  Scenario: TC_05 The SignUp form must have fields that cannot be left blank (Phone ).
    Then Kullanici profile butonuna tiklar.
    Then Kullanici sign up butonuna tiklar.
    Then Kullanici gecerli name girer.
    Then Kullanici telefon numarası alanini bos birakir.
    Then Kullanici gecerli password girer.
    Then Kullanici sign up onay butonuna tiklar.
    And Kullanici this field is required mesajını doğrular.

  Scenario: TC_06 The SignUp form must have fields that cannot be left blank (Password).
    Then Kullanici profile butonuna tiklar.
    Then Kullanici sign up butonuna tiklar.
    Then Kullanici gecerli name girer.
    Then Kullanici gecerli telefon numarası girer.
    Then Kullanici password alanini bos birakir.
    Then Kullanici sign up onay butonuna tiklar.
    And Kullanici password field is required mesajını doğrular.

  Scenario: TC_07 It should be mandatory to enter at least 7 digit number to register with phone number.(happy path)
    Then Kullanici profile butonuna tiklar.
    Then Kullanici sign up butonuna tiklar.
    Then Kullanici gecerli name girer.
    Then Kullanici gecerli telefon numarası girer.
    Then Kullanici gecerli password girer.
    Then Kullanici sign up onay butonuna tiklar.

  Scenario: TC_08 It should be mandatory to enter at least 7 digit number to register with phone number.(letters in digits)
    Then Kullanici profile butonuna tiklar.
    Then Kullanici sign up butonuna tiklar.
    Then Kullanici gecerli name girer.
    Then Kullanici gecersiz telefon numarası girer.
    Then Kullanici gecerli password girer.
    Then Kullanici sign up onay butonuna tiklar.
    Then Kullanici sonraki sayfaya ilerleyemedigini dogrular.

  Scenario: TC_09 It should be mandatory to enter at least 7 digit number to register with phone number.(less than 7 digits)
    Then Kullanici profile butonuna tiklar.
    Then Kullanici sign up butonuna tiklar.
    Then Kullanici gecerli name girer.
    Then Kullanici eksik telefon numarası girer.
    Then Kullanici gecerli password girer.
    Then Kullanici sign up onay butonuna tiklar.
    Then Kullanici sonraki sayfaya ilerleyemedigini dogrular.

  Scenario: TC_10 It should be mandatory to enter at least 7 digit number to register with phone number.(More than 7 digits)
    Then Kullanici profile butonuna tiklar.
    Then Kullanici sign up butonuna tiklar.
    Then Kullanici gecerli name girer.
    Then Kullanici fazla telefon numarası girer.
    Then Kullanici gecerli password girer.
    Then Kullanici sign up onay butonuna tiklar.
    Then Kullanici sonraki sayfaya gittigini dogrular.

  Scenario: TC_11 The email entered for email entry must meet the valid email criteria(Happy Path)
    Then Kullanici profile butonuna tiklar.
    Then Kullanici sign up butonuna tiklar.
    Then Kullanici gecerli name girer.
    Then Kullanici gecerli telefon numarası girer.
    Then Kullanici gecerli password girer.
    Then Kullanici sign up onay butonuna tiklar.
    Then Kullanici sonraki sayfaya gittigini dogrular.

  Scenario: TC_12 The email entered for email entry must meet the valid email criteria(no domain)
    Then Kullanici profile butonuna tiklar.
    Then Kullanici sign up butonuna tiklar.
    Then Kullanici gecerli name girer.
    Then Kullanici useEmailInstead butonuna tiklar.
    Then Kullanici domainsiz email girer.
    Then Kullanici gecerli password girer.
    Then Kullanici sign up onay butonuna tiklar.
    And Kullanıcı enter valid email adress mesajini dogrular.

  Scenario: TC_13 The email entered for email entry must meet the valid email criteria(no username)
    Then Kullanici profile butonuna tiklar.
    Then Kullanici sign up butonuna tiklar.
    Then Kullanici gecerli name girer.
    Then Kullanici useEmailInstead butonuna tiklar.
    Then Kullanici username olmadan email girer.
    Then Kullanici gecerli password girer.
    Then Kullanici sign up onay butonuna tiklar.
    And Kullanıcı enter valid email adress mesajini dogrular.

  Scenario: TC_14 It must meet the criteria of valid password entered for password entry.(Happy Path)
    Then Kullanici profile butonuna tiklar.
    Then Kullanici sign up butonuna tiklar.
    Then Kullanici gecerli name girer.
    Then Kullanici gecerli telefon numarası girer.
    Then Kullanici gecerli password girer.
    Then Kullanici sign up onay butonuna tiklar.
    Then Kullanici register success mesajını dogrular.

  Scenario: TC_15 It must meet the criteria of valid password entered for password entry.(no min 6 characters) (message)
    Then Kullanici profile butonuna tiklar.
    Then Kullanici sign up butonuna tiklar.
    Then Kullanici gecerli name girer.
    Then Kullanici gecerli telefon numarası girer.
    Then Kullanici alti haneden az password girer.
    Then Kullanici sign up onay butonuna tiklar.
    Then Kullanici password is too short mesajini dogrular.

  Scenario: TC_17 It must meet the criteria of valid password entered for password entry.(no letter)
    Then Kullanici profile butonuna tiklar.
    Then Kullanici sign up butonuna tiklar.
    Then Kullanici gecerli name girer.
    Then Kullanici gecerli telefon numarası girer.
    Then Kullanici harf bulundurmayan password girer.
    Then Kullanici sign up onay butonuna tiklar.
    Then Kullanici sonraki sayfaya ilerleyemedigini dogrular.

  Scenario: TC_18 It must meet the criteria of valid password entered for password entry.(no number)
    Then Kullanici profile butonuna tiklar.
    Then Kullanici sign up butonuna tiklar.
    Then Kullanici gecerli name girer.
    Then Kullanici gecerli telefon numarası girer.
    Then Kullanici sayi bulunmayan password girer.
    Then Kullanici sign up onay butonuna tiklar.
    Then Kullanici sonraki sayfaya ilerleyemedigini dogrular.

  Scenario: TC_19 It must meet the criteria of valid password entered for password entry.(no special character)
    Then Kullanici profile butonuna tiklar.
    Then Kullanici sign up butonuna tiklar.
    Then Kullanici gecerli name girer.
    Then Kullanici gecerli telefon numarası girer.
    Then Kullanici ozel karakter bulunmayan password girer.
    Then Kullanici sign up onay butonuna tiklar.
    Then Kullanici sonraki sayfaya ilerleyemedigini dogrular.

  Scenario: TC_20 It should be possible to switch from SignUp page to signIn page.
    Then Kullanici profile butonuna tiklar.
    Then Kullanici sign up butonuna tiklar.
    Then Kullanici sign in butonuna tiklar.
    Then Kullanici sign in basligini dogrular.

