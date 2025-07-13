package base;

import org.openqa.selenium.WebDriver;
import utilities.PropertyReaders;

import java.io.IOException;

public class BaseUtil {

    WebDriver driver;
    public PropertyReaders prop = new PropertyReaders();


    public BaseUtil() throws IOException {
    }
    public void setup(){
    }
}
