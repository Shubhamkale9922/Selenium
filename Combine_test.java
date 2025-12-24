
package sales;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Combine_test {

    static WebDriver bt;

    public void allRadio() {
        WebDriverWait wait = new WebDriverWait(bt, Duration.ofSeconds(10));
        // Wait for radio buttons to be visible
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='sex' and @type='radio']")));

        List<WebElement> radioButtons = bt.findElements(By.xpath("//input[@name='sex' and @type='radio']"));
        System.out.println("Found radio buttons: " + radioButtons.size());

        for (WebElement radio : radioButtons) {
            if (!radio.isSelected()) {
                radio.click();
                System.out.println("Clicked radio button with value: " + radio.getAttribute("value"));
                try {
                    Thread.sleep(1500); // Short pause to see effect, optional
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static void main(String[] args) {
        try {
            // Setup Chrome driver path
        	System.setProperty("webdriver.chrome.driver", "D:\\Testing\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

            // Initialize driver once and assign to static variable
            bt = new ChromeDriver();
            bt.manage().window().maximize();

            // Open Facebook
            bt.get("https://www.facebook.com/");

            WebDriverWait wait = new WebDriverWait(bt, Duration.ofSeconds(10));

            // Click on "Create new account"
            wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Create new account"))).click();

            // Wait for sign-up modal to load by waiting for firstname field
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("firstname")));

            Dropdown_elements test1 = new Dropdown_elements();
            test1.allRadio();

            // Fill in first and last name
            bt.findElement(By.name("firstname")).sendKeys("Shubham");
            bt.findElement(By.name("lastname")).sendKeys("Kale_Patil");

            // Select day from dropdown
            WebElement day = bt.findElement(By.id("day"));
            Select scDay = new Select(day);
            scDay.selectByVisibleText("10");

            // Select month from dropdown
            WebElement month = bt.findElement(By.id("month"));
            Select scMonth = new Select(month);
            scMonth.selectByVisibleText("Apr");  // Example month

            // Select year from dropdown
            WebElement year = bt.findElement(By.id("year"));
            Select scYear = new Select(year);
            scYear.selectByVisibleText("1990");  // Example year

            // Enter mobile number and password
            bt.findElement(By.name("reg_email__")).sendKeys("998855522244");
            bt.findElement(By.name("reg_passwd__")).sendKeys("Force@123");

            // Submit form
            bt.findElement(By.name("websubmit")).click();

            // Wait for some confirmation or just pause a bit
            Thread.sleep(5000);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Quit driver in any case
            if (bt != null) {
                bt.quit();
            }
        }
    }
}
