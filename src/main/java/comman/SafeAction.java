package comman;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class SafeAction {

    protected WebDriver driver;
    WebElement textValue;

    public SafeAction() {
        this.driver = BaseSetUp.driver;
    }

    public void safeClick(String locator, String fieldName) throws Exception {
        driver.findElement(By.xpath(locator)).click();
        System.out.println(fieldName + " Clicked Successfully");
        Thread.sleep(2000);
    }

    public void safeType(String locator, String value, String fieldName) throws Exception {
        driver.findElement(By.xpath(locator)).sendKeys(value);
        Thread.sleep(2000);
    }

    public boolean safeIsDisplay(String locator) {
        return driver.findElement(By.xpath(locator)).isDisplayed();
    }

    public void safeGetTextValue(String locator, String textFieldName) throws Exception {
        textValue = driver.findElement(By.xpath(locator));
        safeExplicitWaitByAllVisibilityOfAllElement(locator, 10);

        String getTextValue = textValue.getText();
        if (getTextValue == null || getTextValue.trim().isEmpty()) {
            getTextValue = textValue.getAttribute("value");
        }
        System.out.println(textFieldName + " Fetch Text Value: " + getTextValue);
    }
    // Added missing method
    public void safeExplicitWaitByAllVisibilityOfAllElement(String locator, int timeoutInSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath(locator)));
    }
}
