package ALl_test_cases;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import All_pages.Lead_page;
import Utilities.Base_class;
import Utilities.Iretry_logic;
import Utilities.ItestLister;
@Listeners(ItestLister.class)
public class Test_case_1 extends Base_class{
	
	@Test(retryAnalyzer = Iretry_logic.class)
	
	public void insertthevalid() {
	
	Lead_page df= new Lead_page(driver);
	
	df.clicondob();
}
	
	}
