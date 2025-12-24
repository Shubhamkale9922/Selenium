package sales;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RadioButtonTest {

	static WebDriver bt;

	public void allRadio() throws InterruptedException {
		Thread.sleep(2000); // Wait to ensure radio buttons are visible

		// ✅ Corrected XPath
		List<WebElement> radioButtons = bt.findElements(By.xpath("//input[@type='radio' and @name='sex']"));

		System.out.println("Found radio buttons: " + radioButtons.size());

		for (int i = 0; i < radioButtons.size(); i++) {
			radioButtons.get(i).click();
			Thread.sleep(2000);
		}
	}

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\Testing\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

		bt = new ChromeDriver();
		bt.manage().window().maximize();

		bt.get("https://www.facebook.com/");
		bt.findElement(By.linkText("Create new account")).click();

		Thread.sleep(3000); // Wait for popup to fully load

		RadioButtonTest test = new RadioButtonTest();
		test.allRadio();

		bt.quit();
	}
}
