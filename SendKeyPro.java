package sales;

import java.awt.RenderingHints.Key;
import java.util.concurrent.ConcurrentHashMap.KeySetView;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SendKeyPro {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\Testing\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver bt=new ChromeDriver();
		bt.get("https://www.google.com/");
		
		//WebElement by = bt.findElement(By.className("gLFyf"));
		// by.sendKeys("java",Keys.ENTER);// for send key 
		WebElement br= bt.findElement(By.className("lnXdpd"));
		Thread.sleep(2000);
	boolean b1=	br.isEnabled();
	boolean b22=	br.isDisplayed();
	boolean b12=	br.isSelected();
	System.out.println(b1);
	System.out.println(b22);
	System.out.println(b12);
	
		// bt.quit();

	}

}
