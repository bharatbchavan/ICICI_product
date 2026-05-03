package Utilities;


import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

public class Base_class extends ItestLister {
	
	//WebDriver driver;
	@Parameters("Browser")
	@BeforeMethod
	public void launchthebrowser(String numberofbrowser) {
		
		if(numberofbrowser.equalsIgnoreCase("chrome")) {
			driver=new ChromeDriver();
			
			driver.get("https://www.iciciprulife.com/protection-saving-plans/buy-icici-pru-gift-pro.html?UID=1309");
			driver.manage().window().maximize();
		}
	}
		
		@AfterMethod
		public void closethewindows() {
			
			driver.close();
			
		}
		
		
	}
	
	
