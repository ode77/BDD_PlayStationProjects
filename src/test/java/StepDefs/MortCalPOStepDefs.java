package StepDefs;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import page.MortgageLoanBreakDownPage;
import page.MortgageRepaymentPage;
import utilities.PropertyReaders;

import java.io.IOException;
import java.util.List;

import static StepDefs.Hook.driver;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.is;

public class MortCalPOStepDefs {
    @Given("I am on the Mortgage calculator website")
    public void i_am_on_the_mortgage_calculator_website() throws IOException {
        // Write code here that turns the phrase above into concrete actions
        PropertyReaders proReaders = new PropertyReaders();
        driver.get(proReaders.getMortgageCal_Url());
    }
    @When("I enter the following")
    public void i_enter_the_following(List<List<String>> dataTable) {
        // Write code here that turns the phrase above into concrete actions
        MortgageLoanBreakDownPage mortgageLoanBreakDownPage = new MortgageLoanBreakDownPage(driver);
        mortgageLoanBreakDownPage.setHomeValue(dataTable.get(1).get(1));
        mortgageLoanBreakDownPage.setDownPayment(dataTable.get(2).get(1));
        mortgageLoanBreakDownPage.setIntrestRate(dataTable.get(3).get(1));
        mortgageLoanBreakDownPage.setLoanTerm(dataTable.get(4).get(1));
        mortgageLoanBreakDownPage.setStartMonth(dataTable.get(5).get(1));
        mortgageLoanBreakDownPage.setStartYear(dataTable.get(6).get(1));

    }
    @When("accept default value for all the remaining values")
    public void accept_default_value_for_all_the_remaining_values() {
        // Write code here that turns the phrase above into concrete actions
    }
    @When("I click on calculate link")
    public void i_click_on_calculate_link() {
        // Write code here that turns the phrase above into concrete actions
        MortgageLoanBreakDownPage mortgageLoanBreakDownPage = new MortgageLoanBreakDownPage(driver);
        mortgageLoanBreakDownPage.clickOnCalculator();
    }
    @Then("I should get mortgage offer with {string}, {string}, {string}, {string}, {string} and {string}")
    public void i_should_get_mortgage_offer_with_and(String tMPmt, String dPmtAmt, String dPmtPer, String lPayOff, String tIntrPd, String mTaxPd) {
        // Write code here that turns the phrase above into concrete actions
        MortgageRepaymentPage mortgageRepaymentPage = new MortgageRepaymentPage(driver);
        assertThat(mortgageRepaymentPage.getTotalMonthlyPayment(),is(equalTo(tMPmt)));
        assertThat(mortgageRepaymentPage.getdownPaymentAmount(),is(equalTo(dPmtAmt)));
        assertThat(mortgageRepaymentPage.getDownPaymentPercentage(),is(equalTo(dPmtPer)));
        assertThat(mortgageRepaymentPage.getLoanPayoffDate(),is(equalTo(lPayOff)));
        assertThat(mortgageRepaymentPage.getTotalIntrestPaid(),is(equalTo(tIntrPd)));
        assertThat(mortgageRepaymentPage.getMonthlyTaxPaid(),is(equalTo(mTaxPd)));
    }


}
