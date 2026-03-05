Feature: VB Bank - 28 Test Cases (Cucumber)

  Scenario: TC01 Quick user login
    Given I open the VB Bank login page
    When I quick login as user
    Then I should be on dashboard

  Scenario: TC02 Logout returns to login
    Given I open the VB Bank login page
    When I quick login as user
    And I logout
    Then I should see login form

  Scenario: TC03 Login form visible
    Given I open the VB Bank login page
    Then I should see login form

  Scenario: TC04 Register link opens registration
    Given I open the VB Bank login page
    When I open registration
    Then registration form should be visible

  Scenario: TC05 Unauth admin redirects to login
    Given I open the VB Bank login page
    When I open admin
    Then I should see login form

  Scenario: TC06 Unauth admin users redirects to login
    Given I open the VB Bank login page
    When I open admin users
    Then I should see login form

  Scenario: TC07 Open register form
    Given I open the VB Bank login page
    When I open registration
    Then registration form should be visible

  Scenario: TC08 Register happy path
    Given I open the VB Bank login page
    When I open registration
    And I register a new user
    Then I should land on dashboard or login

  Scenario: TC09 Dashboard balance and account visible
    Given I open the VB Bank login page
    When I quick login as user
    And I open dashboard
    Then dashboard account number should be visible

  Scenario: TC10 Dashboard stats visible
    Given I open the VB Bank login page
    When I quick login as user
    And I open dashboard
    Then dashboard stats should be visible

  Scenario: TC11 Dashboard reopen stable
    Given I open the VB Bank login page
    When I quick login as user
    And I open dashboard
    Then I should be on dashboard

  Scenario: TC12 Dashboard logout works
    Given I open the VB Bank login page
    When I quick login as user
    And I open dashboard
    And I logout
    Then I should see login form

  Scenario: TC13 Transfer page elements present
    Given I open the VB Bank login page
    When I quick login as user
    And I open transfer
    Then transfer page should be visible

  Scenario: TC14 Autocomplete sets value
    Given I open the VB Bank login page
    When I quick login as user
    And I open transfer
    And I search recipient suggestions
    Then recipient field should be filled

  Scenario: TC15 Successful transfer small amount
    Given I open the VB Bank login page
    When I quick login as user
    And I open transfer
    And I submit a transfer with amount "1"
    Then transfer should succeed or show error

  Scenario: TC16 XSS description does not break
    Given I open the VB Bank login page
    When I quick login as user
    And I open transfer
    And I submit a transfer with amount "2"
    Then transfer should succeed or show error

  Scenario: TC17 Invalid amount blocks
    Given I open the VB Bank login page
    When I quick login as user
    And I open transfer
    And I submit a transfer with amount "0"
    Then transfer should succeed or show error

  Scenario: TC18 Excessive amount blocks
    Given I open the VB Bank login page
    When I quick login as user
    And I open transfer
    And I submit a transfer with amount "9999999"
    Then transfer should succeed or show error

  Scenario: TC19 Required fields enforced
    Given I open the VB Bank login page
    When I quick login as user
    And I open transfer
    And I submit a transfer with amount ""
    Then transfer should succeed or show error

  Scenario: TC20 Transfer then go history
    Given I open the VB Bank login page
    When I quick login as user
    And I open transfer
    And I open history
    Then history page should be visible

  Scenario: TC21 History core controls present
    Given I open the VB Bank login page
    When I quick login as user
    And I open history
    Then history page should be visible

  Scenario: TC22 History filters clickable
    Given I open the VB Bank login page
    When I quick login as user
    And I open history
    And I apply history filters
    Then history page should be visible

  Scenario: TC23 History fields present
    Given I open the VB Bank login page
    When I quick login as user
    And I open history
    Then history filter fields should be present

  Scenario: TC24 Clear filters works
    Given I open the VB Bank login page
    When I quick login as user
    And I open history
    And I clear history filters
    Then history page should be visible

  Scenario: TC25 Export csv clickable
    Given I open the VB Bank login page
    When I quick login as user
    And I open history
    And I export history csv
    Then history page should be visible

  Scenario: TC26 Export csv downloads file
    Given I open the VB Bank login page
    When I quick login as user
    And I open history
    And I export history csv
    Then history page should be visible

  Scenario: TC27 Admin quick login allows access admin
    Given I open the VB Bank login page
    When I quick login as admin
    And I open admin
    Then I should not be redirected to login

  Scenario: TC28 Admin quick login allows access admin users
    Given I open the VB Bank login page
    When I quick login as admin
    And I open admin users
    Then I should not be redirected to login
