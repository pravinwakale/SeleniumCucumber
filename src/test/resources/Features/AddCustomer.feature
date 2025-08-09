Feature: Login
  
  Background: common steps
    Given User launch Chrome browser
    When User opens URL "https://admin-demo.nopcommerce.com/login"
    And User login with username as "admin@yourstore.com" and password as "admin"
    And Click on login
    Then User can view Dashboard

  @ui
  Scenario: Successful login with valid credentials
    When User clicks on Customers menu
    And User clicks on Customers menu item
    And User clicks on Add new button
    Then User can view Add new customer page
    When User enter customer info
    And User clicks on Save button
    Then User can view confirmation message "The new customer has been added successfully"
    And Close browser

  @ui
  Scenario: Search customer by emailId
    When User clicks on Customers menu
    And User clicks on Customers menu item
    And Enter Customer email
    When Click on Search button
    Then User should see email in search table
    And Close browser

  @ui
  Scenario: Search customer by emailId
    When User clicks on Customers menu
    And User clicks on Customers menu item
    And Enter Customer first name and last name
    When Click on Search button
    Then User should found name in search table
    And Close browser
