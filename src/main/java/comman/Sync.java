package comman;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Sync extends ConstantVarible {
    protected WebDriver driver;

    public Sync() {
        this.driver = BaseSetUp.driver;
    }

    public void globalWait() {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(ConstantVarible.NORMALWAIT));
    }

    public void safeExplicitWaitByAllVisibilityOfAllElement(String locator, int maxTimeSecond) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(maxTimeSecond));
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath(locator)));
    }

    public void safeExplicitWaitByElementToBeClickable(String locator, int maxTimeSecond) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(maxTimeSecond));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath(locator)));
    }
}
