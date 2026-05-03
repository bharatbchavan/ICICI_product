package All_pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Lead_page {
	
	WebDriver driver;
	
	//step 1 decalration by the help of Findby annotaion loacting all webelemt
	@FindBy(xpath = "//input[@placeholder='DD/MM/YYYY']")
	private WebElement dob;
	
	//initilization
	
	public Lead_page(WebDriver driver){
   
	PageFactory.initElements(driver, this);
	}
	
	//utilization
	
	public void clicondob() {

		dob.sendKeys("22/07/1998");
		
	}
}
