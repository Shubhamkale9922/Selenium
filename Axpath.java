package sales;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Axpath {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webDriver.chrome.driver","D:\\Testing\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	      WebDriver db = new ChromeDriver();
	      db.get("https://www.facebook.com/");
	      db.findElement(By.linkText("Create new account")).click();
	      Thread.sleep(2000);
	      db.findElement(By.name("firstname")).sendKeys("namdev");
	      Thread.sleep(2000);
	      db.findElement(By.name("lastname")).sendKeys("KALE");
	      Thread.sleep(2000);
	      
	     // db.findElement(By.id("u_0_a_12")).sendKeys("kale");
	     // Thread.sleep(2000);
	      
	      db.findElement(By.name("reg_email__")).sendKeys("sk@gmail.com");
	      db.findElement(By.name("reg_passwd__")).sendKeys("sdfsdsfs555");
	      db.findElement(By.id("u_0_n_/M"));
	      
	      
	      

	}

}
