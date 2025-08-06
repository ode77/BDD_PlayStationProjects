package page;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class SonyStoreHomePage {

    WebDriver driver;
    private By searchIcon = By.xpath("//button[@data-qa='shared-nav-search-button']");
    private By searchProducts = By.xpath("//input[@placeholder='Search PS Store']");



    public SonyStoreHomePage(WebDriver driver){
        this.driver =driver;

    }
    public void clickSearchIcon(){
        driver.findElement(searchIcon).click();
    }
    public void setSearchProducts(String prod){
        driver.findElement(searchProducts).sendKeys(prod);
        driver.findElement(searchProducts).sendKeys(Keys.ENTER);

    }
}
