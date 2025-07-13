package StepDefs;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import utilities.PropertyReaders;

import java.io.IOException;

import static StepDefs.Hook.driver;

public class ItLearn360StepDefs {

    @Given("I navigate to ItLearn360 website")
    public void i_navigate_to_it_learn360_website() throws IOException {
        PropertyReaders proReader = new PropertyReaders();
        driver.get(proReader.getItLearnUrl());
    }
    @Then("the ItLearn360 page is displayed sucessfully")
    public void the_it_learn360_page_is_displayed_sucessfully() {
    }
    @Then("I click on get started button")
    public void i_click_on_get_started_button() {
        // Write code here that turns the phrase above into concrete actions
    }
    @Then("I click on Subcribe to Software Testing Academy button")
    public void i_click_on_subcribe_to_software_testing_academy_button() {
        // Write code here that turns the phrase above into concrete actions
    }
    @Then("Registered User\\/New Users page is display")
    public void registered_user_new_users_page_is_display() {
        // Write code here that turns the phrase above into concrete actions
    }
    @Then("I click on New users radio button options")
    public void i_click_on_new_users_radio_button_options() {
        // Write code here that turns the phrase above into concrete actions
    }
    @Then("I fill all the required details as follows: {string}, {string}, {string}, {string}, {string}, {string} and {string}")
    public void i_fill_all_the_required_details_as_follows_and(String string, String string2, String string3, String string4, String string5, String string6, String string7) {
        // Write code here that turns the phrase above into concrete actions
    }
    @Then("I click on Register Button")
    public void i_click_on_register_button() {
        // Write code here that turns the phrase above into concrete actions
    }
    @Then("account is register successful")
    public void account_is_register_successful() {
        // Write code here that turns the phrase above into concrete actions
    }

}
