@regression @sharedcontext
Feature: Sharing data between step definition classes

  Scenario: Share user ID between different step definition classes
    When user stores a value in shared context
    Then shared context should contain the user ID "USER123"


  Scenario: Share User object between step definition classes
    When user stores a User object in shared context
    Then shared context should contain the user details


  Scenario: Handle missing shared context key
    Then missing context key should throw an exception

  Scenario: Handle incorrect context value type
    Then retrieving context with an incorrect type should throw an exception

  Scenario: Check whether a context key exists
    Then shared context should contain the key "testKey"
