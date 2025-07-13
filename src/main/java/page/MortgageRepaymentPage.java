package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class MortgageRepaymentPage {
    WebDriver driver;
    private By totalMonthlyPayment = By.xpath("(//*[@class='repayment-block']/div/div/h3)[1]");
    private By downPaymentAmount = By.xpath("(//*[@class='repayment-block']/div/div/h3)[3]");
    private By downPaymentPercentage = By.xpath("(//*[@class='repayment-block']/div/div/h3)[4]");
    private By loanPayoffDate = By.xpath("(//*[@class='repayment-block']/div/div/h3)[5]");
    private By totalIntrestPaid = By.xpath("(//*[@class='repayment-block']/div/div/h3)[6]");
    private By monthlyTaxPaid = By.xpath("(//*[@class='repayment-block']/div/div/h3)[7]");






    public MortgageRepaymentPage(WebDriver driver){
        this.driver =driver;

    }
    public String getTotalMonthlyPayment(){
        return driver.findElement(totalMonthlyPayment).getText();
    }
    public String getdownPaymentAmount() {
        return driver.findElement(downPaymentAmount).getText();
    }

    public String getDownPaymentPercentage(){
        return driver.findElement(downPaymentPercentage).getText();
    }
    public String getLoanPayoffDate(){
        return driver.findElement(loanPayoffDate).getText();
    }
    public String getTotalIntrestPaid(){
        return driver.findElement(totalIntrestPaid).getText();
    }
    public String getMonthlyTaxPaid(){
        return driver.findElement(monthlyTaxPaid).getText();
    }

}
