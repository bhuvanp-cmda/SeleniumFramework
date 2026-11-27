package com.framework.stepdefinitions;

import com.framework.context.ScenarioContext;
import com.framework.models.User;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SharedDataSteps {

    private final ScenarioContext scenarioContext;

    public SharedDataSteps(ScenarioContext scenarioContext) {
        this.scenarioContext = scenarioContext;
    }

    @When("user stores a value in shared context")
    public void userStoresAValueInSharedContext() {
        scenarioContext.setContext("sharedUserId", "USER123");
    }

    @Then("shared context should contain the user ID {string}")
    public void sharedContextShouldContainUserId(String expectedUserId) {

        String actualUserId = (String) scenarioContext.getContext("sharedUserId");

        assertEquals(expectedUserId, actualUserId);
    }


    @When("user stores a User object in shared context")
    public void userStoresAUserObjectInSharedContext() {

        User user = new User("USER123", "test_user", "ADMIN");

        scenarioContext.setContext("user", user);
    }


    @Then("shared context should contain the user details")
    public void sharedContextShouldContainTheUserDetails() {

        User user = scenarioContext.getRequiredContext("user", User.class);

        assertEquals("USER123", user.getUserId());
        assertEquals("test_user", user.getUsername());
        assertEquals("ADMIN", user.getRole());
    }

    @Then("missing context key should throw an exception")
    public void missingContextKeyShouldThrowAnException() {

        Assertions.assertThrows(
                IllegalStateException.class,
                () -> scenarioContext.getRequiredContext("missingKey")
        );
    }

    @Then("retrieving context with an incorrect type should throw an exception")
    public void retrievingContextWithIncorrectTypeShouldThrowAnException() {

        scenarioContext.setContext("userId", "USER123");

        try {
            scenarioContext.getRequiredContext("userId", User.class);

            Assertions.fail("Expected IllegalStateException was not thrown");

        } catch (IllegalStateException e) {
            // Expected exception: stored String is not a User object
        }
    }
    @Then("shared context should contain the key {string}")
    public void sharedContextShouldContainTheKey(String key) {

        scenarioContext.setContext(key, "TEST_VALUE");

        Assertions.assertTrue(
                scenarioContext.containsContext(key)
        );
    }

}