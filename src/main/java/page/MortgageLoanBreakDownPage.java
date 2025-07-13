package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class MortgageLoanBreakDownPage {
    WebDriver driver;
    private By homeValue = By.id("homeval");
    private  By downPayment = By.id("downpayment");
    private By intrestRate = By.id("intrstsrate");
    private By loanTerm = By.id("loanterm");
    private By startMonth = By.xpath("//select[@name='param[start_month]']");
    private By startYear = By.id("start_year");
    private By calculate = By.name("cal");





    public MortgageLoanBreakDownPage(WebDriver driver){
        this.driver =driver;

    }
    public void setHomeValue(String hValu){
        driver.findElement(homeValue).sendKeys(hValu);
    }
    public void setDownPayment(String dPaymnt){
        driver.findElement(downPayment).sendKeys(dPaymnt);
    }
    public void setIntrestRate(String intRate){
        driver.findElement(intrestRate).sendKeys(intRate);
    }
    public void setLoanTerm(String lTerm){
        driver.findElement(loanTerm).sendKeys(lTerm);
    }
    public void setStartMonth(String sMonth){
        Select month = new Select(driver.findElement(startMonth));
        month.selectByVisibleText(sMonth);
    }
    public void setStartYear(String sYear){
        driver.findElement(startYear).sendKeys(sYear);
    }
    public void clickOnCalculator(){
        driver.findElement(calculate).click();
    }
}
