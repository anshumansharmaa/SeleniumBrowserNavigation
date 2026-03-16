package learning_browser_launch;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.Navigation;
import org.openqa.selenium.chrome.ChromeDriver;

public class Learning1 {
	
		public static void main(String[]args) throws InterruptedException {
			WebDriver driver = new ChromeDriver();
			  
			driver.get("https://www.facebook.com/");
			
		
			
			
			driver.get("https://www.amazon.com");
			Thread.sleep(3000);

			
			driver.get("https://www.flipkart.com/");
			Thread.sleep(3000);

			Navigation navigate = driver.navigate();
			
			navigate.back();
			Thread.sleep(3000);

			navigate.forward();
			Thread.sleep(3000);

			navigate.refresh();
			Thread.sleep(3000);
			
			
			
			driver.quit();

		

		        
		}

}
