package StepDefs;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.eo.Se;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import utilities.PropertyReaders;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

import static StepDefs.Hook.driver;

import java.io.IOException;
import java.util.List;

public class DummyFlightBookingStepDefs {

    @Given("I navigate to Dummy flight booking website")
    public void i_navigate_to_dummy_flight_booking_website() throws IOException {
        PropertyReaders proReader = new PropertyReaders();
        driver.get(proReader.getDummyBooking());

    }
    @Then("the Dummy Flight page is displayed sucessfully")
    public void theDummyFlightPageIsDisplayedSucessfully() {
//        WebElement DummyFightPage = driver.findElement(By.xpath("//a[@class='navbar-logo-wrap']"));
//        assertThat(DummyFightPage.isDisplayed(),is(equalTo(true)));

        assertThat(driver.getTitle(),equalTo("Dummy ticket for applying visa - Verifiable flight reservation for embassy"));
    }
    @Then("I fill in {string} and {string}")
    public void i_fill_in_and(String fName, String lName) {
        // Write code here that turns the phrase above into concrete actions
        WebElement setFirstName = driver.findElement(By.xpath("//input[@id='travname']"));
        setFirstName.sendKeys(fName);

        WebElement setLastName = driver.findElement(By.xpath("//input[@id='travlastname']"));
        setLastName.sendKeys(lName);
    }
    @When("select date of birth details: {string}, {string} and {string} as follows")
    public void selectDateOfBirthDetailsAndAsFollows(String day, String month, String year) throws InterruptedException {

        WebElement clickOnDOB = driver.findElement(By.xpath("//input[@id='dob']"));
        clickOnDOB.click();

        Thread.sleep(2000);
        WebElement monthDropDown = driver.findElement(By.xpath("//select[@aria-label='Select month']"));
        Select selMonth = new Select(monthDropDown);
        selMonth.selectByVisibleText(month);

        Thread.sleep(2000);
        WebElement yearDropDown = driver.findElement(By.xpath("//select[@aria-label='Select year']"));
        Select selYear = new Select(yearDropDown);
        selYear.selectByVisibleText(year);


//        while (true) {
//            String currentMonth = driver.findElement(By.xpath("//select[@aria-label='Select month']")).getText(); // ACTUAL MONTH
//            String currentYear = driver.findElement(By.xpath("//select[@aria-label='Select year']")).getText(); // ACTUAL YEAR
//
//            if (currentMonth.equals(month) && currentYear.equals(year)) {
//                break;
//            }
//
//            driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();
//
////            driver.findElement(By.xpath(" //span[@class='ui-icon ui-icon-circle-triangle-w']")).click();
//            Thread.sleep(2000);
//
//
//            List<WebElement> allDates = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td//a"));
//
//            for (WebElement dt : allDates) {
//                if (dt.getText().equals(day)) {
//                    dt.click();
//                    break;
//
//
//                }
//
//            }
//
//        }
    }
    @When("I scroll my window down")
    public void i_scroll_my_window_down() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scroll(0, 400)");

    }

    @When("I click on radio button options of sex")
    public void iClickOnMyRadioButtonOptionsOfSex() {
        WebElement clickOnMaleRadioBtn = driver.findElement(By.xpath("//input[@id='sex_1']"));
        clickOnMaleRadioBtn.click();


    }
    @And("I click One way as trip type")
    public void iClickOneWayAsTripType() {
        WebElement clickOnOneWayRadioBtn = driver.findElement(By.xpath(" //input[@id='traveltype_1']"));
        clickOnOneWayRadioBtn.click();
    }
    @When("I fill in my {string} and {string}")
    public void i_fill_in_my_and(String cOri, String cDest) {
        WebElement setCityOfOrigin = driver.findElement(By.xpath("//input[@id='fromcity']"));
        setCityOfOrigin.sendKeys(cOri);

        WebElement setCityOfDestination = driver.findElement(By.xpath("//input[@id='tocity']"));
        setCityOfDestination.sendKeys(cDest);

    }
    @When("I select Departure date: {string}, {string} and {string} as follows")
    public void i_select_departure_date_and_as_follows(String deptDay, String deptMonth, String deptYear) throws InterruptedException {

        WebElement clickOnDeptDate = driver.findElement(By.xpath("//input[@id='departon'] "));
        clickOnDeptDate.click();

        Thread.sleep(2000);
        WebElement deptMonthDropDown = driver.findElement(By.xpath("//select[@aria-label='Select month'] "));
        Select selMonth = new Select(deptMonthDropDown);
        selMonth.selectByVisibleText(deptMonth);

        Thread.sleep(2000);
        WebElement deptYearDropDown = driver.findElement(By.xpath(" //select[@aria-label='Select year']"));
        Select selYear = new Select(deptYearDropDown);
        selYear.selectByVisibleText(deptYear);

        List<WebElement> allDates=  driver.findElements(By.xpath(" //table[@class='ui-datepicker-calendar']//tbody//tr//td//a"));

        for (WebElement dt :allDates) {
            if (dt.getText().equals(deptDay)) {
                dt.click();
                break;


            }

        }

    }
    @And("I choose the {string} of dummy ticket")
    public void iChooseTheOfDummyTicket(String purp) throws InterruptedException {
        WebElement setPurpose = driver.findElement(By.xpath(" //span[@id='select2-reasondummy-container']"));
        setPurpose.click();

        WebElement setPurposeTextBox = driver.findElement(By.xpath(" //input[@role='combobox']"));
        setPurposeTextBox.sendKeys(purp);
        Thread.sleep(2000);

    }
    @When("I click on option radio to receive the dummy ticket")
    public void i_click_on_option_radio_to_receive_the_dummy_ticket() {
        WebElement clickOnEmailRadioBtn = driver.findElement(By.xpath(" //input[@id='deliverymethod_1']"));
        clickOnEmailRadioBtn.click();

    }
    @When("I fill the Billing details: {string}, {string}, {string}, {string}, {string} and {string}")
    public void i_fill_the_billing_details_and(String phoneNum, String email, String country, String street, String town, String county) throws InterruptedException {

        WebElement setPhoneNum = driver.findElement(By.xpath("//input[@id='billing_phone'] "));
        setPhoneNum.sendKeys(phoneNum);

        WebElement setEmail = driver.findElement(By.xpath(" //input[@id='billing_email']"));
        setEmail.sendKeys(email);


        WebElement setCountryName = driver.findElement(By.xpath(" //span[@id='select2-billing_country-container']"));
        Actions builder = new Actions(driver);

        builder.sendKeys(setCountryName, country).perform();
//        driver.findElement(By.xpath("//input[@class='select2-search__field']")).click();


        WebElement setStreet = driver.findElement(By.xpath(" //input[@id='billing_address_1']"));
        setStreet.sendKeys(street);
        Thread.sleep(2000);

        WebElement setTownCityName = driver.findElement(By.xpath(" //input[@id='billing_city']"));
        setTownCityName.sendKeys(town);

        WebElement clickCountyName = driver.findElement(By.xpath("//span[@id='select2-billing_state-container'] "));
        clickCountyName.click();

        WebElement inputCountyNameInTextBox = driver.findElement(By.xpath(" //input[@role='combobox']"));
        inputCountyNameInTextBox.sendKeys(county);
//

    }


    @And("I click return ticket as trip type")
    public void iClickReturnTicketAsTripType() {
        WebElement clickOnRoundTripBtn = driver.findElement(By.xpath(" //input[@id='traveltype_2']"));
        clickOnRoundTripBtn.click();

    }

    @And("I select Return date: {string}, {string}, {string} as follows")
    public void iSelectReturnDateAsFollows(String rtnDay, String rtnMonth, String rtnYear) throws InterruptedException {

        WebElement clickOnRnttDate = driver.findElement(By.xpath(" //input[@id='returndate']"));
        clickOnRnttDate.click();

        Thread.sleep(2000);
        WebElement rtnMonthDropDown = driver.findElement(By.xpath(" //select[@aria-label='Select month']"));
        Select selRtnMonth = new Select(rtnMonthDropDown);
        selRtnMonth.selectByVisibleText(rtnMonth);

        Thread.sleep(2000);
        WebElement rtnYearDropDown = driver.findElement(By.xpath(" //select[@aria-label='Select year']"));
        Select selRtnYear = new Select(rtnYearDropDown);
        selRtnYear.selectByVisibleText(rtnYear);

        List<WebElement> allDates=  driver.findElements(By.xpath(" //table[@class='ui-datepicker-calendar']//tbody//tr//td//a"));

        for (WebElement dt :allDates) {
            if (dt.getText().equals(rtnDay)) {
                dt.click();
                break;


            }

        }

    }

    @And("I click on Dummy return ticket option")
    public void iClickOnDummyReturnTicketOption() throws InterruptedException {
        WebElement clickOnDummyRntTicket = driver.findElement(By.xpath("//input[@id='product_550']"));
        clickOnDummyRntTicket.click();

        Thread.sleep(2000);


    }

    @And("I fill the Billing details: {string}, {string}, {string}, {string}, {string}, {string} and {string}")
//    public void iFillTheBillingDetailsAnd(String arg0, String arg1, String arg2, String arg3, String arg4, String arg5, String arg6) {
    public void i_fill_the_billing_details_and(String phoneNum, String email, String country, String street, String town, String county, String pCode) throws InterruptedException {

        WebElement setPhoneNum = driver.findElement(By.xpath("//input[@id='billing_phone'] "));
        setPhoneNum.sendKeys(phoneNum);

        WebElement setEmail = driver.findElement(By.xpath(" //input[@id='billing_email']"));
        setEmail.sendKeys(email);


        WebElement setCountryName = driver.findElement(By.xpath(" //span[@id='select2-billing_country-container']"));
        Actions builder = new Actions(driver);

        builder.sendKeys(setCountryName, country).perform();
//        driver.findElement(By.xpath("//input[@class='select2-search__field']")).click();


        WebElement setStreet = driver.findElement(By.xpath(" //input[@id='billing_address_1']"));
        setStreet.sendKeys(street);
        Thread.sleep(2000);

        WebElement setTownCityName = driver.findElement(By.xpath(" //input[@id='billing_city']"));
        setTownCityName.sendKeys(town);

        WebElement clickCountyName = driver.findElement(By.xpath("//span[@id='select2-billing_state-container'] "));
        clickCountyName.click();

        WebElement inputCountyNameInTextBox = driver.findElement(By.xpath(" //input[@role='combobox']"));
        inputCountyNameInTextBox.sendKeys(county);

        WebElement setPostCode = driver.findElement(By.xpath(" //input[@id='billing_postcode']"));
        setPostCode.sendKeys(pCode);
//

    }

    @And("I click on credit card payment option")
    public void iClickOnCreditCardPaymentOption() {
        WebElement clickOnPaymentDetails = driver.findElement(By.xpath(" //input[@id='payment_method_stripe']"));
        clickOnPaymentDetails.click();

    }

    @And("I fill all the payments details as follows {string}, {string} and {string},")
    public void iFillAllThePaymentsDetailsAsFollowsAnd(String cvvNum, String expNum, String cvvCode) {

        driver.switchTo().frame("//*[@id=\"wc-stripe-upe-form\"]/div[1]/div/iframe");

        WebElement setCvvNumber = driver.findElement(By.xpath(" //input[@id='Field-numberInput']"));
        setCvvNumber.sendKeys(cvvNum);

        WebElement setExpiryDate = driver.findElement(By.xpath(" //input[@id='Field-expiryInput']"));
        setExpiryDate.sendKeys(expNum);

        WebElement setCvvCode = driver.findElement(By.xpath("//input[@id='Field-cvcInput'] "));
        setCvvCode.sendKeys(cvvCode);

        driver.switchTo().defaultContent();
    }
}
