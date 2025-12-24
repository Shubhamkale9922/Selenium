package sales;

import java.sql.Driver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Validations {

	public static void main(String[] args) {
		System.setProperty("webdrive.chrome.driver", "D:\\Testing\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
         ChromeOptions sc = new ChromeOptions();
         sc.setBinary("D:\\Testing\\chrome-win64\\chrome-win64\\chrome.exe");
         WebDriver wb = new ChromeDriver();
         wb.get("https://www.facebook.com/");
         String tit=wb.getTitle();
//         System.out.println(tit);
//         System.out.println(wb.getCurrentUrl());
//         String exp="facebook - log in";
//         if(tit.matches(exp))
//         {
//        	 System.out.println("valid site");
//         }
//         else { 
//        	 System.out.println("not valid");  /// this program is created to automate facebook web
//         }  //same for url
          WebElement user =  wb.findElement(By.id("email"));
          user.sendKeys("Shubhamkale");
          WebElement  pass= wb.findElement(By.id("pass"));
          pass.sendKeys("992229");
          pass.clear();
          pass.sendKeys("asdf");
          WebElement log = wb.findElement(By.name("login"));
          log.click();
          wb.close();
          
          
}

}
