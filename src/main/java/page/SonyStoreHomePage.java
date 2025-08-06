package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ItLearn360HomePage {

    WebDriver driver;
    private By homeValue = By.id("homeval");
//    private  By downPayment = By.id("downpayment");
//    private By intrestRate = By.id("intrstsrate");
//    private By loanTerm = By.id("loanterm");
//    private By startMonth = By.xpath("//select[@name='param[start_month]']");
//    private By startYear = By.id("start_year");
//    private By calculate = By.name("cal");





    public ItLearn360HomePage(WebDriver driver){
        this.driver =driver;

    }
    public void setHomeValue(String hValu){
        driver.findElement(homeValue).sendKeys(hValu);
    }
}
