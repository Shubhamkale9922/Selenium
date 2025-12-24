package sales;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class HyperlinkValid {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver","D:\\Testing\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	      ChromeOptions co = new ChromeOptions();
	      co.setBinary("D:\\Testing\\chrome-win64\\chrome-win64\\chrome.exe");
	      WebDriver driver = new ChromeDriver();
	      driver.get("https://www.facebook.com/");
//driver.findElement(By.linkText("Forgotten password?")).click();
//driver.findElement(By.partialLinkText("password?")).click();
  driver.findElement(By.linkText("Create new account")).click();
  Thread.sleep(2000);
  driver.findElement(By.name("firstname")).sendKeys("Shubham");
  driver.quit(); 
	  

	}

}
