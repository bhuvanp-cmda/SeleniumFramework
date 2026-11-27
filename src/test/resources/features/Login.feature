
Feature: SauceDemo Login Functionality

  As a SauceDemo user
  I want to log in to the application
  So that I can access the inventory page

  Background:
    Given user is on the SauceDemo login page

  @login @smoke @regression
  Scenario: Successful login with valid credentials
#    Given user is on the SauceDemo login page
    And user enters username "standard_user"
    And user enters password "secret_sauce"
    And user clicks the login button
    Then user should be redirected to the inventory page

  @login @negative @regression
  Scenario Outline: Login with invalid credentials
    When user enters username "<username>"
    And user enters password "<password>"
    And user clicks the login button
    Then user should see an authentication error "<expectedError>"
    Examples:
      | username        | password       | expectedError                          |
      | invalid_user    | wrong_password | Username and password do not match     |
      | standard_user   | wrong_password | Username and password do not match     |
      | locked_out_user | secret_sauce   | Sorry, this user has been locked out.   |


  @login @negative @regression
  Scenario: Login with empty credentials
    When user clicks the login button
    Then user should see a username required error

  @inventory @regression
  Scenario: Add and remove a product from the inventory
    Given user is logged in with valid credentials
    When user adds the product "Sauce Labs Backpack" to the cart
    And user removes the product "Sauce Labs Backpack"
    Then the product should be removed from the inventory

  @inventory @regression
  Scenario: Sort products by price from low to high
    Given user is logged in with valid credentials
    When user sorts products by "Price (low to high)"
    Then the selected sorting option should be "Price (low to high)"
    And the sorting option "Price (low to high)" should be available
    And the sorting option "Price (low to high)" should be selected

  @alerts @regression
  Scenario: Accept a JavaScript alert
    Given user opens the JavaScript alerts page
    When user clicks the JS alert button
    And user accepts the JavaScript alert
    Then user should see the alert result "You successfully clicked an alert"

  @alerts @regression
  Scenario: Dismiss a JavaScript confirmation
    Given user opens the JavaScript alerts page
    When user clicks the JS confirm button
    And user dismisses the JavaScript confirmation
    Then user should see the alert result "You clicked: Cancel"

  @alerts @regression
  Scenario: Enter text into a JavaScript prompt
    Given user opens the JavaScript alerts page
    When user clicks the JS prompt button
    And user enters "Hello Selenium" into the JavaScript prompt
    And user accepts the JavaScript prompt
    Then user should see the alert result "You entered: Hello Selenium"

  @windows @regression
  Scenario: Switch between parent and child browser windows
    Given user opens the windows practice page
    When user captures the parent window handle
    And user opens a new browser window
    Then two browser windows should be open
    When user switches to the child window
    Then the child window title should be "New Window"
    When user switches back to the parent window
    Then the parent window title should be "The Internet"

  @actions @regression
  Scenario: Display profile details on mouse hover
    Given user opens the mouse hover practice page
    When user hovers over the first profile
    Then the first profile caption should be "name: user1"

  @actions @regression
  Scenario: Right-click on the first profile image
    Given user opens the mouse hover practice page
    When user right-clicks the first profile

  @actions @regression
  Scenario: Double-click on the first profile image
    Given user opens the mouse hover practice page
    When user double-clicks the first profile

  @actions @regression
  Scenario: Drag the first column onto the second column
    Given user opens the drag and drop practice page
    When user drags the first column onto the second column
    Then the first column should display "B"


  @frames @regression
  Scenario: Enter text into an iframe editor
    Given user opens the iframe practice page
    When user switches to the editor iframe
    And user enters "Hello from Selenium" into the editor
    Then the editor should contain "Hello from Selenium"
    When user switches back to the main page


  @upload @regression
  Scenario: Upload a sample text file successfully
    Given user opens the file upload page
    When user selects the sample file
    And user clicks the upload button
    Then the uploaded file name should be "sample-upload.txt"


  @download @regression
  Scenario: Download a file successfully
    Given user opens the file download page
    When user downloads the first available file
    Then the downloaded file should exist
    And the downloaded file should not be empty


  @webtable @regression
  Scenario: Verify employee table row and column counts
    Given user opens the web table page
    Then the employee table should have 4 rows
    And the employee table should have 6 columns

  @webtable @regression
  Scenario: Verify employee table cell values
    Given user opens the web table page
    Then the employee table cell at row 1 and column 1 should contain "Smith"
    And the employee table cell at row 1 and column 2 should contain "John"
    And the employee table cell at row 2 and column 1 should contain "Bach"

  @webtable @regression
  Scenario: Verify employee row using last name
    Given user opens the web table page
    Then the employee row for last name "Doe" should contain first name "Jason"

  @webtable @negative
  Scenario: Verify employee row is not found for an invalid last name
    Given user opens the web table page
    Then the employee row for last name "Unknown" should contain first name "Jason"

  @webtable @regression
  Scenario: Verify complete employee table structure
    Given user opens the web table page
    Then the complete employee table should contain 4 rows and 6 columns

  @cookie @regression
  Scenario: Add and verify a browser cookie
    Given user opens the cookie test page
    When user adds a cookie with name "frameworkCookie" and value "selenium123"
    Then the cookie "frameworkCookie" should exist
    And the cookie "frameworkCookie" should have value "selenium123"

  @cookie @regression
  Scenario: Delete a specific browser cookie
    Given user opens the cookie test page
    When user adds a cookie with name "deleteCookie" and value "test123"
    And user deletes the cookie "deleteCookie"
    Then the cookie "deleteCookie" should not exist

  @cookie @regression
  Scenario: Delete all browser cookies
    Given user opens the cookie test page
    When user adds a cookie with name "cookieOne" and value "valueOne"
    And user adds a cookie with name "cookieTwo" and value "valueTwo"
    And user deletes all browser cookies
    Then no browser cookies should exist