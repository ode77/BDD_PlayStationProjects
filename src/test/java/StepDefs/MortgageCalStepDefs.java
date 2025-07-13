//package StepDefs;
//
//import io.cucumber.java.en.Given;
//import io.cucumber.java.en.Then;
//import io.cucumber.java.en.When;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.ui.Select;
//import utilities.PropertyReaders;
//
//import java.io.IOException;
//import java.util.List;
//import static org.hamcrest.CoreMatchers.equalTo;
//import static org.hamcrest.CoreMatchers.is;
//import static org.hamcrest.MatcherAssert.assertThat;
//
//import static StepDefs.Hook.driver;
//import static org.hamcrest.MatcherAssert.assertThat;
//
//public class MortgageCalStepDefs {
//    @Given("I am on the Mortgage calculator website")
//    public void i_am_on_the_mortgage_calculator_website() throws IOException {
//        // Write code here that turns the phrase above into concrete actions
//        PropertyReaders proReader = new PropertyReaders();
//        driver.get(proReader.getMortgageCal_Url());
//
//    }
//    @When("I enter the following")
//    public void i_enter_the_following(List<List<String>> dataTable) {
//        WebElement homeValue = driver.findElement(By.id("homeval"));
//        homeValue.sendKeys(dataTable.get(1).get(1));
//        System.out.println("homeval");
//        WebElement downPayment = driver.findElement(By.id("downpayment"));
//        downPayment.sendKeys(dataTable.get(2).get(1));
//        WebElement intrestRate = driver.findElement(By.id("intrstsrate"));
//        intrestRate.sendKeys(dataTable.get(3).get(1));
//        WebElement loanTerm = driver.findElement(By.id("loanterm"));
//        loanTerm.sendKeys(dataTable.get(4).get(1));
//        WebElement startMonth = driver.findElement(By.xpath("//select[@name='param[start_month]']"));
//        Select month = new Select(startMonth);
//        month.selectByVisibleText(dataTable.get(5).get(1));
//        WebElement startYear = driver.findElement(By.id("start_year"));
//        startYear.sendKeys(dataTable.get(6).get(1));
//
//
//    }
//    @When("accept default value for all the remaining values")
//    public void accept_default_value_for_all_the_remaining_values() {
//        // Write code here that turns the phrase above into concrete actions
//    }
//    @When("I click on calculate link")
//    public void i_click_on_calculate_link() {
//        // Write code here that turns the phrase above into concrete actions
//        WebElement clickOnCalculator = driver.findElement(By.name("cal"));
//        clickOnCalculator.click();
//    }
//    @Then("I should get mortgage offer with {string}, {string}, {string}, {string}, {string} and {string}")
//    public void i_should_get_mortgage_offer_with_and(String tMPmt, String dPmtAmt, String dPmtPer, String lPayOff, String tIntrPd, String mTaxPd) {
//        // Write code here that turns the phrase above into concrete actions
//        WebElement totalMonthlyPayment = driver.findElement(By.xpath("(//*[@class='repayment-block']/div/div/h3)[1]"));
//        String getTotalMonthlyPayment = totalMonthlyPayment.getText();
//        assertThat(getTotalMonthlyPayment,is(equalTo(tMPmt)));
//
//        WebElement downPaymentAmount = driver.findElement(By.xpath("(//*[@class='repayment-block']/div/div/h3)[3]"));
//        String getDownPaymentAmount = downPaymentAmount.getText();
//        assertThat(getDownPaymentAmount,is(equalTo(dPmtAmt)));
//
//        WebElement downPaymentPercentage = driver.findElement(By.xpath("(//*[@class='repayment-block']/div/div/h3)[4]"));
//        String getDownPaymentPercentage = downPaymentPercentage.getText();
//        assertThat(getDownPaymentPercentage,is(equalTo(dPmtPer)));
//    }
//
//}
