Feature: Login

  @mytest
  Scenario: Successful login with valid credentials
    Given User launch Chrome browser
    When User opens URL "https://admin-demo.nopcommerce.com/login"
    And User login with username as "admin@yourstore.com" and password as "admin"
    And Click on login
    Then Page title should be "Dashboard / nopCommerce administration"
    
    When User clicks on Logout link
    Then Page title should be "Your store. Login"
    And Close browser
    
    
    @ui
  Scenario Outline: Successful login with valid credentials
    Given User launch Chrome browser
    When User opens URL "https://admin-demo.nopcommerce.com/login"
    And User login with username as "<email>" and password as "<pwd>"
    And Click on login
    Then Page title should be "Dashboard / nopCommerce administration"
    
    When User clicks on Logout link
    Then Page title should be "Your store. Login"
    And Close browser
    
    Examples:
    |	email								|	pwd		|
    |	admin@yourstore.com | admin	|
    
    
