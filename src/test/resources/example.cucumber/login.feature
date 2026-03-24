
  Feature: Login
// сценарий
  Scenario: user can login with valid credentials
  // дано
  Given open browser with orange hrm
    When a user name "Admin" is shown
    When a password "admin123" is shown
    Then login button