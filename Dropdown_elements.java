package sales;

import java.util.List;  // some error in Redio Button

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;


public class Dropdown_elements {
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
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "D:\\Testing\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
ChromeDriver bt = new ChromeDriver(); 
		bt = new ChromeDriver();
		bt.manage().window().maximize();

		bt.get("https://www.facebook.com/");
		bt.findElement(By.linkText("Create new account")).click();
		
		
		//Thread.sleep(3000);
		Dropdown_elements test1 = new Dropdown_elements();
			test1.allRadio();
	   
//		bt.findElement(By.name("firstname")).sendKeys("Shubham");
//		bt.findElement(By.name("lastname")).sendKeys("Kale_Patil");
//
//		Thread.sleep(3000);
//		WebElement day =bt.findElement(By.id("day"));
//        Select sc = new Select(day);
//        sc.selectByIndex(2);
//        Thread.sleep(2000);
//        sc.selectByValue("4");
//        Thread.sleep(3000);
//        sc.selectByVisibleText("10");
//        Thread.sleep(3000);
//        List<WebElement> alle = sc.getOptions();
//        for(int i=0;i<alle.size();i++)
//        {
//        	alle.get(i).click();
//        	Thread.sleep(200);
//     	System.out.println(alle.get(i).getText());
//        	
//        }
//    WebElement month = bt.findElement(By.id("month"));
//      Select sc1= new Select(month);
//        List<WebElement> monthl = sc1.getOptions();
//        for(int e=0; e<monthl.size();e++)
//       {
//        	monthl.get(e).click();
//        	System.out.println(monthl.get(e).getText());
//        Thread.sleep(200);
//        	
//        }
//        
//        WebElement year= bt.findElement(By.id("year"));
//        Select scy = new Select(year);
//        List<WebElement> Year = scy.getOptions();
//        for(int r=0;r<Year.size();r++)
//        {
//        	Year.get(r).click();
//        	System.out.println(Year.get(r).getText().getBytes());
//        	Thread.sleep(200);
//        }
        
        Thread.sleep(3000); // Wait for popup to fully load

       

        
     	Thread.sleep(2000);
        bt.findElement(By.name("reg_email__")).sendKeys("998855522244");
        bt.findElement(By.name("reg_passwd__")).sendKeys("Force@123");
     	Thread.sleep(2000);
        bt.findElement(By.name("websubmit")).submit();
        Thread.sleep(2000);
      bt.quit();
	}

}
