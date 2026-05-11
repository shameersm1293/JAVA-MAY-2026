package FirstRun;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CheckBrowser {

	public static void main(String[] args) throws InterruptedException {
		
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/search?q=Apple&otracker=search&otracker1=search&marketplace=FLIPKART&as-show=on&as=off");
		driver.manage().window().maximize();
		
		
		List<WebElement> Mobiles = driver.findElements(By.xpath("//div[@class='RG5Slk']"));
		
				
		for(WebElement a : Mobiles) {
			
			System.out.println(a.getText());
	

		}
		System.out.println("Total number of words containing texts Apple = " +Mobiles.size());

		
		driver.quit();		
	
		
		
	}
	
	
}
