package sales;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Launch {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "D:\\Testing\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
      ChromeOptions co = new ChromeOptions();
     co.setBinary("D:\\Testing\\chrome-win64\\chrome-win64\\chrome.exe");
     WebDriver driver = new ChromeDriver();
     driver.get("https://www.youtube.com/watch?v=akMKosVQZC8");
	}

}
