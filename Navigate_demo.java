package sales;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Navigate_demo {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver","D:\\Testing\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
//	      ChromeOptions co = new ChromeOptions();
	     // co.setBinary("D:\\Testing\\chrome-win64\\chrome-win64\\chrome.exe");
	      WebDriver driver = new ChromeDriver();
	      driver.get("https://www.facebook.com/");

       driver.manage().window().maximize();

	      driver.navigate().back();
	      Thread.sleep(2000);
	      driver.navigate().forward();
	      Thread.sleep(2000);
	      driver.navigate().refresh();
	      Thread.sleep(2000);
	      driver.navigate().to("https://www.shubhamkale.com/");
	      Thread.sleep(2000);
	      driver.quit();
	}

}
